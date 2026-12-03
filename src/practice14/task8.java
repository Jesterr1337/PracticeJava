import java.util.*;

public class task8 {
    public static void main(String[] args) throws Exception {
        NavigableMap<Double,String> tariffs=new TreeMap<>();double[] p={99,149,249,399,599,899};for(double x:p)tariffs.put(x,"Тариф "+x);System.out.println("Бюджетні="+tariffs.headMap(300.0,false));System.out.println("Преміум="+tariffs.tailMap(399.0,true));NavigableMap<Double,String> desc=tariffs.descendingMap();desc.put(1200.0,"Ultra");System.out.println("Зміна descendingMap видима в оригіналі: "+tariffs);
    }

}
