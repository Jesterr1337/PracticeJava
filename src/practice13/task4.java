package practice13;
import java.util.*;
public class task4 {public static String translate(HashMap<String,String> dict,String word){if(word==null)return "Невідомо";return dict.getOrDefault(word.trim().toLowerCase(Locale.ROOT),"Переклад не знайдено");}public static void main(String[] args){HashMap<String,String>d=new HashMap<>();d.put("apple","яблуко");d.put("book","книга");d.put("cat","кіт");d.put("dog","собака");d.put("house","будинок");d.put("water","вода");for(String w:new String[]{"Apple","  BOOK  ","unknown",null})System.out.println(w+" -> "+translate(d,w));}}
