import java.util.*;

public class task29 {
    public static void main(String[] args) throws Exception {
        System.out.println("listen/silent="+anagram("listen","silent")+", літо/тіло="+anagram("літо","тіло")+", hello/world="+anagram("hello","world"));
    }
    static boolean anagram(String a,String b){if(a.length()!=b.length())return false;Map<Character,Integer> m=new HashMap<>();for(char c:a.toCharArray())m.merge(c,1,Integer::sum);for(char c:b.toCharArray()){int n=m.getOrDefault(c,0);if(n==0)return false;m.put(c,n-1);}return true;}
}
