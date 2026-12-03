import java.util.*;

public class task31 {
    public static void main(String[] args) throws Exception {
        LinkedHashMap<Character,Integer> f=new LinkedHashMap<>();for(char c:"abacabad".toCharArray())f.merge(c,1,Integer::sum);Character result=null;for(var e:f.entrySet())if(e.getValue()==1){result=e.getKey();break;}System.out.println("abacabad -> "+result+", swiss -> "+firstUnique("swiss"));
    }
    static Character firstUnique(String s){Map<Character,Integer> m=new LinkedHashMap<>();for(char c:s.toCharArray())m.merge(c,1,Integer::sum);for(var e:m.entrySet())if(e.getValue()==1)return e.getKey();return null;}
}
