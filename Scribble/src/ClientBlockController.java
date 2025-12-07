import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.*;

public class ClientBlockController {

    private ClientStateManager stateManager;

    @FXML
    private TextArea gameUpdatesView;

    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }


    public ClientStateManager getStateManager() {
        return stateManager;
    }

    private void updateGameUpdates(){
        //Receives live player chat for waiters to enjoy
    }
}
