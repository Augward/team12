public class Player {
    private String name;
    private int score;
    private boolean isHost;
    private boolean isDrawing;

    public Player(String name) {
        this.name = name;
        score = 0;
        isHost = false;
        isDrawing = false;
    }

    public void send(String message){

    }

    public boolean isDrawing() {
        return isDrawing;
    }

    public void setDrawing(boolean drawing) {
        isDrawing = drawing;
    }

    public boolean isHost() {
        return isHost;
    }

    public void setHost(boolean host) {
        isHost = host;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
