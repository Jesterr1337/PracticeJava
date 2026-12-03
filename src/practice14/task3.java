import java.util.*;

public class task3 {
    public static void main(String[] args) throws Exception {
        LinkedHashMap<String,String> m=new LinkedHashMap<>(16,.75f,true);for(String s:List.of("home","catalog","cart","profile"))m.put(s,"page:"+s);System.out.println(m.keySet());m.get("home");m.get("catalog");System.out.println("Після доступу: "+m.keySet());
    }

}
