import java.util.EventListener;

public interface ScoreListener extends EventListener {
    void updateScore(ScoreEvent event);
}
