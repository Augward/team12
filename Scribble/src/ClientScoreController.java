import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.util.ArrayList;


public class ClientScoreController {

    @FXML private ListView<String> playerPlacementList;
    @FXML private TextField firstPlace;

    @FXML private Label finalResults;
    @FXML private Label winnerLabel;

    private final ArrayList<ScoreEntry> orderedScores = new ArrayList<>();

    private PauseTransition nextRoundTimer;

    private Client client;
    //private Player player;
    private ClientStateManager stateManager;


    public void setClient(Client client, Player player) {
        this.client = client;
        client.setListener(this::receiveMessage);
        //this.player = player;
    }

    public void receiveMessage(String message) {
        if (message.equals("END")) {
            endResults();
            return;
        }

        if (message.startsWith("SCORE")) {
            String[] parts = message.split("\\|", 3);

            String playerName = parts[1];
            int scoreValue =  Integer.parseInt(parts[2]);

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

        if (message.startsWith("NEW-ROUND")) {
            initiateNextRoundTransition();
        }
    }


    public void setStateManager(ClientStateManager manager) {
        stateManager = manager;
    }

    private void addOrUpdateScoreEntry(String name, int score) {
        for (ScoreEntry e : orderedScores) {
            if (e != null && name.equals(e.getName())) {
                e.setScore(score);
                return;
            }
        }

        // Not found, add new entry
        ScoreEntry newEntry = new ScoreEntry(name, score);
        orderedScores.add(newEntry);
    }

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

    private void updateListView() {
        playerPlacementList.getItems().clear();

        for (ScoreEntry entry : orderedScores) {
            String line = entry.getScore() + " — " + entry.getName();
            playerPlacementList.getItems().add(line);
        }

        firstPlace.clear();
        firstPlace.setText(orderedScores.get(0).getName());
    }

    private void endResults() {
        finalResults.setVisible(true);
        winnerLabel.setVisible(true);
    }

    private void initiateNextRoundTransition() {
        nextRoundTimer = new PauseTransition(Duration.seconds(5));
        nextRoundTimer.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                stateManager.switchToGame();
            }
        });
        nextRoundTimer.play();
    }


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
