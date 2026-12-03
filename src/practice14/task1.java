import java.util.*;

public class task1 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> data=new LinkedHashMap<>(); data.put("Київ",2950);data.put("Львів",720);data.put("Одеса",1010);data.put("Дніпро",980);data.put("Харків",1420);data.put("Вінниця",370); Map<String,Integer> h=new HashMap<>(data), l=new LinkedHashMap<>(data), t=new TreeMap<>(data); System.out.println("HashMap: "+h);System.out.println("LinkedHashMap: "+l);System.out.println("TreeMap: "+t);
    }

}
