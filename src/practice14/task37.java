import java.util.*;

public class task37 {
    public static void main(String[] args) throws Exception {
        Map<String,Double> prices=new HashMap<>();TreeMap<Double,List<String>> idx=new TreeMap<>();String[] sku={"A1","B2","C3","D4","E5","F6"};double[] vals={450,700,700,1200,1500,2200};for(int i=0;i<sku.length;i++){prices.put(sku[i],vals[i]);idx.computeIfAbsent(vals[i],k->new ArrayList<>()).add(sku[i]);}System.out.println("Ціна B2="+prices.get("B2")+", діапазон="+idx.subMap(500.0,true,1500.0,true));
    }

}
