import java.util.Scanner;

public class On_Par {

    static Scanner input = new Scanner(System.in);

    public static int scores() {
        int[] pars = new int[18];
        int[] strokes = new int[18];
        int total = 0;

        for (int i = 0; i < pars.length; i++) {
            System.out.println("Enter Par for Hole " + (i + 1));
            pars[i] = input.nextInt();
            System.out.println("Enter scores for Hole " + (i + 1));
            strokes[i] = input.nextInt();

            total += strokes[i] - pars[i];
            System.out.println(total);
        }

        return ScoreCalculator.calculateScore(pars, strokes);
    }

    static void main(String[] args) {
        int total = On_Par.scores();
        System.out.println(total);
    }
}