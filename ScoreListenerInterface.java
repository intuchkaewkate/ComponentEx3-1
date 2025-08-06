import java.util.EventListener;

public interface ScoreListenerInterface extends EventListener {
    void scoreChange(ScoreEvent event);
}
