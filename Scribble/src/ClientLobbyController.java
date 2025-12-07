import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.Objects;

public class ClientLobbyController {

    @FXML private Label name1Label;    @FXML private Label name2Label;    @FXML private Label name3Label;    @FXML private Label name4Label;
    @FXML private Label name5Label;    @FXML private Label name6Label;    @FXML private Label name7Label;    @FXML private Label name8Label;
    @FXML private Label name9Label;    @FXML private Label name10Label;    @FXML private Label name11Label;    @FXML private Label name12Label;
    @FXML private Label name13Label;    @FXML private Label name14Label;    @FXML private Label name15Label;    @FXML private Label name16Label;

    private final ArrayList<Label> labels = new ArrayList<>(16);
    
    @FXML private Label waitingForPlayers;

    @FXML private TextField nameTextField;
    @FXML private Button joinGameButton;

    @FXML private Button startGameButton;


    private Client client;
    private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        this.player = player;

        client.setListener(this::receiveMessage);
    }

    public void setStateManager(ClientStateManager manager){
        stateManager = manager;
    }


    @FXML
    private void initialize(){
        labels.add(name1Label);        labels.add(name2Label);        labels.add(name3Label);        labels.add(name4Label);
        labels.add(name5Label);        labels.add(name6Label);        labels.add(name7Label);        labels.add(name8Label);
        labels.add(name9Label);        labels.add(name10Label);        labels.add(name11Label);        labels.add(name12Label);
        labels.add(name13Label);        labels.add(name14Label);        labels.add(name15Label);        labels.add(name16Label);
    }

    @FXML
    private void joinGameButtonAction(){
        String name = nameTextField.getText().trim();
        if (name.isEmpty()) return;
        client.sendData("JOIN|" + name);

        player.setName(name);

        Platform.runLater(() -> { //TODO, check Platform
            nameTextField.setDisable(true);
            joinGameButton.setDisable(true);
        });

        if (Objects.equals(labels.get(0).getText(), "Name")) {
            player.setHost(true);
            startGameButton.setVisible(true);
        }

        waitingForPlayers.setVisible(false);
        for (Label label : labels) {
            if (!Objects.equals(label.getText(), "Name")) {
                label.setText(name);
                label.setVisible(true);
                break;
            }
        }
    }

    @FXML
    private void startGameButtonAction(){
        if (!Objects.equals(name1Label.getText(), "Name") ||
                !Objects.equals(name2Label.getText(), "Name") ||
                !Objects.equals(name3Label.getText(), "Name")) {
            if (player.isHost()) {
                client.sendData("START|");
            }
        }
    }

    public void receiveMessage(String message){
        if (message.startsWith("PLAYERJOIN|")){
            String[] tempMessage = message.split("|",3);

            if (Objects.equals(tempMessage[2], "1") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "2") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "3") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "4") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "5") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "6") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "7") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "8") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "9") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "10") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "11") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "12") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "13") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "14") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "15") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
            if (Objects.equals(tempMessage[2], "16") && !Objects.equals(name1Label.getText(), "Name")) {name1Label.setText(tempMessage[1]);}
        }
    }

    private void updateLobby(String message){
        // Updates the player labels in the lobby, when new players join

    }
}
