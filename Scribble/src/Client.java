import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.function.Consumer;

public class Client {
    private ObjectOutputStream output;
    private ObjectInputStream input;
    private String message = "";
    private String chatServer;
    private Socket client;
    private Consumer<String> listener;

    public Client(String host){

        chatServer = host;
    }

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

    public void setListener(Consumer<String> listener){
        this.listener = listener;
    }

    private void connectToServer() throws IOException {
        client = new Socket(InetAddress.getByName(chatServer), 23820);
    }

    private void getStreams() throws IOException {
        output = new ObjectOutputStream(client.getOutputStream());
        output.flush();

        input = new ObjectInputStream(client.getInputStream());
    }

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

    public void sendData(Message message) {
        try{
            output.writeObject(message);
            output.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
