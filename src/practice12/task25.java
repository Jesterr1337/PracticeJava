import java.util.*;

class task25 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class ArithmeticProgression implements Iterable<Double> {
            private final double first, step;
            private final int count;
            ArithmeticProgression(double first, double step, int count) {
                if (count < 0) throw new IllegalArgumentException("count має бути >= 0");
                this.first = first; this.step = step; this.count = count;
            }
            public Iterator<Double> iterator() {
                return new Iterator<>() {
                    private int index;
                    public boolean hasNext() { return index < count; }
                    public Double next() {
                        if (!hasNext()) throw new NoSuchElementException();
                        return first + index++ * step;
                    }
                };
            }
        }
        static void run() {
            header(25, "ArithmeticProgression");
            ArithmeticProgression p = new ArithmeticProgression(2, 3, 6);
            double sum = 0;
            for (double v : p) { System.out.print(v + " "); sum += v; }
            double formula = 6 * (2 * 2 + (6 - 1) * 3) / 2.0;
            System.out.println("\nСума через for-each = " + sum + ", за формулою = " + formula);
        }
    }
