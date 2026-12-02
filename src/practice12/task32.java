import java.util.*;

class task32 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        interface Calibratable { void calibrate(); }
        static abstract class AbstractSensor {
            private final String sensorId;
            private boolean active;
            AbstractSensor(String id, boolean active) { sensorId=id; this.active=active; }
            boolean isActive() { return active; }
            public boolean equals(Object o) { return o instanceof AbstractSensor s && sensorId.equals(s.sensorId); }
            public int hashCode() { return sensorId.hashCode(); }
            abstract String type();
        }
        static class TempSensor extends AbstractSensor implements Calibratable {
            TempSensor(String id, boolean active) { super(id,active); }
            public void calibrate() { System.out.println("Калібрування температурного датчика"); }
            String type() { return "Temperature"; }
        }
        static class MotionSensor extends AbstractSensor {
            MotionSensor(String id, boolean active) { super(id,active); }
            String type() { return "Motion"; }
        }
        static class SmokeSensor extends AbstractSensor implements Calibratable {
            SmokeSensor(String id, boolean active) { super(id,active); }
            public void calibrate() { System.out.println("Калібрування датчика диму"); }
            String type() { return "Smoke"; }
        }
        static class SmartHomeHub implements Iterable<AbstractSensor> {
            private final Set<AbstractSensor> sensors=new LinkedHashSet<>();
            void add(AbstractSensor s) { sensors.add(s); }
            public Iterator<AbstractSensor> iterator() { return Collections.unmodifiableSet(sensors).iterator(); }
            int removeOfflineSensors() {
                int count=0; Iterator<AbstractSensor> it=sensors.iterator();
                while(it.hasNext()) if(!it.next().isActive()) { it.remove(); count++; }
                return count;
            }
            void calibrateAllSupported() {
                for(AbstractSensor s:this) if(s instanceof Calibratable c) c.calibrate();
            }
        }
        static void run() {
            header(32, "SmartHomeHub");
            SmartHomeHub hub=new SmartHomeHub();
            hub.add(new TempSensor("T-1",true)); hub.add(new MotionSensor("M-1",false));
            hub.add(new SmokeSensor("S-1",true));
            System.out.println("Видалено неактивних: " + hub.removeOfflineSensors());
            hub.calibrateAllSupported();
            for(AbstractSensor s:hub) System.out.println(s.type());
        }
    }
