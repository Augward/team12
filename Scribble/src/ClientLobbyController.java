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

        for (Label l : labels) {
            if (l.getText() == null || l.getText().isEmpty()) {
                l.setText("Name");
                l.setVisible(false);
            }
        }
        startGameButton.setVisible(false);
    }

    @FXML
    private void joinGameButtonAction(){
        String name = nameTextField.getText().trim();
        if (name.isEmpty() || client == null) return;

        player.setName(name);
        waitingForPlayers.setVisible(false);
        int placement = 0;

        if (Objects.equals(labels.get(0).getText(), "Name")) {
            player.setHost(true);
            startGameButton.setVisible(true);
            placement = 1;
        }

        for (int i = 0; i < labels.size(); i++) {
            if (labels.get(i).getText().equals("Name")) {
                labels.get(i).setText("Name");
                labels.get(i).setVisible(true);
                placement = i;
                break;
            }
        }

        if (placement != 0) {
                client.sendData(new Message(player.getClientId(), "JOIN|" + name + "|" + placement));
        }

        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                nameTextField.setDisable(true);
                joinGameButton.setDisable(true);
            }
        });
    }

    @FXML
    private void startGameButtonAction(){
        if (!Objects.equals(name1Label.getText(), "Name") ||
                !Objects.equals(name2Label.getText(), "Name") ||
                !Objects.equals(name3Label.getText(), "Name")) {
            if (player.isHost()) {
                client.sendData(new Message(player.getClientId(), "START|"));
            }
        }
    }

    public void receiveMessage(Message messageAll){
        String message = messageAll.content;
        if (message.startsWith("JOIN|")){
            // ex: JOIN|Thomas|3
            String[] tempMessage = message.split("|",3);

            for (int i = 1; i <= 16; i++){
                String j = Integer.toString(i);
                if (Objects.equals(tempMessage[2], j) && !Objects.equals(labels.get(i-1).getText(), "Name")) {
                    labels.get(i-1).setText(tempMessage[1]);
                    labels.get(i-1).setVisible(true);
                }

            }
        } else if (message.startsWith("START|")) {
            Platform.runLater(new Runnable() {
                @Override
                public void run() {
                    stateManager.switchToGame();
                }
            });
        }
    }
}
