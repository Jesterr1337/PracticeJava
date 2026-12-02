package practice13;
import java.util.*;
public class task2 {
 public static double convertToUah(HashMap<String,Double> rates,String currency,double amount){ if(!rates.containsKey(currency)){System.out.println("Попередження: валюту не знайдено");return 0.0;} return amount*rates.get(currency); }
 public static void main(String[] args){HashMap<String,Double> rates=new HashMap<>();rates.put("USD",41.2);rates.put("EUR",44.8);rates.put("GBP",52.1);System.out.println("100 USD = "+convertToUah(rates,"USD",100));System.out.println("PLN default: "+rates.getOrDefault("PLN",0.0));System.out.println("Є курс 44.8: "+rates.containsValue(44.8));System.out.println("PLN: "+convertToUah(rates,"PLN",100));}
}
