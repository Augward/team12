import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class ClientTransitionController {

    @FXML private AnchorPane transparentBackground;
    @FXML private Circle blueCircle;


    private ClientStateManager stateManager;


    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }

    @FXML
    private void initialize() { //TODO why not initializing on start?
        transition();
    }


    private void transition(){

        double newRadius = Math.max(transparentBackground.getWidth(), transparentBackground.getHeight()) * 2;

        Timeline timeline = new Timeline();

        KeyValue keyValue = new KeyValue(blueCircle.radiusProperty(), newRadius);
        KeyFrame keyFrame = new KeyFrame(Duration.millis(1000), keyValue);

        timeline.getKeyFrames().add(keyFrame);

        timeline.play();
    }
}
