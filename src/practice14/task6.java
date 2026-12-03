import java.util.*;

public class task6 {
    public static void main(String[] args) throws Exception {
        TreeMap<Integer,String> rank=new TreeMap<>(Collections.reverseOrder());rank.put(1800,"A");rank.put(2200,"B");rank.put(1500,"C");rank.put(1950,"D");rank.put(2450,"E");System.out.println("Рейтинг="+rank+", діапазон="+rank.subMap(2000,true,1500,true));TreeMap<String,Integer> byLength=new TreeMap<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));for(String s:List.of("Java","Map","Collections","API","Tree"))byLength.put(s,s.length());System.out.println(byLength);
    }

}
