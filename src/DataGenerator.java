import java.util.Random;

public class DataGenerator {
    public static int[] generateData(int n, int studentNo) {
        Random rand = new Random(studentNo);
        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = rand.nextInt(1_000_000);
        }
        return data;
    }
}