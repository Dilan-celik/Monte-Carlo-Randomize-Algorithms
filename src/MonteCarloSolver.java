import java.util.Random;

public class MonteCarloSolver {
    private final Random rand;

    public MonteCarloSolver(int studentNo) {
        this.rand = new Random(studentNo);
    }

    public boolean searchTarget(int[] data, int k) {
        int n = data.length;
        for (int i = 0; i < k; i++) {
            if (data[rand.nextInt(n)] % 7 == 0) return true;
        }
        return false;
    }
}