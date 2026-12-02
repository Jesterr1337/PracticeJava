package practice13;
import java.util.*;
public class task1 { public static void main(String[] args) {
 HashMap<String,String> phoneBook=new HashMap<>();
 phoneBook.put("Олег","+380501111111"); phoneBook.put("Анна","+380502222222"); phoneBook.put("Максим","+380503333333"); phoneBook.put("Ірина","+380504444444");
 System.out.println("Анна: "+phoneBook.get("Анна")); System.out.println("Тарас: "+phoneBook.get("Тарас"));
 phoneBook.put("Олег","+380509999999"); phoneBook.remove("Максим");
 System.out.println("Розмір: "+phoneBook.size()); System.out.println(phoneBook);
}}
