import java.util.*;

public class task33 {
    public static void main(String[] args) throws Exception {
        Map<Integer,String> docs=Map.of(1,"java map collections",2,"java generics map",3,"big data algorithms",4,"map index java");Map<String,Set<Integer>> index=new HashMap<>();for(var d:docs.entrySet())for(String w:d.getValue().toLowerCase().split("\\s+"))index.computeIfAbsent(w,k->new TreeSet<>()).add(d.getKey());System.out.println("Inverted index="+index+", search java="+index.getOrDefault("java",Set.of()));
    }

}
