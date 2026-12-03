import java.util.*;

public class task27 {
    public static void main(String[] args) throws Exception {
        int n=20000;int[] a=new int[n],b=new int[n];for(int i=0;i<n;i++){a[i]=i;b[i]=i+n/2;}long s=System.nanoTime();int naive=0;for(int x:a)for(int y:b)if(x==y)naive++;long t1=System.nanoTime()-s;s=System.nanoTime();Set<Integer> set=new HashSet<>();for(int x:a)set.add(x);int fast=0;for(int x:b)if(set.contains(x))fast++;long t2=System.nanoTime()-s;System.out.println("Перетин: naive="+naive+", fast="+fast+", time ms="+t1/1e6+" / "+t2/1e6);
    }

}
