import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Objects;

public class ClientApplication extends Application {

    public void start(Stage stage) throws Exception {
        ClientStateManager stateManager = new ClientStateManager();
        stateManager.setStage(stage);
        stateManager.loadScenes();
        stateManager.switchToLobby();

        stage.show();
    }
}
