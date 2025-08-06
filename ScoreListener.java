public class ScoreListener implements ScoreListenerInterface {

    @Override
    public void scoreChange(ScoreEvent event) {
        System.out.println("Live Score: " + event.getScore());
    }

}
