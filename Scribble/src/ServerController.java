import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;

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
    public void serverInput(final String message) {
        Platform.runLater(new Runnable() { // allows code to be executed on the JavaFX Application Thread from any other thread
            @Override
            public void run() {
                serverLogs.appendText(message + "\n");
            }
        });
    }

    @FXML
    private void radioUpdate() {
        //Game is intiially set to live, but can be paused (blocks inputs and timer) or ended.

    }

    public void serverInput(KeyEvent keyEvent) {

    }
}
