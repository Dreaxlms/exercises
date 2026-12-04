public class ScoreCalculator {
    public static int calculateScore(int[] pars, int[] strokes) {
        if (pars.length != strokes.length) {
            throw new IllegalArgumentException("Pars and strokes must contain the same number of holes.");
        }

        int totalScore = 0;
        for (int i = 0; i < pars.length; i++) {
            totalScore += strokes[i] - pars[i];
        }
        return totalScore;
    }
}
