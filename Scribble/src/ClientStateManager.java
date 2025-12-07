import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
/**
 * ClientStateManager controls which UI screen is currently shown to a user.
 * It loads all FXML files once at startup, stores their controllers and Scenes, and allows any controller to switch screens
 * using the switchTo methods below.
 *
 * Controllers don't change scenes themselves, they use their ClientStateManager member variable to call the methods.
 */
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

    private Client client;
    private Player player;

    public void setStage(Stage stage){
        mainStage = stage;
    }

    public void setClient(Client c, Player p){
        client = c;
        player = p;

        lobbyController.setClient(c,p);
        playerController.setClient(c,p);
        scoreController.setClient(c,p);
        blockController.setClient(c);

    }

    public void loadScenes() throws IOException {
        FXMLLoader lobbyLoader = new FXMLLoader(getClass().getResource("ClientLobbyPanel.fxml"));
        lobbyScene = new Scene(lobbyLoader.load());
        lobbyController = lobbyLoader.getController();
        lobbyController.setStateManager(this);

        FXMLLoader playerLoader = new FXMLLoader(getClass().getResource("ClientPlayerPanel.fxml"));
        playerScene = new Scene(playerLoader.load());
        playerController = playerLoader.getController();
        playerController.setStateManager(this);

        FXMLLoader blockLoader = new FXMLLoader(getClass().getResource("ClientBlockPanel.fxml"));
        blockScene = new Scene(blockLoader.load());
        blockController = blockLoader.getController();
        blockController.setStateManager(this);

        FXMLLoader scoreLoader = new FXMLLoader(getClass().getResource("ClientScorePanel.fxml"));
        scoreScene = new Scene(scoreLoader.load());
        scoreController = scoreLoader.getController();
        scoreController.setStateManager(this);

        FXMLLoader transitionLoader = new FXMLLoader(getClass().getResource("ClientTransitionPanel.fxml"));
        transitionScene = new Scene(transitionLoader.load());
        transitionController = transitionLoader.getController();
        transitionController.setStateManager(this);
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
