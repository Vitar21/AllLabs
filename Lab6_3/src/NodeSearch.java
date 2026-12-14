public class NodeSearch {
    private static final int iters = 50;

    private double func(double x) {
        return x * x - x + Math.sqrt(x);
    }

    public double search(double a) {
        double left = 1.0;
        double right = Math.sqrt(a) + 1.0;

        for (int i = 0; i < iters; i++) {
            double mid = left + (right - left) / 2.0;
            if (func(mid) < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        return (left + right) / 2.0;
    }
}