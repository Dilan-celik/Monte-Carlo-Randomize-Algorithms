import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        final int N = 100_000;
        final int STUDENT_NO = 22;
        final int K = 50;
        final int TRIALS = 100;

        int[] data = DataGenerator.generateData(N, STUDENT_NO);
        MonteCarloSolver solver = new MonteCarloSolver(STUDENT_NO);
        List<Long> timeResults = new ArrayList<>();
        int errorCount = 0;

        for (int i = 0; i < TRIALS; i++) {
            long start = System.nanoTime();
            if (!solver.searchTarget(data, K)) errorCount++;
            timeResults.add(System.nanoTime() - start);
        }

        double mean = StatsEngine.getMean(timeResults);
        double stdDev = StatsEngine.getStdDev(timeResults, mean);
        double theoreticalError = Math.pow(6.0 / 7.0, K);

        System.out.println("=== MONTE CARLO DENEY RAPORU ===");
        System.out.println("Öğrenci No (Seed): " + STUDENT_NO);
        System.out.println("Veri Boyutu (n): " + N);
        System.out.println("İterasyon (k): " + K);
        System.out.println("--------------------------------");
        System.out.println("Teorik Hata Olasılığı: " + String.format("%.8f", theoreticalError));
        System.out.println("Deneysel Hata Oranı: " + (double) errorCount / TRIALS);
        System.out.println("Ortalama Süre: " + String.format("%.2f", mean) + " ns");
        System.out.println("Standart Sapma: " + String.format("%.2f", stdDev) + " ns");
    }
}