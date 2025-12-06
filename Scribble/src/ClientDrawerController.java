import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;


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
    public void initialize() throws IOException {
        BufferedReader bfr = new BufferedReader(new FileReader("../resources/words.txt"));
        ArrayList<String> words = new ArrayList<>();
        String line;
        while((line = bfr.readLine()) != null){
            words.add(line);
        }
        Random rand = new Random();
        int randNum = rand.nextInt(words.size());
        wordToDrawLabel.setText(words.get(randNum));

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
    public void redButtonPressed(){
        brushColor = Color.RED;
    }
    @FXML
    public void orangeButtonPressed(){
        brushColor = Color.ORANGE;
    }
    @FXML
    public void yellowButtonPressed(){
        brushColor = Color.YELLOW;
    }
    @FXML
    public void greenButtonPressed(){
        brushColor = Color.GREEN;
    }
    @FXML
    public void blueButtonPressed(){
        brushColor = Color.BLUE;
    }
    @FXML
    public void purpleButtonPressed(){
        brushColor = Color.PURPLE;
    }
    @FXML
    public void greyButtonPressed(){
        brushColor = Color.GRAY;
    }
    @FXML
    public void blackButtonPressed(){
        brushColor = Color.BLACK;
    }
    @FXML
    public void paintBrushButtonPressed(){
        brushColor = Color.BLACK;
        brushSize = 3;
    }
    @FXML
    public void eraserButtonPressed(){
        brushColor = Color.WHITE;
        brushSize = 6;
    }
}
