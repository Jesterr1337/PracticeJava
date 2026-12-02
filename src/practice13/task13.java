package practice13;
import java.util.*;
public class task13 {public static void main(String[] args){String text="Java це мова і Java це інструмент і Java це круто";HashMap<String,Integer>freq=new HashMap<>();for(String word:text.toLowerCase(Locale.ROOT).split(" "))freq.put(word,freq.getOrDefault(word,0)+1);String most="";int max=0;for(Map.Entry<String,Integer>e:freq.entrySet())if(e.getValue()>max){most=e.getKey();max=e.getValue();}System.out.println("Частоти: "+freq);System.out.println("Найчастіше: "+most+" ("+max+")");}}
