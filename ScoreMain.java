import java.util.Scanner;

public class ScoreMain {
    public static void main(String[] args) {
        ScoreSource scoreSource = new ScoreSource();
        ScoreListener scoreDisplay1 = new ScoreListener();
        ScoreListener scoreDisplay2 = new ScoreListener();

        scoreSource.addScoreListener(scoreDisplay1);
        scoreSource.addScoreListener(scoreDisplay2);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                scanner.close();
                break;
            } else {
                scoreSource.setScoreLine(input);
            }
        }
    }
}
