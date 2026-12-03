import java.util.*;

public class task20 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> sales=Map.of("A",12,"B",20,"C",7);Map<Integer,Double> money=Map.of(1,125.5,2,300.0,3,88.25);System.out.println("sales sum="+sumValues(sales)+", max key="+findKeyWithMaxValue(sales));System.out.println("money sum="+sumValues(money)+", max key="+findKeyWithMaxValue(money));
    }
    static <K,V extends Number> double sumValues(Map<K,V> m){double s=0;for(V v:m.values())s+=v.doubleValue();return s;} static <K,V extends Number> K findKeyWithMaxValue(Map<K,V> m){return m.entrySet().stream().max(Comparator.comparingDouble(e->e.getValue().doubleValue())).map(Map.Entry::getKey).orElse(null);}
}
