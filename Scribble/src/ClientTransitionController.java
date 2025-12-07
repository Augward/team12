import javafx.fxml.FXML;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;

public class ClientTransitionController {

    @FXML private AnchorPane transparentBackground;
    @FXML private Circle blueCircle;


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


    private void transition(){
        //Background for this must be transparent,
        //So circle fills up the screen, and we can overlay things seamlessly.
        //Basically done by growing circle size
    }
}
