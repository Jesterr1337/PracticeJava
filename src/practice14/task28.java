import java.util.*;

public class task28 {
    public static void main(String[] args) throws Exception {
        int n=100000;Map<Integer,Integer> h=new HashMap<>();Map<Integer,Integer> t=new TreeMap<>();long s=System.nanoTime();for(int i=0;i<n;i++)h.put(i,i);for(int i=0;i<n;i++)h.get(i);long a=System.nanoTime()-s;s=System.nanoTime();for(int i=0;i<n;i++)t.put(i,i);for(int i=0;i<n;i++)t.get(i);long b=System.nanoTime()-s;System.out.printf("HashMap %.2f ms; TreeMap %.2f ms%n",a/1e6,b/1e6);System.out.println("HashMap average O(1); TreeMap O(log n), але підтримує впорядковані діапазони.");
    }

}
