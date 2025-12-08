import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ClientApplication is what the user actually runs to create a client to play the pictionary game.
 */
public class ClientApplication extends Application {
    private final ExecutorService executorService = Executors.newCachedThreadPool(); // CachedThreadPool used for running the client

    public void start(Stage stage) throws Exception {
        Client client = new Client("172.17.83.30"); // A new client instance is created with the hostname
        Player player = new Player(""); // a new player is instantiated with a blank name
        executorService.execute(client::runClient); // the client is added to the threadpool and is executed


        ClientStateManager stateManager = new ClientStateManager(); // stateManager is created
        stateManager.setStage(stage); // stateManager sets the stage to the inputted stage
        stateManager.loadScenes(); // stateManager then calls loadScenes to create different panels in the game
        stateManager.setClient(client, player);

        stateManager.switchToLobby(); // stateManager then switches to the lobby panel, as that is what a user will see upon first joining the game
        stage.show(); // and finally present it to the user
    }

    public static void main(String[] args) {
        launch(args);
    }
}
