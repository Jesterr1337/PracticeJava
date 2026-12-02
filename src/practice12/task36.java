import java.util.*;

class task36 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class Interval implements Comparable<Interval> {
            final double start,end;
            Interval(double start,double end) {
                if(start>end) throw new IllegalArgumentException("start має бути <= end");
                this.start=start; this.end=end;
            }
            public int compareTo(Interval o) {
                int c=Double.compare(start,o.start); return c!=0?c:Double.compare(end,o.end);
            }
            public String toString() { return "["+start+"; "+end+"]"; }
        }
        static void run() {
            header(36, "Об'єднання інтервалів");
            TreeSet<Interval> intervals=new TreeSet<>(List.of(
                new Interval(1,4),new Interval(2,6),new Interval(8,10),
                new Interval(9,12),new Interval(1,4),new Interval(14,16),new Interval(15,18)));
            List<Interval> merged=new ArrayList<>();
            Iterator<Interval> it=intervals.iterator();
            while(it.hasNext()) {
                Interval current=it.next();
                if(merged.isEmpty() || current.start>merged.get(merged.size()-1).end) merged.add(current);
                else {
                    Interval prev=merged.remove(merged.size()-1);
                    merged.add(new Interval(prev.start,Math.max(prev.end,current.end)));
                }
            }
            double length=0; for(Interval i:merged) length+=i.end-i.start;
            System.out.println("Об'єднані інтервали: " + merged + ", сумарна довжина=" + length);
        }
    }
