import java.util.*;

public class task5 {
    public static void main(String[] args) throws Exception {
        NavigableMap<Integer,String> m=new TreeMap<>();int[] y={1995,2004,2014,2018,2021,2023};String[] v={"Java 1.0","Java 5 (Generics)","Java 8 (Lambdas)","Java 11 LTS","Java 17 LTS","Java 21 LTS"};for(int i=0;i<y.length;i++)m.put(y[i],v[i]);System.out.println("first="+m.firstKey()+", last="+m.lastKey()+", floor2015="+m.floorKey(2015)+", ceiling2015="+m.ceilingKey(2015));System.out.println(m.subMap(2004,true,2021,true));
    }

}
