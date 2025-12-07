import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.Random;

public class Server {
    private ServerSocket server;

    private ExecutorService executorService = Executors.newCachedThreadPool();

    private ArrayList<ClientHandler> clientHandlers = new ArrayList<>();
    private ArrayList<Player> players = new ArrayList<>();

    private ArrayBlockingQueue<Message> messageBank = new ArrayBlockingQueue<>(100);

    private ServerController controller;

    private int roundNumber = 0;
    private int counter = 1;
    private int clientsActive = 0;

    private String word;

    public Server(ServerController controller) {
        this.controller = controller;
    }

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

    public void gameLoop(){
        while (true) {
            try {
                Message msg = messageBank.take();
                processMessage(msg);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void handleJoin(String message){

    }

    public void processMessage(Message msg){
        if (msg.content.startsWith("JOIN|")){
            newPlayer(msg);
        } else if (msg.content.startsWith("START|")){
            newRound();
        } else if (msg.content.startsWith("END|")){
            endRound();
            roundNumber++;
            if (roundNumber == 3) {
                endGame();
            }
        } else if (msg.content.startsWith("JOIN-OK|")){

        } else if (msg.content.startsWith("DRAW|")){

        } else if (msg.content.startsWith("GUESS|")){

        } else if (msg.content.startsWith("CORRECT")) {

        } else if (msg.content.startsWith("NEW-ROUND")){
            newRound();
        }
    }

    public void broadcast(String message){
        for (ClientHandler handler : clientHandlers){
            handler.sendData(message);
        }
    }

    public void newPlayer(Message msg){
        ClientHandler handler = clientHandlers.get(msg.clientID - 1);

        String name = msg.content.substring(5);

        controller.serverInput("Player joined: " + name);

        handler.sendData("JOIN-OK|" + name);

        broadcast("LOBBY-UPDATE|" + name);
    }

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
            broadcast("WORD| ".concat(word));
        }catch(IOException  ioException){
            System.err.println("Error reading file");
        }
    }

    public void endRound(){

    }

    public void endGame(){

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
                    messageBank.put(new Message(clientID, message));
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

        private void sendData(Message message) {
            try{
                output.writeObject("Server " + message.clientID + ": " + message.content);
                output.flush();
                controller.serverInput("\nServer " + message.clientID + ": " + message.content);
            } catch (IOException e) {
                controller.serverInput("\nError writing object");
                throw new RuntimeException(e);
            }
        }
    }
}
