import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OnParTest {
    @Test
    void calculatesTotalScoreRelativeToPar() {
        int[] pars = {4, 3, 5};
        int[] strokes = {5, 3, 4};

        int result = ScoreCalculator.calculateScore(pars, strokes);

        assertEquals(0, result);
    }
}
