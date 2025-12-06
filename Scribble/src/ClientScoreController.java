import javafx.fxml.FXML;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class ClientScoreController {
    private int player1Score;
    private int player2Score;
    private int player3Score;
    private int player4Score;
    private int player5Score;

    private String player1Name;
    private String player2Name;
    private String player3Name;
    private String player4Name;
    private String player5Name;

    private final ArrayList<Integer> playerScores = new ArrayList<>(Arrays.asList(player1Score,player2Score,player3Score,player4Score,player5Score));
    private final ArrayList<String> playerNames = new ArrayList<>(Arrays.asList(player1Name,player2Name,player3Name,player4Name,player5Name));

    @FXML private TextField player1ScoreText;

    @FXML private TextField player2ScoreText;

    @FXML private TextField player3ScoreText;

    @FXML private TextField player4ScoreText;

    @FXML private TextField player5ScoreText;

    @FXML private TextField player1NameText;

    @FXML private TextField player2NameText;

    @FXML private TextField player3NameText;

    @FXML private TextField player4NameText;

    @FXML private TextField player5NameText;

    @FXML private void checkPlayerScores(){
        while (true){

        }
    }

    public ArrayList<Integer> getPlayerScores() {
        return playerScores;
    }

    public ArrayList<String> getPlayerNames() {
        return playerNames;
    }
}
