import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private ServerSocket server;
    private Socket socket;
    ExecutorService executorService = Executors.newCachedThreadPool();
    ArrayBlockingQueue messageBank;

    public void start(){

    }

    public void handleNewClient(){

    }

    public void gameLoop(){

    }

    public void processMessage(){

    }

    public void broadcast(){

    }

    public void individualMessage(){

    }

    public void newRound(){

    }

    public void endRound(){

    }

    public void endGame(){

    }
}
