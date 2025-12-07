import javafx.fxml.FXML;
import javafx.scene.control.*;


public class ClientScoreController {

    @FXML private ListView<String> playerPlacementList;
    @FXML private TextField firstPlace;

    @FXML private Label finalResults;
    @FXML private Label winnerLabel;


    private Client client;
    private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        this.player = player;
    }

    public void receiveMessage(Message messageAll){
        String message = messageAll.content;
        if (message.equals("SERVER: TERMINATE")){}
    }

    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }


    public void initialize(){
        checkPlayerScores();
    }

    @FXML private void checkPlayerScores() {
        //Updates the player placement list and first place person
    }

    private void endResults() {
        finalResults.setVisible(true);
        winnerLabel.setVisible(true);
    }
}
