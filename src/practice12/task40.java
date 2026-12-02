import java.util.*;

class task40 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class Item {
            final String id;
            Item(String id) { this.id=id; }
            public boolean equals(Object o) { return o instanceof Item i && id.equals(i.id); }
            public int hashCode() { return id.hashCode(); }
            public String toString() { return id; }
        }
        interface Describable { String describe(); }
        static abstract class Component implements Describable {
            final String name;
            Component(String name) { this.name=name; }
        }
        static final class SensorComponent extends Component {
            SensorComponent(String name) { super(name); }
            public String describe() { return "Sensor: "+name; }
        }
        static class ComponentBox implements Iterable<Component> {
            private final List<Component> components=new ArrayList<>();
            void add(Component c) { components.add(c); }
            public Iterator<Component> iterator() { return components.iterator(); }
        }
        static void runFinalSummary() {
            header(40, "Фінальний архітектурний підсумок");
            List<Item> raw=List.of(new Item("A"),new Item("B"),new Item("A"),new Item("C"));
            Set<Item> unique=new LinkedHashSet<>(raw);
            Set<Item> other=Set.of(new Item("B"),new Item("D"));
            Set<Item> union=new LinkedHashSet<>(unique); union.addAll(other);
            Set<Item> intersection=new LinkedHashSet<>(unique); intersection.retainAll(other);
            System.out.println("List -> Set: " + unique);
            System.out.println("Об'єднання: " + union + ", перетин: " + intersection);

            List<Integer> numbers=new ArrayList<>(List.of(1,2,3,4,5,6));
            Iterator<Integer> it=numbers.iterator();
            while(it.hasNext()) if(it.next()%2==0) it.remove();
            System.out.println("Після Iterator.remove(): " + numbers);

            ComponentBox box=new ComponentBox();
            box.add(new SensorComponent("Temperature"));
            for(Component c:box) if(c instanceof Describable d) System.out.println(d.describe());
        }
    }
