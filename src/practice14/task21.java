import java.util.*;

public class task21 {
    public static void main(String[] args) throws Exception {
        class FrequencyCounter<T>{Map<T,Integer> counts=new HashMap<>();void record(T x){counts.merge(x,1,Integer::sum);}int getCount(T x){return counts.getOrDefault(x,0);}T getMostFrequent(){return counts.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);}}FrequencyCounter<String> words=new FrequencyCounter<>();for(String w:"java map java generics map java".split(" "))words.record(w);System.out.println(words.counts+" most="+words.getMostFrequent());FrequencyCounter<Character> chars=new FrequencyCounter<>();for(char c:"hello world".toCharArray())if(!Character.isWhitespace(c))chars.record(c);System.out.println(chars.counts);
    }

}
