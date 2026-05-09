import java.util.List;

public class StatsEngine {
    public static double getMean(List<Long> data) {
        return data.stream().mapToLong(Long::longValue).average().orElse(0.0);
    }

    public static double getStdDev(List<Long> data, double mean) {
        double variance = data.stream().mapToDouble(val -> Math.pow(val - mean, 2)).sum() / data.size();
        return Math.sqrt(variance);
    }
}