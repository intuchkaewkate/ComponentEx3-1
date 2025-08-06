import java.util.ArrayList;

public class ScoreSource {
    private String score;

    private ArrayList<ScoreListener> listeners = new ArrayList<>();

    public ScoreSource(String score) {
        this.score = score;
    }

    public void addScoreListener(ScoreListener listener) {
        listeners.add(listener);
    }

    public void removeScoreListener(ScoreListener listener) {
        listeners.remove(listener);
    }

    public void updateScore(String newScore) {
        this.score = newScore;
        ScoreEvent event = new ScoreEvent(this, score);
        for (ScoreListener listener : listeners) {
            listener.updateScore(event);
        }
    }

}