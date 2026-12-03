import java.util.*;

public class task4 {
    public static void main(String[] args) throws Exception {
        LinkedHashMap<Integer,String> cache=new LinkedHashMap<>(4,.75f,true){protected boolean removeEldestEntry(Map.Entry<Integer,String> e){return size()>3;}};cache.put(1,"one");cache.put(2,"two");cache.put(3,"three");cache.get(1);cache.put(4,"four");System.out.println("LRU cache="+cache+" (витіснено ключ 2)");
    }

}
