import java.util.*;

public class task23 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> a=Map.of("apples",3,"oranges",2),b=Map.of("apples",4,"pears",5);Map<String,Integer> merged=new LinkedHashMap<>(a);b.forEach((k,v)->merged.merge(k,v,Integer::sum));System.out.println(merged);Map<String,String> x=Map.of("A","red"),y=Map.of("A","blue","B","green");Map<String,String> z=new LinkedHashMap<>(x);y.forEach((k,v)->z.merge(k,v,(u,w)->u+", "+w));System.out.println(z);
    }

}
