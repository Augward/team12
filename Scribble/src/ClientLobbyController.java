import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Objects;

public class ClientLobbyController {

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

    @FXML private Label waitingForPlayers;


    @FXML private TextField nameTextField;
    @FXML private Button joinGameButton;

    @FXML private Button startGameButton;

    private Client client;
    private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        this.player = player;
    }

    public void setStateManager(ClientStateManager manager){
        stateManager = manager;
    }


    @FXML
    private void initialize(){
        if (!player.isHost()) {
            startGameButton.setVisible(false);
        }
    }

    @FXML
    private void joinGameButtonAction(){
        String name = nameTextField.getText();
        if (name == null || name.trim().isEmpty()) return;
        client.sendData("JOIN|" + name);
    }

    @FXML
    private void startGameButtonAction(){
        if (!Objects.equals(name1Label.getText(), "Name") ||
                !Objects.equals(name2Label.getText(), "Name") ||
                !Objects.equals(name3Label.getText(), "Name")) {
            client.sendData("START|");
        }
    }


    public void recieveMessage(String message){
        if(message.startsWith("LOBBY")){

        } else if(message.equals("START")){

        }
    }

    public void updateLobby(String message){

    }
}
