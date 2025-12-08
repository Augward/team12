import com.sun.jdi.IntegerValue;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The Server class manages client connections, message routing,
 * player registration, round control, and overall game state.
 */
public class Server {
    private ServerSocket server;

    private ExecutorService executorService = Executors.newCachedThreadPool();

    private ArrayList<ClientHandler> clientHandlers = new ArrayList<>();
    private ArrayList<Player> players = new ArrayList<>();

    private ArrayBlockingQueue<String> messageBank = new ArrayBlockingQueue<>(100);

    private ServerController controller;

    private int roundNumber = 0;
    private int counter = 1;
    private int clientsActive = 0;

    private String word;

    private ArrayList<String> currentJoins = new ArrayList<>();

    private int timeLeft = 30;

    private Map<String, Integer> scores = new HashMap<>();

    /**
     * Creates a new server instance attached to a ServerController,
     * which receives and displays server-side log messages.
     *
     * @param controller the UI controller used for logging
     */
    public Server(ServerController controller) {
        this.controller = controller;
    }
    /**
     * Starts the server, accepts incoming connections, and
     * launches each client handler in its own thread.
     */
    public void runServer(){
        try{
            server = new ServerSocket(23820, 100);
            executorService.execute(this::gameLoop);
            controller.serverInput("Server started.");

            while (true) {
                try {
                    ClientHandler handler = new ClientHandler(counter);
                    clientHandlers.add(handler);

                    handler.waitForConnection();
                    clientsActive++;

                    executorService.execute(handler);

                }
                catch (EOFException eofException){
                    controller.serverInput("\nServer terminated connection");
                }
                finally {
                    counter++;
                }
            }

        }
        catch (IOException ioException){
            ioException.printStackTrace();
        }
    }
    /**
     * Continuously processes messages pulled from the message queue.
     * Runs indefinitely in its own thread.
     */
    public void gameLoop(){
        while (true) {
            try {
                String msg = messageBank.take();
                processMessage(msg);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    /**
     * Processes a single incoming protocol message and routes it
     * to the appropriate handler.
     * @param msg the message received from a client
     */
    public void processMessage(String msg){
        if (msg.startsWith("JOIN|")){
            newPlayer(msg);
        } else if (msg.startsWith("START|")){
            newRound();
        } else if (msg.startsWith("END")){
            endRound();
            roundNumber++;
            if (roundNumber == 3) {
                broadcast("END");
            }
        } else if (msg.startsWith("CONNECTED|")){

        } else if (msg.startsWith("DRAW|")){
            broadcast(msg);
        } else if (msg.startsWith("GUESS|")){
            processGuess(msg);
        } else if (msg.startsWith("CORRECT")) {

        } else if (msg.startsWith("NEW-ROUND")){
            newRound();
        }
    }
    /**
     * Sends a message to all currently connected clients.
     * @param message the message to broadcast
     */
    public void broadcast(String message){
        for (ClientHandler handler : clientHandlers){
            handler.sendData(message);
        }
    }
    /**
     * Registers a new player into the server and informs all clients.
     *
     * @param msg a JOIN message formatted as "JOIN|ID|NAME"
     */
    public void newPlayer(String msg){
        ClientHandler handler = clientHandlers.get(Integer.parseInt(msg.split("\\|")[1]));

        String name = msg.split("\\|")[2];
        int ID = Integer.parseInt(msg.split("\\|")[1]);

        controller.serverInput("Player joined: " + name);

        Player temp = new Player(name);

        if (ID == 0) {
            handler.sendData("HOST");
            temp.setHost(true);
        }

        temp.setClientId(ID);
        players.add(temp);
        currentJoins.add(msg.split("\\|")[0] + "|" + ID + "|" + name);
        scores.put(name, 0);

        //handler.sendData("CONNECTED|" + name);

        for (String mess : currentJoins){
            broadcast(mess);
        }
    }
    /**
     * Starts a new drawing/guessing round by selecting a random word
     * and a random player to be the drawer.
     */
    public void newRound() {
        try {
            BufferedReader bfr = new BufferedReader(new FileReader("Scribble/resources/words.txt"));
            ArrayList<String> words = new ArrayList<>();
            String line;
            while ((line = bfr.readLine()) != null) {
                words.add(line);
            }
            Random rand = new Random();
            int randNum = rand.nextInt(words.size());
            word = words.get(randNum);
            int randPlayer = rand.nextInt(players.size());
            broadcast("WORD|".concat(String.valueOf(randPlayer)).concat("|").concat(word));
        }catch(IOException  ioException){
            System.err.println("Error reading file");
        }
    }
    /**
     * Ends the current round and sends updated scores to all clients.
     */
    public void endRound(){
        Set<String> keys = scores.keySet();
        for (String key : keys) {
            broadcast("SCORE|".concat(key).concat("|").concat(String.valueOf(scores.get(key))));
        }
    }

    /**
     * Processes a guess received from a client. If correct, awards
     * points based on remaining time and notifies all players.
     *
     * @param msg the guess message formatted as "GUESS|ID|WORD"
     */
    public void processGuess(String msg){
        String guess = msg.split("\\|")[2];
        guess = guess.toLowerCase();
        if (guess.equals(word)){
            broadcast("CORRECT ANSWER");
            String name = " ";
            for (Player player : players){
                if (player.getClientId() == Integer.parseInt(msg.split("\\|")[1])){
                    name =  player.getName();
                    break;
                }
            }
            int score = scores.get(name);
            score += timeLeft;
            scores.replace(name, score);
        }else{
            broadcast("GUESS|".concat(guess));
        }
    }

    private class ClientHandler implements Runnable {
        private ObjectInputStream input;
        private ObjectOutputStream output;
        private Socket connection;
        private int clientID;
        private Player player;
        private boolean isRunning = false;

        public ClientHandler(int counter) {
            clientID = counter;
        }


        @Override
        public void run() {
            try {
                isRunning = true;
                try {
                    getStreams();
                    processConnection();
                }
                catch (EOFException eofException) {
                    controller.serverInput("\nServer" + clientID + " terminated connection");
                } finally {
                    closeConnection();
                }
            }
            catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        private void waitForConnection() throws IOException {

            controller.serverInput("Waiting for connection from " + clientID + "\n");
            connection = server.accept();
            controller.serverInput("Connection with " + clientID + " secured");
        }

        private void getStreams() throws IOException {
            output = new ObjectOutputStream(connection.getOutputStream());
            output.flush();

            input = new ObjectInputStream(connection.getInputStream());

            controller.serverInput("\nGot I/O streams\n");
        }

        private void processConnection() throws IOException {
            String message = "Connection " + clientID + " successful";
            sendData(message);

            do{
                try{
                    message = (String) input.readObject();
                    messageBank.put(message);
                    controller.serverInput("\n" + clientID + " " + message);
                }
                catch (ClassNotFoundException classNotFoundException) {
                    controller.serverInput("\nUnknown object type received");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            } while (!message.equals("CLIENT: TERMINATE"));

        }

        private void closeConnection() {
            controller.serverInput("\nTerminating connection " + clientID + "\n");
            controller.serverInput("\nNumber of connections = " + clientsActive + "\n");
            isRunning = false;
            clientsActive--;

            try {
                output.close();
                input.close();
                connection.close();
            }
            catch (IOException ioException){
                ioException.printStackTrace();
            }
        }

        private void sendData(String message) {
            try{
                output.writeObject(message);
                output.flush();
                controller.serverInput(message);
            } catch (IOException e) {
                controller.serverInput("\nError writing object");
                throw new RuntimeException(e);
            }
        }
    }
}
