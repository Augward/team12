import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * ClientBlockController is the controller class for the ClientBlockPanel function. In theory, it would block new players
 * prevents users from joining mid round, and lets them in when the round ends
 */
public class ClientBlockController {

    @FXML private TextArea gameUpdatesView;

    public void setClient(Client client) {
        client.setListener(this::receiveMessage);
    }


    public void receiveMessage(String message){
        if (message.startsWith("GUESS|")){
            gameUpdatesView.appendText(message.split("\\|",2)[1]);
        } else if (message.startsWith("CLEAR|")) {
            gameUpdatesView.clear();
        }
    }
}
