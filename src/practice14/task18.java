import java.util.*;

public class task18 {
    public static void main(String[] args) throws Exception {
        Map<String,String> input=Map.of("Анна","ІПЗ-11","Богдан","ІПЗ-12","Віра","ІПЗ-11","Денис","ІПЗ-12");Map<String,List<String>> out=new LinkedHashMap<>();input.forEach((k,v)->out.computeIfAbsent(v,x->new ArrayList<>()).add(k));System.out.println(out);
    }

}
