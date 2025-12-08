import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import java.io.*;
import java.util.*;

/**
 * ClientPlayerController contains all the logic behind the player UI.
 */
public class ClientPlayerController {

    /**
     * Buttons are for the drawer, allows them to select different colors and erase
     */
    @FXML private Button blackButton;    @FXML private Button blueButton;    @FXML private Button purpleButton;    @FXML private Button redButton;
    @FXML private Button greenButton;    @FXML private Button greyButton;    @FXML private Button orangeButton;    @FXML private Button yellowButton;

    @FXML private Button eraserButton;
    @FXML private Button paintBrushButton;


    /**
     * guessChat is a live chat of all user guesses
     * drawingCanvas is where the drawer draws their picture
     * CanvasShield hides the drawing tools from the non-drawers
     * timerLocation is where the timer is displayed
     * completeLocation shows how many users are done with the drawing
     * pastGuesses shows an individual user's past guesses
     */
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

    /**
     * Client is the client corresponding to the controller
     * Player is the player corresponding to the controller
     * stateManager is the ClientStateManager that handles if the UI needs to be changed
     */
    private Client client;
    private Player player;
    private ClientStateManager stateManager;

    /**
     * SetClient takes a client and player to be set to the member variables
     * @param client a client object
     * @param player a player object
     */
    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        this.player = player;
    }

    /**
     * SetStateManager takes a ClientStateManager and assigns it to the matching member variable
     * @param manager
     */
    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }

    /**
     * Initialize sets up the GUI for the user
     * @throws IOException if there is a connection issue between the client and server
     */
    @FXML
    public void initialize() throws IOException {

        gc = drawingCanvas.getGraphicsContext2D(); // logic for setting up the canvas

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

            prevX = x;
            prevY = y;
        });
    }

    /**
     * ButtonPressed fxml functions that change the color depending on the button
     */
    @FXML public void redButtonPressed(){brushColor = Color.RED;}
    @FXML public void orangeButtonPressed(){brushColor = Color.ORANGE;}
    @FXML public void yellowButtonPressed(){brushColor = Color.YELLOW;}
    @FXML public void greenButtonPressed(){brushColor = Color.GREEN;}
    @FXML public void blueButtonPressed(){brushColor = Color.BLUE;}
    @FXML public void purpleButtonPressed(){brushColor = Color.PURPLE;}
    @FXML public void greyButtonPressed(){brushColor = Color.GRAY;}
    @FXML public void blackButtonPressed(){brushColor = Color.BLACK;}

    /**
     * PaintBrushButtonPressed sets the color to black and changes the size to 3
     */
    @FXML
    public void paintBrushButtonPressed(){
        brushColor = Color.BLACK;
        brushSize = 3;
    }

    /**
     * EraserButtonPressed changes the color to black(same as canvas background) and changes the size to 6
     */
    @FXML
    public void eraserButtonPressed(){
        brushColor = Color.WHITE;
        brushSize = 6;
    }

    /**
     * EndGameButtonPressed lets the user know that the round is over and has the stateManager set the UI display to score
     */
    @FXML
    private void endGameButtonPressed(){
        client.sendData("END");
        stateManager.switchToScore();
    }

    /**
     * ReceiveMessage takes in a message from the server and changes display accordingly
     * @param message the string sent from the server
     */
    public void receiveMessage(String message){
        Platform.runLater(new Runnable() { // all within runnable to avoid race condition
            @Override
            public void run() {
                if (message.startsWith("CORRECT ANSWER")) { // if someone's guess is correct
                    String cor = completeLocation.getText(); //
                    int c = Integer.parseInt(cor.split("/")[0] + 1);
                    String mess = String.valueOf(c).concat("|").concat(cor.split("/")[1]);
                    completeLocation.setText(mess);
                    guessChat.appendText("Correct Guess");
                } else if (message.startsWith("WORD") && Integer.parseInt(message.split("\\|")[1]) == player.getClientId()) { // if you are the drawer
                    guesserPrompt.setVisible(false); // hide all guess UI from the drawer
                    wordGuess.setVisible(false);
                    pastGuesses.setVisible(false);
                    canvasShield.setVisible(false);
                    player.setDrawing(true); // set their player boolean to true
                    drawingCanvas.setDisable(false);// allows user to draw
                    gc.clearRect(0,0, drawingCanvas.getWidth(),drawingCanvas.getHeight()); // clears the canvas for the next drawer
                    wordToDraw.setText(message.split("\\|")[2]); // and put the word to draw on the TextField
                } else if (message.startsWith("WORD")) { // if a user is a guesser
                    guesserPrompt.setVisible(true); // show all guess UI to the guessers
                    wordGuess.setVisible(true);
                    pastGuesses.setVisible(true);
                    canvasShield.setVisible(true);
                    player.setDrawing(false); // set their player drawing boolean to false
                    drawingCanvas.setDisable(true); // disables mouse drawing for guessers
                } else if (message.startsWith("GUESS")) { // if someone made a guess
                    String[] mess = message.split("\\|");
                    String guess = mess[1];
                    guessChat.appendText(guess); // add the guess to the guessChat
                } else if (message.startsWith("TIME")) { // if the timer decrements
                    String[] mess = message.split("\\|");
                    String time = mess[1];
                    timerLocation.setText("0:".concat(time)); // decrement the timer
                } else if (message.startsWith("DRAW|") && !player.isDrawing()) { // drawing update for other players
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
                } else if (message.startsWith("END")) {
                    stateManager.switchToScore();
                }
            }
        });
    }

    /**
     * GuessInput is a fxml function that, upon a guess from the user, puts it in the guess logs and sends the guess to the server
     * @param event the entering at the TextField
     */
    @FXML void guessInput(ActionEvent event){
        String temp = wordGuess.getText();
        wordGuess.clear();

        client.sendData("GUESS|" + player.getClientId() + "|" + temp);

        pastGuesses.appendText("\n" + temp);
        guessChat.appendText("\n" + temp);
    }

    /**
     * SendDrawMessage is how the drawers displays their drawing to all the other users in the game
     * @param x1  x coordinate of 1st draw action
     * @param y1  y coordinate of 1st draw action
     * @param x2 x coordinate of 2nd draw action
     * @param y2 y coordinate of 2nd draw action
     */
    private void sendDrawMessage(double x1,  double y1, double x2, double y2){
        String mess = String.format("DRAW|%f|%f|%f|%f|%s|%d", x1, y1, x2, y2, brushColor.toString(), brushSize);
        client.sendData(mess);
    }
}
