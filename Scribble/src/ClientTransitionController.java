import javafx.fxml.FXML;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;

public class ClientTransitionController {

    @FXML
    private AnchorPane transparentBackground;

    @FXML
    private Circle blueCircle;

    private void transition(){
        //Background for this must be transparent,
        //So circle fills up the screen, and we can overlay things seamlessly.
        //Basically done by growing circle size
    }
}
