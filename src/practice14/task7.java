import java.util.*;

public class task7 {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> scores=new HashMap<>();scores.put("Анна",88);scores.put("Богдан",74);scores.put("Віра",95);scores.put("Денис",67);System.out.println("Анна="+scores.getOrDefault("Анна",0)+", Олег="+scores.getOrDefault("Олег",0));scores.putIfAbsent("Олег",80);Map<String,List<Integer>> grades=new HashMap<>();grades.computeIfAbsent("Олег",k->new ArrayList<>()).add(90);scores.replaceAll((k,v)->Math.min(100,v+5));System.out.println(scores+"; оцінки Олега="+grades);
    }

}
