import java.util.*;
import java.util.concurrent.*;

public class task14 {
    public static void main(String[] args) throws Exception {
        Hashtable<String,Integer> h=new Hashtable<>();ConcurrentHashMap<String,Integer> c=new ConcurrentHashMap<>();for(Map<String,Integer> m:List.of(h,c)){try{m.put(null,1);}catch(NullPointerException e){System.out.println(m.getClass().getSimpleName()+" rejects null key");}try{m.put("x",null);}catch(NullPointerException e){System.out.println(m.getClass().getSimpleName()+" rejects null value");}}long s=System.nanoTime();for(int i=0;i<100000;i++){h.put("k"+i,i);h.get("k"+i);}long th=System.nanoTime()-s;s=System.nanoTime();for(int i=0;i<100000;i++){c.put("k"+i,i);c.get("k"+i);}long tc=System.nanoTime()-s;System.out.printf("Hashtable %.2f ms; ConcurrentHashMap %.2f ms%n",th/1e6,tc/1e6);
    }

}
