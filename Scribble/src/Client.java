import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.function.Consumer;

/**
 * Client handles the client side of the server-client relationship. It is responsible for connecting to the server,
 * sending messages, receiving messages, and forwarding incoming messages to a listener.
 */
public class Client {
    private ObjectOutputStream output;
    private ObjectInputStream input;
    private String message = "";
    private String chatServer;
    private Socket client;
    private Consumer<String> listener;

    /**
     * Basic constructor for Client
     * @param host the name of the server being connected to
     */
    public Client(String host){

        chatServer = host;
    }

    /**
     * runClient contains the logic that maintains the connection between the client and the clientHandler and therefore the server.
     * It connects to the server, sets up the streams between the two, and maintains the connection before closing it,
     */
    public void runClient() {
        try {
            connectToServer();
            getStreams();
            processConnection();
        }
        catch (EOFException eofException) {

        }
        catch (IOException ioException) {
            ioException.printStackTrace();
        }
        finally {
            closeConnection();
        }
    }

    /**
     * Assigns the listener member variable to an inputted Consumer
     * @param listener a string Consumer, which modifies a string
     */
    public void setListener(Consumer<String> listener){
        this.listener = listener;
    }

    /**
     * connectToServer establishes the connection between the client and the clientHandler by connecting to the latter's
     * ServerSocket
     * @throws IOException if there is a connection disruption between the two.
     */
    private void connectToServer() throws IOException {
        client = new Socket(InetAddress.getByName(chatServer), 23820);
    }

    /**
     * getStreams establishes the input/output streams between the client and client handler.
     * @throws IOException if there is a connection disruption between the client and client handler.
     */
    private void getStreams() throws IOException {
        output = new ObjectOutputStream(client.getOutputStream());
        output.flush();

        input = new ObjectInputStream(client.getInputStream());
    }

    /**
     * processConnection reads in objects from the server. Each received string is forwarded to the listener. The loop ends
     * when the client Handler sends SERVER| TERMINATE;
     * @throws IOException if there is a connection disruption between the client and client handler.
     */
    private void processConnection() throws IOException {
        do {
            try{
                message = (String)  input.readObject();
                if (listener != null){
                    listener.accept(message);
                }
            }
            catch (ClassNotFoundException classNotFoundException) {

            }
        } while (!message.equals("SERVER: TERMINATE"));
    }

    /**
     * closeConnection closes the output and input streams, and closes the socket between the server and client.
     */
    private void closeConnection() {
        try{
            output.close();
            input.close();
            client.close();
        }
        catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * sendData sends a message to a client handler to then be processed by the server.
     * @param message the message, which has a command line, a player's id number, and message contents.
     */
    public void sendData(String message) {
        try{
            output.writeObject(message);
            output.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
