import java.util.*;

public class task26 {
    public static void main(String[] args) throws Exception {
        List<Integer> list=new ArrayList<>();Map<Integer,Boolean> map=new HashMap<>();for(int i=0;i<50000;i++){list.add(i);map.put(i,true);}long s=System.nanoTime();int found=0;for(int i=0;i<10000;i++)if(list.contains(25000+i%50000))found++;long a=System.nanoTime()-s;s=System.nanoTime();for(int i=0;i<10000;i++)if(map.containsKey(25000+i%50000))found++;long b=System.nanoTime()-s;System.out.printf("ArrayList %.2f ms; HashMap %.2f ms; прискорення %.2fx; hits=%d%n",a/1e6,b/1e6,(double)a/Math.max(1,b),found);
    }

}
