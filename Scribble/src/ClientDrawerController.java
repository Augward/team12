import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;

import java.awt.event.ActionEvent;

public class ClientDrawerController {

    @FXML
    private Button blackButton;

    @FXML
    private Button blueButton;

    @FXML
    private TextArea chatTextArea;

    @FXML
    private Canvas drawingCanvas;

    @FXML
    private Button eraserButton;

    @FXML
    private Button greenButton;

    @FXML
    private Button greyButton;

    @FXML
    private Button orangeButton;

    @FXML
    private Button paintBrushButton;

    @FXML
    private Button purpleButton;

    @FXML
    private Button redButton;

    @FXML
    private Label timerLabel;

    @FXML
    private Label wordToDrawLabel;

    @FXML
    private Button yellowButton;

    private Color brushColor = Color.BLACK;
    private GraphicsContext gc;
    private int brushSize = 3;

    @FXML
    public void initialize() {
        gc = drawingCanvas.getGraphicsContext2D();
        gc.setLineWidth(brushSize);

        drawingCanvas.setOnMouseClicked(e -> {
            gc.setStroke(brushColor);
            gc.beginPath();
            gc.moveTo(e.getX(), e.getY());
            gc.stroke();
        });

        drawingCanvas.setOnMouseDragged(e -> {
            gc.setStroke(brushColor);
            gc.lineTo(e.getX(), e.getY());
            gc.stroke();
        });
    }

    @FXML
    public void changeColor(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String id = btn.getId();

        switch(id){
            case "redButton":
                brushColor = Color.RED;
                break;
            case "orangeButton":
                brushColor = Color.ORANGE;
                break;
            case "yellowButton":
                brushColor = Color.YELLOW;
                break;
            case "greenButton":
                brushColor = Color.GREEN;
                break;
            case "blueButton":
                brushColor = Color.BLUE;
                break;
            case "purpleButton":
                brushColor = Color.PURPLE;
                break;
            case "greyButton":
                brushColor = Color.GRAY;
                break;
            case "blackButton":
                brushColor = Color.BLACK;
                break;
            case "eraserButton":
                brushColor = Color.WHITE;
                brushSize = 6;
                break;
            case "paintBrushButton":
                brushColor = Color.BLACK;
                brushSize = 3;
                break;
        }
    }
}
