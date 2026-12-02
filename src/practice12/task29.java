import java.util.*;

class task29 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static class PrimeNumberGenerator implements Iterable<Integer> {
            private final int maxLimit;
            PrimeNumberGenerator(int maxLimit) { this.maxLimit = maxLimit; }
            private boolean prime(int n) {
                if (n < 2) return false;
                for (int d=2; d <= Math.sqrt(n); d++) if (n % d == 0) return false;
                return true;
            }
            public Iterator<Integer> iterator() {
                return new Iterator<>() {
                    int candidate = 2, next = seek();
                    private int seek() {
                        while (candidate <= maxLimit && !prime(candidate)) candidate++;
                        return candidate <= maxLimit ? candidate : -1;
                    }
                    public boolean hasNext() { return next != -1; }
                    public Integer next() {
                        if (!hasNext()) throw new NoSuchElementException();
                        int result = next; candidate++; next = seek(); return result;
                    }
                };
            }
        }
        static void run() {
            header(29, "Генератор простих чисел та число 84");
            Set<Integer> primes = new LinkedHashSet<>();
            for (int p : new PrimeNumberGenerator(100)) { primes.add(p); System.out.print(p + " "); }
            boolean found = false;
            for (int p : primes) if (primes.contains(84-p)) {
                System.out.println("\n84 = " + p + " + " + (84-p)); found=true; break;
            }
            System.out.println("Гіпотеза Гольдбаха для 84: " + found);
        }
    }
