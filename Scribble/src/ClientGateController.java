import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.awt.event.ActionEvent;

public class ClientGateController {

    @FXML private Label name1Label;
    @FXML private Label name2Label;
    @FXML private Label name3Label;
    @FXML private Label name4Label;
    @FXML private Label name5Label;
    @FXML private Label name6Label;
    @FXML private Label name7Label;
    @FXML private Label name8Label;
    @FXML private Label name9Label;
    @FXML private Label name10Label;
    @FXML private Label name11Label;
    @FXML private Label name12Label;
    @FXML private Label name13Label;
    @FXML private Label name14Label;
    @FXML private Label name15Label;
    @FXML private Label name16Label;

    @FXML
    private TextField nameTextField;

    @FXML
    private Button startGameButton;

    @FXML
    private Button joinGameButton;

    @FXML
    private void initialize(){

    }

    private void hostDetection(){
        //Detects first client to join and lets them see the button to start.
        //Doesn't work unless 3 players
        //If host leaves, finds a new host
    }

    @FXML
    private void startGameButtonAction(){

    }

    @FXML
    private void joinGameButtonAction(){

    }
}
