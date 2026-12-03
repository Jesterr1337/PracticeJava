import java.util.*;
import java.time.*;

public class task10 {
    public static void main(String[] args) throws Exception {
        EnumMap<DayOfWeek,List<String>> schedule=new EnumMap<>(DayOfWeek.class);schedule.computeIfAbsent(DayOfWeek.FRIDAY,d->new ArrayList<>()).add("Java");schedule.computeIfAbsent(DayOfWeek.MONDAY,d->new ArrayList<>()).add("Математика");schedule.computeIfAbsent(DayOfWeek.WEDNESDAY,d->new ArrayList<>()).add("Бази даних");System.out.println(schedule);
    }

}
