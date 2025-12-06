import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private ServerSocket server;

    private ExecutorService executorService = Executors.newCachedThreadPool();

    private ArrayList<ClientHandler> clientHandlers = new ArrayList<>();

    private ArrayBlockingQueue<Object> messageBank;

    private ServerController controller;

    private List<Player> playerList;

    private int roundNumber = 0;
    private int counter = 1;
    private int ClientsActive = 0;

    public Server(ServerController controller) {
        this.controller = controller;
    }

    public void runServer(){
        try{
            server = new ServerSocket(12345, 100);

            while (true) {
                try {
                    clientHandlers.add(new ClientHandler(counter));
                    clientHandlers.get(counter).waitForConnection();
                    ClientsActive++;
                    executorService.execute(clientHandlers.get(counter));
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

    public void processMessage(){

    }

    public void broadcast(String message){
        for (Player p : playerList){
            p.send(message);
        }
    }

    public void individualMessage(){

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
                    ClientsActive--;
                }
                catch (EOFException eofException) {

                }
            }
        }

        private void waitForConnection() throws IOException {
            connection = server.accept();
        }

        private void getStreams() throws IOException {
            output = new ObjectOutputStream(connection.getOutputStream());
            output.flush();

            input = new ObjectInputStream(connection.getInputStream());
        }

        private void processConnection() throws IOException {
            String message = "Connection " + clientID + " successful";
            sendData(message);
        }

        private void closeConnection() {
            isRunning = false;
        }

        private void sendData(String message) {
            try{
                output.writeObject("Server" + clientID + ": " + message);
                output.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
