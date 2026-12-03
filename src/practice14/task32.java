import java.util.*;

public class task32 {
    public static void main(String[] args) throws Exception {
        Map<Integer,String> m=new HashMap<>();for(int i=0;i<50000;i++)m.put(i,"VAL-"+i);long s=System.nanoTime();for(int i=0;i<1000;i++)m.containsKey(i);long a=System.nanoTime()-s;s=System.nanoTime();for(int i=0;i<1000;i++)m.containsValue("VAL-"+(i+49000));long b=System.nanoTime()-s;int[] arr=new int[1000000];for(int i=0;i<arr.length;i++)arr[i]=i;int target=999999,steps=0;for(int x:arr){steps++;if(x==target)break;}int lo=0,hi=arr.length-1,bs=0;while(lo<=hi){bs++;int mid=(lo+hi)>>>1;if(arr[mid]==target)break;if(arr[mid]<target)lo=mid+1;else hi=mid-1;}System.out.println("containsKey ms="+a/1e6+", containsValue ms="+b/1e6+", linear steps="+steps+", binary steps="+bs);
    }

}
