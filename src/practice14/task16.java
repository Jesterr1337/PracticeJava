import java.util.*;

public class task16 {
    public static void main(String[] args) throws Exception {
        class MutableKey{String code;MutableKey(String c){code=c;}void setCode(String c){code=c;}public int hashCode(){return Objects.hash(code);}public boolean equals(Object o){return o instanceof MutableKey k&&Objects.equals(code,k.code);}public String toString(){return code;}}MutableKey k=new MutableKey("A1");Map<MutableKey,String> m=new HashMap<>();m.put(k,"record");System.out.println("До зміни: "+m.get(k));k.setCode("B2");System.out.println("Після зміни ключа: "+m.get(k)+" (небезпека mutable key)");record ImmutableKey(String code){}Map<ImmutableKey,String> safe=new HashMap<>();safe.put(new ImmutableKey("A1"),"safe");System.out.println("Незмінний ключ: "+safe);
    }

}
