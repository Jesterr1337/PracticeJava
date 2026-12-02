package practice13;
import java.util.*;
public class task7 {public static void main(String[] args){HashMap<String,Integer>grades=new HashMap<>();grades.put("Java",95);grades.put("Math",88);grades.put("English",91);grades.put("History",76);grades.put("Physics",84);System.out.println("Предмети: "+grades.keySet());int sum=0;for(int v:grades.values())sum+=v;System.out.println("Сума: "+sum+", середній бал: "+(double)sum/grades.size());for(Map.Entry<String,Integer>e:grades.entrySet())System.out.println(e.getKey()+": "+e.getValue());}}
