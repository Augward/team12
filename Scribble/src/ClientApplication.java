import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ClientApplication extends Application {
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    public void start(Stage stage) throws Exception {
        Client client = new Client("localhost");
        Player player = new Player("");
        executorService.execute(client::runClient);


        ClientStateManager stateManager = new ClientStateManager();
        stateManager.setStage(stage);
        stateManager.loadScenes();
        stateManager.setClient(client, player);

        stateManager.switchToLobby();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
