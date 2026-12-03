import java.util.*;

public class task22 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> source=Map.of("one",1,"two",2);Map<Object,Number> target=new LinkedHashMap<>();source.forEach(target::put);System.out.println("Копія через PECS: "+target);Map<String,Double> numeric=Map.of("A",1.5,"B",2.5);printNumeric(numeric);
    }
    static void printNumeric(Map<?,? extends Number> m){System.out.println("Numeric map: "+m);}
}
