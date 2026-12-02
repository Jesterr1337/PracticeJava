import java.util.*;

class task37 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        interface InternationalFlight { String getDestinationCountry(); }
        static abstract class AbstractFlight {
            final String flightCode; final int delayMinutes;
            AbstractFlight(String code,int delay) { flightCode=code; delayMinutes=delay; }
            public boolean equals(Object o) { return o instanceof AbstractFlight f && flightCode.equals(f.flightCode); }
            public int hashCode() { return flightCode.hashCode(); }
        }
        static class DomesticFlight extends AbstractFlight {
            DomesticFlight(String c,int d) { super(c,d); }
        }
        static class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
            private final String country;
            InternationalCharterFlight(String c,int d,String country) { super(c,d); this.country=country; }
            public String getDestinationCountry() { return country; }
        }
        static void run() {
            header(37, "Диспетчер авіарейсів");
            Set<AbstractFlight> schedule=new LinkedHashSet<>(List.of(
                new DomesticFlight("PS101",20),new InternationalCharterFlight("CH201",40,"Poland"),
                new InternationalCharterFlight("CH202",220,"Turkey"),
                new InternationalCharterFlight("CH203",10,"Poland")));
            Iterator<AbstractFlight> it=schedule.iterator();
            while(it.hasNext()) if(it.next().delayMinutes>180) it.remove();
            TreeSet<String> countries=new TreeSet<>();
            for(AbstractFlight f:schedule) if(f instanceof InternationalFlight intl)
                countries.add(intl.getDestinationCountry());
            System.out.println("Країни призначення: " + countries);
        }
    }
