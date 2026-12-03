import java.util.*;

public class task30 {
    public static void main(String[] args) throws Exception {
        class Counter{long calls=0;long naive(int n){calls++;if(n<2)return n;return naive(n-1)+naive(n-2);}long memo(int n,Map<Integer,Long> c){calls++;if(n<2)return n;if(c.containsKey(n))return c.get(n);long v=memo(n-1,c)+memo(n-2,c);c.put(n,v);return v;}}Counter c=new Counter();long s=System.nanoTime();long a=c.naive(35);long naiveCalls=c.calls;long tn=System.nanoTime()-s;c.calls=0;s=System.nanoTime();long b=c.memo(35,new HashMap<>());long memoCalls=c.calls;long tm=System.nanoTime()-s;System.out.println("fib="+a+"/"+b+", naive calls="+naiveCalls+", memo calls="+memoCalls+", ms="+tn/1e6+"/"+tm/1e6);
    }

}
