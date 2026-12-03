import java.util.*;
import java.util.concurrent.*;

public class task15 {
    public static void main(String[] args) throws Exception {
        ConcurrentHashMap<String,Integer> hits=new ConcurrentHashMap<>();List<Thread> threads=new ArrayList<>();for(int j=0;j<4;j++){Thread t=new Thread(()->{for(int i=0;i<10000;i++)hits.merge("/api/orders",1,Integer::sum);});threads.add(t);t.start();}for(Thread t:threads)t.join();System.out.println("Очікується 40000, отримано: "+hits.get("/api/orders"));
    }

}
