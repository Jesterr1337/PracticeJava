import java.util.*;

public class task17 {
    public static void main(String[] args) throws Exception {
        class Repository<K,V>{private final Map<K,V> storage=new LinkedHashMap<>();void save(K id,V entity){if(id==null||entity==null)throw new IllegalArgumentException();storage.put(id,entity);}V findById(K id){return storage.get(id);}boolean deleteById(K id){return storage.remove(id)!=null;}Map<K,V> findAllSnapshot(){return new LinkedHashMap<>(storage);}}Repository<Integer,String> students=new Repository<>();students.save(1,"Анна");students.save(2,"Богдан");Repository<String,Double> rates=new Repository<>();rates.save("USD",41.2);System.out.println(students.findAllSnapshot()+"; "+rates.findById("USD"));
    }

}
