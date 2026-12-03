import java.util.concurrent.*;

public class task12 {
    public static void main(String[] args) throws Exception {
        ConcurrentHashMap<String,Integer> freq=new ConcurrentHashMap<>();freq.putIfAbsent("kotlin",1);freq.putIfAbsent("kotlin",99);for(String w:new String[]{"java","map","generics","java","big-o","map","java"})freq.merge(w,1,Integer::sum);freq.compute("java",(k,v)->v==null?0:v*10);System.out.println(freq);
    }

}
