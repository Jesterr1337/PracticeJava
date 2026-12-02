package practice13;
import java.util.*;
public class task5 {public static String login(HashMap<String,String>db,String user,String pass){if(!db.containsKey(user))return "Користувача не знайдено";if(db.get(user).equals(pass))return "Вхід успішний";return "Невірний пароль";}public static void main(String[] args){HashMap<String,String>db=new HashMap<>();db.put("max","java123");db.put("anna","qwerty");db.put("oleh","pass1");db.put("iryna","hello");System.out.println(login(db,"max","java123"));System.out.println(login(db,"max","wrong"));System.out.println(login(db,"unknown","123"));}}
