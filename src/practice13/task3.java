package practice13;
import java.util.*;
public class task3 {public static void main(String[] args){HashMap<String,String> settings=new HashMap<>();settings.put("theme","dark");settings.put("lang","uk");System.out.println("putIfAbsent theme: "+settings.putIfAbsent("theme","light"));System.out.println("putIfAbsent fontSize: "+settings.putIfAbsent("fontSize","14"));System.out.println(settings);System.out.println("replace lang: "+settings.replace("lang","en"));System.out.println("replace missingKey: "+settings.replace("missingKey","123"));System.out.println(settings);}}
