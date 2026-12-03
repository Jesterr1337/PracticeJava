import java.util.*;

public class task13 {
    public static void main(String[] args) throws Exception {
        Properties p=new Properties();p.setProperty("db.host","localhost");p.setProperty("db.port","5432");p.setProperty("app.mode","dev");System.out.println(p.getProperty("db.host")+":"+p.getProperty("db.port")+", missing="+p.getProperty("x","default"));String x=new String("KEY"),y=new String("KEY");Map<String,Integer> h=new HashMap<>();h.put(x,1);h.put(y,2);IdentityHashMap<String,Integer> id=new IdentityHashMap<>();id.put(x,1);id.put(y,2);System.out.println("HashMap="+h.size()+", IdentityHashMap="+id.size());WeakHashMap<Object,String> weak=new WeakHashMap<>();Object key=new String("temp");weak.put(key,"value");System.out.println("WeakHashMap demo (GC може прибрати ключ після втрати сильного посилання): "+weak);
    }

}
