/**
 * Class that represents a player's statuses like the score, host, and name.
 * Utilized to transfer over info between server and clients for displays etc
 */
public class Player {
    private String name;
    private int score;
    private boolean isHost;
    private boolean isDrawing;
    private int clientId;

    /**
     * Creates a fresh player object with default values
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
        score = 0;
        isHost = false;
        isDrawing = false;
        clientId = -1;
    }

    /**
     * Returns if the player is drawing
     * @return boolean true if the player is drawing
     */
    public boolean isDrawing() {
        return isDrawing;
    }

    /**
     * Sets the player's drawing status
     * @param drawing boolean of drawing status
     */
    public void setDrawing(boolean drawing) {
        isDrawing = drawing;
    }

    /**
     * Returns if the player is a Host
     * @return boolean statement of if they are Host
     */
    public boolean isHost() {
        return isHost;
    }

    /**
     * Sets the player as a host with a boolean
     * @param host boolean of whether host or not
     */
    public void setHost(boolean host) {
        isHost = host;
    }

    /**
     * Returns score of the current player
     * @return int of the score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the given player with a given int
     * @param score the given int to set score to
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Returns the name of the current player
     * @return String of the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the players name to given string
     * @param name String of the player's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the ID of the player
     * @param clientId int of players ID
     */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    /**
     * Returns int of client ID
     * @return client ID as an int
     */
    public int getClientId() {
        return clientId;
    }
}
