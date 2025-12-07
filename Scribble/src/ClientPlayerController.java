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
        BufferedReader bfr = new BufferedReader(new FileReader("Scribble/resources/words.txt"));
        ArrayList<String> words = new ArrayList<>();
        String line;
        while((line = bfr.readLine()) != null){
            words.add(line);
        }
        Random rand = new Random();
        int randNum = rand.nextInt(words.size());
        wordToDraw.setText(words.get(randNum));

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

    @FXML
    private void endGameButtonPressed(){

    }

    public void receiveMessage(String message){
        if (message.startsWith("CORRECT ANSWER")){
            String cor = completeLocation.getText();
            String[] arr = cor.split("/");
            int c = Integer.parseInt(arr[0]);
            c += 1;
            String mess = String.valueOf(c).concat("/").concat(arr[1]);
            completeLocation.setText(mess);
            guessChat.appendText("Correct Guess");
        }
        else if (message.startsWith("DRAWER")){
            guesserPrompt.setVisible(false);
            wordGuess.setVisible(false);
            pastGuesses.setVisible(false);
            canvasShield.setVisible(false);
        }
        else if (message.startsWith("GUESSER")){
            guesserPrompt.setVisible(true);
            wordGuess.setVisible(true);
            pastGuesses.setVisible(true);
            canvasShield.setVisible(true);
        }
        else if (message.startsWith("GUESS")){
            String[] mess = message.split(":");
            String guess = mess[1];
            guessChat.appendText(guess);
        }
        else if (message.startsWith("TIME")){
            String[] mess = message.split(":");
            String time = mess[1];
            timerLocation.setText("0:".concat(time));
        }
    }
}
