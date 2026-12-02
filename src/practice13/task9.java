package practice13;
import java.util.*;
public class task9 {public static void applyPercentChange(HashMap<String,Double>prices,double percent){for(Map.Entry<String,Double>e:prices.entrySet())e.setValue(e.getValue()*(1+percent/100.0));}public static void main(String[] args){HashMap<String,Double>p=new HashMap<>();p.put("Хліб",30.0);p.put("Молоко",45.0);p.put("Сир",180.0);p.put("Яблука",55.0);p.put("Кава",220.0);applyPercentChange(p,10);applyPercentChange(p,-5);System.out.println(p);}}
