import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClientStateManager {
    private Scene lobbyScene;
    private Scene playerScene;
    private Scene blockScene;
    private Scene scoreScene;
    private Scene transitionScene;

    private ClientLobbyController lobbyController;
    private ClientPlayerController playerController;
    private ClientBlockController blockController;
    private ClientScoreController scoreController;
    private ClientTransitionController transitionController;

    private Stage mainStage;

    public ClientStateManager(Stage stage){
        mainStage = stage;

        lobbyScene = loadScene("ClientLobbyPanel.fxml");
        playerScene = loadScene("ClientPlayerPanel");
        blockScene = loadScene("ClientBlockPanel.fxml");
        scoreScene = loadScene("ClientScorePanel.fxml");
        transitionScene = loadScene("ClientTransitionPanel.fxml");
    }

    private Scene loadScene(String fileName) {
        try
        {
            Parent root = FXMLLoader.load(getClass().getResource(fileName));

            return new Scene(root);
        } catch (Exception exception){
            throw new RuntimeException("Failed to load " + fileName);
        }
    }

    public void switchToLobby() {
        mainStage.setScene(lobbyScene);
    }

    public void switchToGame() {
        mainStage.setScene(playerScene);
    }

    public void switchToBlock() {
        mainStage.setScene(blockScene);
    }

    public void switchToScore() {
        mainStage.setScene(scoreScene);
    }

    public void switchToTransition() {
        mainStage.setScene(transitionScene);
    }
}
