import java.util.*;

class task24 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static List<Integer> mergeUnique(List<Integer> a, List<Integer> b) {
            Iterator<Integer> ia = a.iterator(), ib = b.iterator();
            Integer x = ia.hasNext() ? ia.next() : null;
            Integer y = ib.hasNext() ? ib.next() : null;
            List<Integer> result = new ArrayList<>();
            while (x != null || y != null) {
                int value;
                if (y == null || (x != null && x <= y)) {
                    value = x; x = ia.hasNext() ? ia.next() : null;
                } else {
                    value = y; y = ib.hasNext() ? ib.next() : null;
                }
                if (result.isEmpty() || result.get(result.size() - 1) != value)
                    result.add(value);
            }
            return result;
        }
        static void run() {
            header(24, "Merge двох відсортованих списків");
            System.out.println(mergeUnique(List.of(1,4,7,12,20), List.of(2,4,9,12,15,25)));
        }
    }
