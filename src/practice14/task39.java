import java.util.*;
import java.util.concurrent.*;

public class task39 {
    public static void main(String[] args) throws Exception {
        enum Environment{DEV,STAGE,PROD}class ConfigHub{EnumMap<Environment,ConcurrentHashMap<String,String>> cfg=new EnumMap<>(Environment.class);ConfigHub(){for(Environment e:Environment.values())cfg.put(e,new ConcurrentHashMap<>());}void setConfig(Environment e,String k,String v){if(e==null||k==null||v==null)throw new IllegalArgumentException("null config");cfg.get(e).put(k,v);}String getConfig(Environment e,String k,String f){return cfg.get(e).getOrDefault(k,f);}Properties exportAsProperties(Environment e){Properties p=new Properties();p.putAll(cfg.get(e));return p;}}ConfigHub hub=new ConfigHub();hub.setConfig(Environment.DEV,"db.host","localhost");hub.setConfig(Environment.STAGE,"db.host","stage.db");hub.setConfig(Environment.PROD,"db.host","prod.db");System.out.println("DEV="+hub.exportAsProperties(Environment.DEV)+", PROD="+hub.getConfig(Environment.PROD,"db.host","n/a"));
    }

}
