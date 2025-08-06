public class ScoreMain {
    public static void main(String[] args) {
        ScoreSource scoreSource = new ScoreSource("Thai 0 - 0 UAE");
        ScoreDisplay scoreDisplay1 = new ScoreDisplay();
        ScoreDisplay scoreDisplay2 = new ScoreDisplay();

        scoreSource.addScoreListener(scoreDisplay1);
        scoreSource.addScoreListener(scoreDisplay2);

        scoreSource.updateScore("Thai 1 - 0 UAE");
        scoreSource.updateScore("Thai 1 - 1 UAE");
        scoreSource.updateScore("Thai 2 - 1 UAE");
    }
}
