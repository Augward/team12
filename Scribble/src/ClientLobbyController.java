import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.Objects;

/**
 * ClientLobbyController handles the logic behind the UI for the lobby.
 */
public class ClientLobbyController {

    /**
     * Labels display the names of all the users in the game
     */
    @FXML private Label name1Label;    @FXML private Label name2Label;    @FXML private Label name3Label;    @FXML private Label name4Label;
    @FXML private Label name5Label;    @FXML private Label name6Label;    @FXML private Label name7Label;    @FXML private Label name8Label;
    @FXML private Label name9Label;    @FXML private Label name10Label;    @FXML private Label name11Label;    @FXML private Label name12Label;
    @FXML private Label name13Label;    @FXML private Label name14Label;    @FXML private Label name15Label;    @FXML private Label name16Label;

    /**
     * Labels is an ArrayList of labels
     */
    private final ArrayList<Label> labels = new ArrayList<>(16);
    
    @FXML private Label waitingForPlayers;

    @FXML private TextField nameTextField;
    @FXML private Button joinGameButton;

    @FXML private Button startGameButton;


    private Client client;
    private Player player;

    private ClientStateManager stateManager;



    /**
     * SetClient takes a client input and assigns it to the controllers member client
     * @param client the desired client
     */
    public void setClient(Client client) {
        this.client = client;

        client.setListener(this::receiveMessage); // also set the client as the listener, which allows strings from the lobby to be sent to the clients
    }

    /**
     * SetStateManager takes in a ClientStateManager that determines what UI display the user sees.
     * @param manager the desired stateManager
     */
    public void setStateManager(ClientStateManager manager){
        stateManager = manager;
    }

    /**
     * Initialize adds all of the labels to the label array list, and for every one sets it invisible if the name has no value
     */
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

    /**
     * JoinGameButtonAction in theory adds a player to the lobby when they hit the button
     */
    @FXML
    private void joinGameButtonAction(){
        String name = nameTextField.getText().trim(); // get the name from the nameTextField
        if (name.isEmpty() || client == null) return;

        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                nameTextField.setDisable(true); // don't let the user hit the button or enter another name afterwords.
                joinGameButton.setDisable(true);
            }
        });

        player = new Player(name); // create a new player instance with the name
        waitingForPlayers.setVisible(false); // and set the waiting for players text to false, as a player has joined

//        if (Objects.equals(labels.get(0).getText(), "Name")) {
//            player.setHost(true);
//            startGameButton.setVisible(true);
//        }

        for (int i = 0; i < labels.size(); i++) { // find the first label that equals NAME, and set the user's input equal to that and leave the function
            if (labels.get(i).getText().equals("Name")) {
                labels.get(i).setText(name);
                labels.get(i).setVisible(true);
                player.setClientId(i);
                break;
            }
        }

        if (player.getClientId() != -1) { // if the players id is -1, send the data over to the clientHandler.
            client.sendData("JOIN|" + player.getClientId() + "|" + name);
        }
    }

    /**
     * startGameButtonAction checks to make sure that at least three players are in the game by checking the names of the label, and then
     * if player is the host, it sends the Start to the clientHandler, and switches the game
     */
    @FXML
    private void startGameButtonAction(){
        if (!Objects.equals(name1Label.getText(), "Name") ||
                !Objects.equals(name2Label.getText(), "Name") ||
                Objects.equals(name3Label.getText(), "Name")) {
            if (player.isHost()) {
                client.sendData("START");
                stateManager.switchToGame();
            }
        }
    }

    /**
     * ReceiveMessage takes in a string from the client, and then changes the GUI accordingly
     * @param message the string that the client sends
     */
    public void receiveMessage(String message){
        if (message.startsWith("JOIN|")){ // if the message has a join tag
            // ex: JOIN|12|Thomas
            String[] tempMessage = message.split("\\|",3); // split the message to get the name

            for (int i = 0; i <= 15; i++){
                if (Objects.equals(tempMessage[1], Integer.toString(i)) && !Objects.equals(labels.get(i).getText(), "Name")) {
                    labels.get(i).setText(tempMessage[2]);
                    labels.get(i).setVisible(true);
                }

            }
        } else if (message.startsWith("START")) { // if message has a start tag
            Platform.runLater(new Runnable() {
                @Override
                public void run() {
                    stateManager.switchToGame(); // switch the game type to the game
                }
            });
        }
        if (message.startsWith("HOST")) { // if the message has a host tag, set the host button to visible for that user
            startGameButton.setVisible(true);

        }
    }
}
