import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private ServerSocket server;

    private ExecutorService executorService = Executors.newCachedThreadPool();

    private ArrayList<ClientHandler> clientHandlers = new ArrayList<>();
    private ArrayList<Player> players = new ArrayList<>();

    private ArrayBlockingQueue<Message> messageBank;

    private ServerController controller;

    private List<Player> playerList;

    private int roundNumber = 0;
    private int counter = 1;
    private int clientsActive = 0;

    public Server(ServerController controller) {
        this.controller = controller;
    }

    public void runServer(){
        try{
            server = new ServerSocket(12345, 100);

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
            processMessage();
        }
    }

    private void handleJoin(String message){

    }

    public void processMessage(){
        try{
            Message msg = messageBank.take();

            if (msg.content.startsWith("JOIN|")){
                newPlayer(msg);
            }

            if (msg.content.startsWith("START|")){
                newRound();
            }

            if (msg.content.startsWith("END|")){
                endRound();
                roundNumber++;
                if (roundNumber == 3) {
                    endGame();
                }
            }

        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    public void broadcast(String message){
        for (ClientHandler handler : clientHandlers){
            handler.sendData(message);
        }
    }

    public void newPlayer(Message msg){
        ClientHandler handler = clientHandlers.get(msg.clientID - 1);

        String name = msg.content;

        controller.serverInput("Player joined: " + name);

        handler.sendData("JOIN-OK|" + name);

        broadcast("LOBBY-UPDATE|" + name);
    }

    public void newRound(){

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

        private void sendData(String message) {
            try{
                output.writeObject("Server " + clientID + ": " + message);
                output.flush();
                controller.serverInput("\nServer " + clientID + ": " + message);
            } catch (IOException e) {
                controller.serverInput("\nError writing object");
                throw new RuntimeException(e);
            }
        }
    }
}
