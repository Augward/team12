import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import java.io.*;
import java.util.*;


public class ClientPlayerController {

    @FXML private Button blackButton;    @FXML private Button blueButton;    @FXML private Button purpleButton;    @FXML private Button redButton;
    @FXML private Button greenButton;    @FXML private Button greyButton;    @FXML private Button orangeButton;    @FXML private Button yellowButton;

    @FXML private Button eraserButton;
    @FXML private Button paintBrushButton;


    @FXML private TextArea guessChat;
    @FXML private TextArea scoreBoard;
    @FXML private Canvas drawingCanvas;
    @FXML private AnchorPane canvasShield;

    @FXML private TextField timerLocation;
    @FXML private TextField completeLocation;

    @FXML private Label drawerPrompt;
    @FXML private Label guesserPrompt;

    @FXML private TextField wordToDraw;
    @FXML private TextField wordGuess;

    @FXML private TextArea pastGuesses;

    @FXML private Button endGameButton;


    private Color brushColor = Color.BLACK;
    private GraphicsContext gc;
    private int brushSize = 3;
    private double prevX, prevY;


    private Client client;
    private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        this.player = player;
    }

    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }


    @FXML
    public void initialize() throws IOException {

        gc = drawingCanvas.getGraphicsContext2D();

        drawingCanvas.setOnMouseClicked(e -> {
            prevX = e.getX();
            prevY = e.getY();
        });

        drawingCanvas.setOnMouseDragged(e -> {
            double x = e.getX();
            double y = e.getY();

            gc.setStroke(brushColor);
            gc.setLineWidth(brushSize);
            gc.strokeLine(prevX, prevY, x, y);
            sendDrawMessage(prevX, prevY, x, y);

        });
    }

    @FXML public void redButtonPressed(){brushColor = Color.RED;}
    @FXML public void orangeButtonPressed(){brushColor = Color.ORANGE;}
    @FXML public void yellowButtonPressed(){brushColor = Color.YELLOW;}
    @FXML public void greenButtonPressed(){brushColor = Color.GREEN;}
    @FXML public void blueButtonPressed(){brushColor = Color.BLUE;}
    @FXML public void purpleButtonPressed(){brushColor = Color.PURPLE;}
    @FXML public void greyButtonPressed(){brushColor = Color.GRAY;}
    @FXML public void blackButtonPressed(){brushColor = Color.BLACK;}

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


    @FXML
    private void endGameButtonPressed(){
        client.sendData("END");
        stateManager.switchToScore();
    }

    public void receiveMessage(String message){
        if (message.startsWith("CORRECT ANSWER")){
            String cor = completeLocation.getText();
            int c = Integer.parseInt(cor.split("/")[0]);
            c += 1;
            String mess = String.valueOf(c).concat("|").concat(cor.split("/")[1]);
            completeLocation.setText(mess);
            guessChat.appendText("Correct Guess");
        }
        else if (message.startsWith("WORD") && Integer.parseInt(message.split("\\|")[1]) == player.getClientId()){
            guesserPrompt.setVisible(false);
            wordGuess.setVisible(false);
            pastGuesses.setVisible(false);
            canvasShield.setVisible(false);
            player.setDrawing(true);
            wordToDraw.setText(message.split("\\|")[2]);
        }
        else if (message.startsWith("WORD") && Integer.parseInt(message.split("\\|")[1]) != player.getClientId()){
            guesserPrompt.setVisible(true);
            wordGuess.setVisible(true);
            pastGuesses.setVisible(true);
            canvasShield.setVisible(true);
            player.setDrawing(false);
        }
        else if (message.startsWith("GUESS")){
            String[] mess = message.split("\\|");
            String guess = mess[1];
            guessChat.appendText(guess);
        }
        else if (message.startsWith("TIME")){
            String[] mess = message.split("\\|");
            String time = mess[1];
            timerLocation.setText("0:".concat(time));
        }
        else if (message.startsWith("DRAW|" )&& !player.isDrawing()){
            String[] p = message.split("\\|");

            double x1 = Double.parseDouble(p[1]);
            double y1 = Double.parseDouble(p[2]);
            double x2 = Double.parseDouble(p[3]);
            double y2 = Double.parseDouble(p[4]);

            Color color = Color.web(p[5]);
            int size = Integer.parseInt(p[6]);
            gc.setStroke(color);
            gc.setLineWidth(size);
            gc.strokeLine(x1, y1, x2, y2);
        }
    }

    @FXML void guessInput(ActionEvent event){
        String temp = wordGuess.getText();
        wordGuess.clear();

        client.sendData("GUESS|" + player.getClientId() + "|" + temp);

        pastGuesses.appendText("\n" + temp);
        guessChat.appendText("\n" + temp);
    }

    private void sendDrawMessage(double x1,  double y1, double x2, double y2){
        String mess = String.format("DRAW|%f|%f|%f|%f|%s|%d", x1, y1, x2, y2, brushColor.toString(), brushSize);
        client.sendData(mess);
    }
}
