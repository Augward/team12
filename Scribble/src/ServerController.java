import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ServerController {

    @FXML
    private TextArea serverLogs;

    @FXML
    private TextField serverEntry;


    @FXML
    private ToggleGroup Status;

    @FXML private RadioButton gameLive;
    @FXML private RadioButton gamePause;
    @FXML private RadioButton gameEnd;


    @FXML
    private void serverInput() {
        serverLogs.setText(serverLogs.getText()); //TODO
    }

    @FXML
    private void radioUpdate() {

    }
}
