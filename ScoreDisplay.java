public class ScoreDisplay implements ScoreListener {

    @Override
    public void updateScore(ScoreEvent event) {
        System.out.println("Live Score: " + event.getScore());
    }

}
