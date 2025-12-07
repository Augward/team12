import javafx.fxml.FXML;
import javafx.scene.control.*;


public class ClientScoreController {

    private ClientStateManager stateManager;

    @FXML
    private ListView<String> playerPlacementList;

    @FXML
    private TextField firstPlace;


    @FXML
    private Label finalResults;

    @FXML
    private Label winnerLabel;

    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }

    @FXML private void checkPlayerScores() {
        //Updates the player placement list and first place person
    }

    private void endResults() {
        //Turns visible the final results and winner for end page
    }
}
