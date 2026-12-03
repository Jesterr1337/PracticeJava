import java.util.*;
import java.util.concurrent.*;

public class task11 {
    public static void main(String[] args) throws Exception {
        Map<String,Map<String,String>> results=new LinkedHashMap<>();Map<String,String> a=new HashMap<>();try{a.put(null,"v");a.put("k",null);}catch(Exception e){}results.put("HashMap",a);Map<String,String> t=new TreeMap<>();try{t.put(null,"v");}catch(NullPointerException e){System.out.println("TreeMap null key: NPE");}t.put("k",null);results.put("TreeMap",t);enum E{A}Map<E,String> em=new EnumMap<>(E.class);try{em.put(null,"v");}catch(NullPointerException e){System.out.println("EnumMap null key: NPE");}em.put(E.A,null);System.out.println("EnumMap null value allowed: "+em);Map<String,String> c=new ConcurrentHashMap<>();try{c.put(null,"v");}catch(NullPointerException e){System.out.println("ConcurrentHashMap null key: NPE");}try{c.put("k",null);}catch(NullPointerException e){System.out.println("ConcurrentHashMap null value: NPE");}System.out.println("HashMap accepts both nulls: "+a);
    }

}
