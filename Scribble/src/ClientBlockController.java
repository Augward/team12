import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClientBlockController {

    @FXML private TextArea gameUpdatesView;


    private Client client;


    public void setClient(Client client) {
        this.client = client;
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
