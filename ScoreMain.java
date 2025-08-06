public class ScoreMain {
    public static void main(String[] args) {
        ScoreSource scoreSource = new ScoreSource("Thai 0 - 0 UAE");
        ScoreListener scoreDisplay1 = new ScoreListener();
        ScoreListener scoreDisplay2 = new ScoreListener();

        scoreSource.addScoreListener(scoreDisplay1);
        scoreSource.addScoreListener(scoreDisplay2);

        scoreSource.setScoreLine("Thai 1 - 0 UAE");
        scoreSource.setScoreLine("Thai 1 - 1 UAE");
        scoreSource.setScoreLine("Thai 2 - 1 UAE");
    }
}
