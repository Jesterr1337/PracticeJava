import java.util.*;

class task35 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class EmailMessage {
            final String id, senderDomain, subject;
            final double spamScore;
            EmailMessage(String id,String domain,String subject,double score) {
                this.id=id; senderDomain=domain; this.subject=subject; spamScore=score;
            }
            public String toString() { return id + "@" + senderDomain; }
        }
        static void run() {
            header(35, "Антиспам-конвеєр");
            Set<String> blacklist=Set.of("spam.example","bad.example");
            List<EmailMessage> inbox=new ArrayList<>(List.of(
                new EmailMessage("1","school.ua","Заняття",0.1),
                new EmailMessage("2","spam.example","Promo",0.2),
                new EmailMessage("3","shop.ua","Offer",0.9),
                new EmailMessage("1","school.ua","Duplicate",0.1),
                new EmailMessage("4","work.ua","Meeting",0.2),
                new EmailMessage("5","bad.example","Unknown",0.3)));
            Set<String> seen=new HashSet<>();
            int blacklisted=0, spam=0, duplicates=0;
            Iterator<EmailMessage> it=inbox.iterator();
            while(it.hasNext()) {
                EmailMessage e=it.next();
                if(blacklist.contains(e.senderDomain)) { it.remove(); blacklisted++; }
                else if(e.spamScore>=0.8) { it.remove(); spam++; }
                else if(!seen.add(e.id)) { it.remove(); duplicates++; }
            }
            System.out.println("Доставлено: " + inbox.size() + " " + inbox);
            System.out.println("Відфільтровано: blacklist=" + blacklisted + ", spam=" + spam + ", duplicates=" + duplicates);
        }
    }
