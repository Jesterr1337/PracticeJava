import java.util.*;

public class task2 {
    public static void main(String[] args) throws Exception {
        System.out.println("=== РЕЙТИНГ ГРАВЦІВ (HASHMAP + TREEMAP) ===");
        class LeaderboardRegistry {
         private final Map<String,Integer> playerScores=new HashMap<>();
         private final NavigableMap<Integer,String> rankedPlayers=new TreeMap<>(Collections.reverseOrder());
         void registerOrUpdatePlayer(String name,int score) { if(name==null||name.isBlank()) throw new IllegalArgumentException("Некоректний нікнейм"); Integer old=playerScores.put(name,score); if(old!=null) rankedPlayers.remove(old); rankedPlayers.put(score,name); }
         int getScore(String name) { return playerScores.getOrDefault(name,-1); }
         void printTopPlayers(int limit) { int i=0; for(var e:rankedPlayers.entrySet()) { if(i++==limit) break; System.out.println(e.getValue()+" — "+e.getKey()); } }
         Map<Integer,String> getPlayersInScoreRange(int max,int min) { return new TreeMap<>(rankedPlayers.subMap(max,true,min,true)); }
         Map<String,Integer> getScoresSnapshot() { return new HashMap<>(playerScores); }
         NavigableMap<Integer,String> ranking() { return Collections.unmodifiableNavigableMap(rankedPlayers); }
        }
        LeaderboardRegistry r=new LeaderboardRegistry();
        r.registerOrUpdatePlayer("CyberWolf",1450); r.registerOrUpdatePlayer("NovaStar",2100); r.registerOrUpdatePlayer("ByteNinja",1820); r.registerOrUpdatePlayer("PixelQueen",2480); r.registerOrUpdatePlayer("ShadowFox",1290); r.registerOrUpdatePlayer("IronByte",1960);
        r.registerOrUpdatePlayer("ByteNinja",2220);
        System.out.println("NovaStar="+r.getScore("NovaStar")+", GhostPlayer="+r.getScore("GhostPlayer"));
        System.out.println("Повний рейтинг: "+r.ranking());
        System.out.println("Лідер: "+r.ranking().firstEntry()+", останній: "+r.ranking().lastEntry());
        System.out.println("ТОП-3:"); r.printTopPlayers(3);
        System.out.println("Діапазон [2300..1800]: "+r.getPlayersInScoreRange(2300,1800));
        try { new TreeMap<Integer,String>().put(null,"Test"); } catch(NullPointerException e) { System.out.println("TreeMap відхиляє null-ключ."); }
        Map<String,Integer> snapshot=r.getScoresSnapshot(); snapshot.put("HACKER",99999);
        System.out.println("Після зміни копії HACKER="+r.getScore("HACKER")+", розмір реєстру="+r.getScoresSnapshot().size());
    }
}
