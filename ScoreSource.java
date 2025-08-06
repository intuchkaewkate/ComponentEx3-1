import java.util.ArrayList;

public class ScoreSource {
    private String score;

    private ArrayList<ScoreListenerInterface> listeners = new ArrayList<>();

    public ScoreSource(String score) {
        this.score = score;
    }

    public void addScoreListener(ScoreListenerInterface listener) {
        listeners.add(listener);
    }

    public void removeScoreListener(ScoreListenerInterface listener) {
        listeners.remove(listener);
    }

    public void setScoreLine(String newScore) {
        this.score = newScore;
        ScoreEvent event = new ScoreEvent(this, score);
        for (ScoreListenerInterface listener : listeners) {
            listener.scoreChange(event);
        }
    }

}