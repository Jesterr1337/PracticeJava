import java.util.*;

public class task1 {
    public static void main(String[] args) throws Exception {
        System.out.println("=== ДОШКА ПРІОРИТЕТІВ (ENUMMAP + ITERATOR) ===");
        enum Priority { LOW, MEDIUM, HIGH, CRITICAL }
        EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);
        for (Priority p : Priority.values()) board.put(p, new ArrayList<>());
        board.get(Priority.LOW).addAll(List.of("Оновити README проєкту", "Очистити старі логи [DONE]"));
        board.get(Priority.MEDIUM).addAll(List.of("Додати unit-тести для сервісу", "Налаштувати GitHub Actions [DONE]"));
        board.get(Priority.HIGH).addAll(List.of("Оптимізувати SQL-запит", "Виправити баг авторизації [DONE]"));
        board.get(Priority.CRITICAL).addAll(List.of("Усунути витік пам'яті на проді", "Відновити резервну копію БД [DONE]"));
        for (var e : board.entrySet()) System.out.println(e.getKey()+" ("+e.getValue().size()+"): "+e.getValue());
        System.out.println("Загалом: "+board.values().stream().mapToInt(List::size).sum());
        try { board.put(null, new ArrayList<>()); } catch (NullPointerException e) { System.out.println("EnumMap не допускає null-ключ: індексація використовує enum.ordinal()."); }
        int removed=0;
        for (var e : board.entrySet()) { Iterator<String> it=e.getValue().iterator(); while(it.hasNext()) { String task=it.next(); if(task.contains("[DONE]")) { System.out.println("Видалено ["+e.getKey()+"]: "+task); it.remove(); removed++; } } }
        System.out.println("Всього видалено: "+removed);
        for (var e : board.entrySet()) System.out.println(e.getKey()+" ("+e.getValue().size()+"): "+e.getValue());
        System.out.println("Залишилося: "+board.values().stream().mapToInt(List::size).sum());
    }
}
