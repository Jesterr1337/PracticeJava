import java.util.*;

class task39 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        interface Poisonable { boolean isPoisoned(); void tickPoison(); }
        interface Regenerating { void healTurn(); }
        static abstract class RpgHero {
            private final String name;
            protected int hp;
            private final Set<String> activeBuffs=new HashSet<>();
            RpgHero(String name,int hp) { this.name=name; this.hp=hp; }
            String getName() { return name; }
            void addBuff(String buff) { activeBuffs.add(buff); }
            abstract void takeTurn();
        }
        static class Warrior extends RpgHero implements Regenerating {
            Warrior(String n,int hp) { super(n,hp); }
            void takeTurn() { hp-=12; }
            public void healTurn() { hp+=5; }
        }
        static class Mage extends RpgHero implements Poisonable {
            boolean poisoned=true;
            Mage(String n,int hp) { super(n,hp); }
            void takeTurn() { hp-=8; }
            public boolean isPoisoned() { return poisoned; }
            public void tickPoison() { if(poisoned) hp-=3; }
        }
        static class Ranger extends RpgHero implements Poisonable,Regenerating {
            boolean poisoned=false;
            Ranger(String n,int hp) { super(n,hp); }
            void takeTurn() { hp-=10; }
            public boolean isPoisoned() { return poisoned; }
            public void tickPoison() { if(poisoned) hp-=3; }
            public void healTurn() { hp+=4; }
        }
        static void run() {
            header(39, "RPG-гильдія: три ходи");
            List<RpgHero> party=new ArrayList<>(List.of(
                new Warrior("Warrior",35),new Mage("Mage",20),new Ranger("Ranger",30)));
            for(int turn=1;turn<=3;turn++) {
                System.out.println("Хід " + turn);
                Iterator<RpgHero> it=party.iterator();
                while(it.hasNext()) {
                    RpgHero h=it.next(); h.addBuff("HASTE"); h.takeTurn();
                    if(h instanceof Poisonable p && p.isPoisoned()) p.tickPoison();
                    if(h instanceof Regenerating r) r.healTurn();
                    System.out.println(h.getName()+" HP="+h.hp);
                    if(h.hp<=0) { System.out.println(h.getName()+" вибуває із загону"); it.remove(); }
                }
            }
            System.out.println("Герої, що залишилися: " + party.size());
        }
    }
