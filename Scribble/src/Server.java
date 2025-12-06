import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private ServerSocket server;

    private ExecutorService executorService = Executors.newCachedThreadPool();

    private ArrayBlockingQueue<Object> messageBank = new ArrayBlockingQueue<>(100);

    private List<Player> playerList = new ArrayList<>();

    private boolean gameRunning = false;
    private int roundNumber = 0;

    public void start() throws IOException {
        server = new ServerSocket(12345);


    }

    public void handleNewClient(){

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
}
