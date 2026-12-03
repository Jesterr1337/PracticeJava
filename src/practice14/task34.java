import java.util.*;

public class task34 {
    public static void main(String[] args) throws Exception {
        class SimpleLruCache<K,V> extends LinkedHashMap<K,V>{int cap,hits,misses;SimpleLruCache(int c){super(c,.75f,true);cap=c;}protected boolean removeEldestEntry(Map.Entry<K,V> e){return size()>cap;}V fetch(K k){V v=get(k);if(v==null)misses++;else hits++;return v;}double getHitRate(){return hits+misses==0?0:100.0*hits/(hits+misses);}}SimpleLruCache<String,Integer> c=new SimpleLruCache<>(3);c.put("A",1);c.put("B",2);c.put("C",3);for(String k:List.of("A","X","B","Y","C","A"))c.fetch(k);System.out.println(c+" hits="+c.hits+" misses="+c.misses+" rate="+c.getHitRate()+"%");
    }

}
