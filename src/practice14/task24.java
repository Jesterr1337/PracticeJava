import java.util.*;

public class task24 {
    public static void main(String[] args) throws Exception {
        Map<String,Double> products=Map.of("Mouse",400.0,"Monitor",700.0,"Laptop",32000.0);Map<String,Double> expensive=new LinkedHashMap<>();products.entrySet().stream().filter(e->e.getValue()>500).forEach(e->expensive.put(e.getKey(),e.getValue()));Map<Integer,String> nums=Map.of(1,"a",2,"b",3,"c",4,"d");System.out.println(expensive+"; even keys="+nums.entrySet().stream().filter(e->e.getKey()%2==0).toList()+"; original="+products);
    }

}
