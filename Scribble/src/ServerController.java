import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ServerController {

    @FXML
    private TextArea serverLogs;

    /**
     * Adds messages to the server log text area
     * @param message the message to be displayed
     */
    public void serverInput(final String message) {
        Platform.runLater(new Runnable() { // allows code to be executed on the JavaFX Application Thread from any other thread
            @Override
            public void run() {
                serverLogs.appendText(message + "\n");
            }
        });
    }
}
