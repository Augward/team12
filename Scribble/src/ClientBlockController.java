import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.*;

public class ClientBlockController {

    @FXML private TextArea gameUpdatesView;


    private Client client;
    private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        this.player = player;
    }

    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }


    private void updateGameUpdates(){
        //Receives live player chat for waiters to enjoy
    }
}
