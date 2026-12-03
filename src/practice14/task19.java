import java.util.*;

public class task19 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> names=Map.of("z",1,"a",2,"m",3);Map<Integer,String> ids=Map.of(9,"x",2,"y",5,"z");System.out.println("sorted="+sortByKey(names)+", max="+findMaxKey(ids));
    }
    static <K extends Comparable<K>,V> TreeMap<K,V> sortByKey(Map<K,V> m){return new TreeMap<>(m);} static <K extends Comparable<K>,V> K findMaxKey(Map<K,V> m){return m.isEmpty()?null:Collections.max(m.keySet());}
}
