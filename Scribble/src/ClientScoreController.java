import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.util.ArrayList;

/**
 * ClientScoreController is the controller class that determines the functionality of the score interface
 */
public class ClientScoreController {

    /**
     * playerPlacementList is the ordered list of players based off points
     * firstPlace contains the user with the most points
     * finalResults shows the order of the users
     * winnerLabel shows who won
     */
    @FXML private ListView<String> playerPlacementList;
    @FXML private TextField firstPlace;

    @FXML private Label finalResults;
    @FXML private Label winnerLabel;

    private final ArrayList<ScoreEntry> orderedScores = new ArrayList<>();

    private ClientStateManager stateManager;


    /**
     * SetClient takes in a client and sets it as the listener for the controller
     * @param client as client to be the controllers listener
     */
    public void setClient(Client client) {
        client.setListener(this::receiveMessage);
    }

    /**
     * ReceiveMessage takes in a string from the client and alters the GUI based off of code
     * @param message string that tells the GUI what to do
     */
    public void receiveMessage(String message) {
        if (message.equals("END")) { // if message has end tag then call end the results
            endResults();
            return;
        }

        if (message.startsWith("SCORE")) { // if the message has a score tag
            String[] parts = message.split("\\|", 3);

            String playerName = parts[1]; // get the players name
            int scoreValue =  Integer.parseInt(parts[2]); // get the players score

            // Add or update the score entry (if player already exists, update their score)
            addOrUpdateScoreEntry(playerName, scoreValue);

            // Sort in descending order
            sortScoresDescending();

            // Refresh the UI
            Platform.runLater(new Runnable() {
                @Override
                public void run() {
                    updateListView();
                }
            });
        }

        if (message.startsWith("NEW-ROUND")) { // if it is time to start a new round, then set the display to a new round
            initiateNextRoundTransition();
        }
    }

    /**
     * setStateManger takes in a ClientStateManager and sets it to the member variable for the controller
     * @param manager the desired ClientStateManager
     */
    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }

    /**
     * AddUpdateScoreEntry adds or updates a players score, depending on the status of the player
     * @param name the name of the player
     * @param score their score
     */
    private void addOrUpdateScoreEntry(String name, int score) {
        for (ScoreEntry e : orderedScores) { // for each score in the list
            if (e != null && name.equals(e.getName())) { // if there is no score associated with a player, set the score
                e.setScore(score);
                return;
            }
        }

        // Not found, add new entry
        ScoreEntry newEntry = new ScoreEntry(name, score);
        orderedScores.add(newEntry);
    }

    /**
     * sortScoresDescending sorts the scores in descending order, for the leaderboard to display
     */
    private void sortScoresDescending() {
        int n = orderedScores.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                ScoreEntry a = orderedScores.get(i);
                ScoreEntry b = orderedScores.get(j);
                if (b.getScore() > a.getScore()) {
                    // swap positions
                    orderedScores.set(i, b);
                    orderedScores.set(j, a);
                }
            }
        }
    }

    /**
     * updateListView clears the current placements, and reassigns them based on the updated scores in the list
     */
    private void updateListView() {
        playerPlacementList.getItems().clear();

        for (ScoreEntry entry : orderedScores) {
            String line = entry.getScore() + " — " + entry.getName();
            playerPlacementList.getItems().add(line);
        }

        firstPlace.clear();
        firstPlace.setText(orderedScores.get(0).getName());
    }

    /**
     * endResults sets the visibility of final leaderboard and winner to true
     */
    private void endResults() {
        finalResults.setVisible(true);
        winnerLabel.setVisible(true);
    }

    /**
     * initiateNextRoundTransition starts a timer and after completion, switches the game type with the stateManager
     */
    private void initiateNextRoundTransition() {
        PauseTransition nextRoundTimer = new PauseTransition(Duration.seconds(5));
        nextRoundTimer.setOnFinished(new EventHandler<>() {
            @Override
            public void handle(ActionEvent event) {
                stateManager.switchToGame();
            }
        });
        nextRoundTimer.play();
    }


    /**
     * ScoreEntry is a static class that contains a players name as a string and a players score as an int
     */
    private static class ScoreEntry {
        private final String name;
        private int score;

        public ScoreEntry(String name, int score) {
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }
        public int getScore() {
            return score;
        }
        public void setScore(int score) {
            this.score = score;
        }
    }
}
