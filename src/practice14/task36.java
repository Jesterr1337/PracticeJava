import java.util.*;

public class task36 {
    public static void main(String[] args) throws Exception {
        LinkedHashMap<String,Integer> sessions=new LinkedHashMap<>();sessions.put("s1",5);sessions.put("s2",42);sessions.put("s3",18);sessions.put("s4",65);sessions.put("s5",31);sessions.put("s6",2);try{for(String k:sessions.keySet())if(sessions.get(k)>30)sessions.remove(k);}catch(ConcurrentModificationException e){System.out.println("Видалення в for-each спричинило ConcurrentModificationException.");}sessions.clear();sessions.put("s1",5);sessions.put("s2",42);sessions.put("s3",18);sessions.put("s4",65);sessions.put("s5",31);sessions.put("s6",2);Iterator<Map.Entry<String,Integer>> it=sessions.entrySet().iterator();while(it.hasNext())if(it.next().getValue()>30)it.remove();System.out.println("Активні сесії="+sessions);
    }

}
