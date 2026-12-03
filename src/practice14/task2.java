import java.util.*;

public class task2 {
    public static void main(String[] args) throws Exception {
        LinkedHashMap<String,Double> m=new LinkedHashMap<>();m.put("Ноутбук",32000.0);m.put("Миша",850.0);m.put("Клавіатура",2100.0);m.put("Монітор",9800.0);m.put("Навушники",1600.0);for(String k:m.keySet())System.out.println("Товар: "+k);double sum=0;for(double v:m.values())sum+=v;var max=m.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow();System.out.println("Сума="+sum+", найдорожчий="+max+", instanceof Map="+(m instanceof Map));
    }

}
