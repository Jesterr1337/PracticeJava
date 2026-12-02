import java.util.*;

class task33 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static Set<String> mutualFriends(Set<String> a, Set<String> b) {
            Set<String> r=new HashSet<>(a); r.retainAll(b); return r;
        }
        static Set<String> suggestedFriends(String user, Set<String> mine, Set<String> fof) {
            Set<String> r=new HashSet<>(fof); r.removeAll(mine); r.remove(user); return r;
        }
        static int uniqueNetworkSize(List<Set<String>> groups) {
            Set<String> all=new HashSet<>(); for(Set<String> g:groups) all.addAll(g); return all.size();
        }
        static void run() {
            header(33, "Граф соціальної мережі");
            Set<String> alex=new LinkedHashSet<>(List.of("Maria","Bohdan"));
            Set<String> maria=new LinkedHashSet<>(List.of("Alex","Olena","Dmytro"));
            Set<String> bohdan=new LinkedHashSet<>(List.of("Alex","Olena","Iryna"));
            Set<String> fof=new HashSet<>(); fof.addAll(maria); fof.addAll(bohdan);
            System.out.println("Спільні друзі: " + mutualFriends(alex,fof));
            System.out.println("Alex, можливо, знає: " + suggestedFriends("Alex",alex,fof));
            System.out.println("Унікальних користувачів у мережі: " + uniqueNetworkSize(List.of(alex,maria,bohdan)));
        }
    }
