import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
/**
 * ClientStateManager controls which UI screen is currently shown to a user.
 * It loads all FXML files once at startup, stores their controllers and Scenes, and allows any controller to switch screens
 * using the switchTo methods below.
 * When a client application is launched, one of these is created to manage that clients UI.
 * Controllers don't change scenes themselves, they use their ClientStateManager member variable to call the methods.
 */
public class ClientStateManager {
    /**
     * All the possible scenes for a client
     */
    private Scene lobbyScene;
    private Scene playerScene;
    private Scene blockScene;
    private Scene scoreScene;
    private Scene transitionScene;

    /**
     * Create handlers for all the scenes
     */
    private ClientLobbyController lobbyController;
    private ClientPlayerController playerController;
    private ClientBlockController blockController;
    private ClientScoreController scoreController;
    private ClientTransitionController transitionController;

    private Stage mainStage;

    private Client client;
    private Player player;

    /**
     * SetStage sets the main stage to the inputted stage type, used to switch UI for a user.
     * @param stage the desired stage type.
     */
    public void setStage(Stage stage){
        mainStage = stage;
    }

    /**
     * LoadScenes takes all the fxml files, loads them into scenes, and then assigns the controller class a StateManager
     * @throws IOException if there is a connection issue
     */
    public void loadScenes() throws IOException {
        FXMLLoader lobbyLoader = new FXMLLoader(getClass().getResource("ClientLobbyPanel.fxml")); // use fxml file to create UI
        lobbyScene = new Scene(lobbyLoader.load()); // assign that UI to the specific scene
        lobbyController = lobbyLoader.getController(); // get the controller for that fxml
        lobbyController.setStateManager(this); // and assign its StateManager to this instance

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

    /**
     * SetClient assigns stateManager a specified client and player.
     * @param c the client being assigned
     * @param p the player being assigned
     */
    public void setClient(Client c, Player p){
        client = c;
        player = p;

        lobbyController.setClient(c);
        playerController.setClient(c,p);
        scoreController.setClient(c,p);
        blockController.setClient(c);

    }

    /**
     * SwitchTo methods all change the scene to their specified scene.
     */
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
