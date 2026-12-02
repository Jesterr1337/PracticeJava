package practice13;
import java.util.*;
public class task16 {public static void main(String[] args){String[]categories={"Їжа","Техніка","Їжа","Одяг","Техніка","Їжа"};double[]amounts={250.0,12000.0,180.5,1500.0,4500.0,320.0};HashMap<String,Double>total=new HashMap<>();for(int i=0;i<categories.length;i++)total.put(categories[i],total.getOrDefault(categories[i],0.0)+amounts[i]);String top="";double max=-1;for(Map.Entry<String,Double>e:total.entrySet())if(e.getValue()>max){max=e.getValue();top=e.getKey();}System.out.println(total);System.out.println("Найбільші витрати: "+top+" = "+max);}}
