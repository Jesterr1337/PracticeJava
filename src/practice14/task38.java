import java.util.*;

public class task38 {
    public static void main(String[] args) throws Exception {
        List<String> words=List.of("eat","tea","tan","ate","nat","bat","tab");Map<String,List<String>> groups=new HashMap<>();for(String w:words){char[] c=w.toCharArray();Arrays.sort(c);groups.computeIfAbsent(new String(c),k->new ArrayList<>()).add(w);}System.out.println(groups+"; складність O(n*k log k)");
    }

}
