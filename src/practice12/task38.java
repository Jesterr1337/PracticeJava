import java.util.*;

class task38 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class TradeOrder {
            final String orderId,pair; final double price,volume;
            TradeOrder(String id,String pair,double price,double volume) {
                orderId=id; this.pair=pair; this.price=price; this.volume=volume;
            }
            public boolean equals(Object o) { return o instanceof TradeOrder t && orderId.equals(t.orderId); }
            public int hashCode() { return orderId.hashCode(); }
            public String toString() { return orderId+":"+pair; }
        }
        static void run() {
            header(38, "Крипто-портфель");
            Set<String> binance=Set.of("BTC/USDT","ETH/USDT","SOL/USDT");
            Set<String> kraken=Set.of("BTC/USDT","ETH/USDT","ADA/USD");
            Set<String> common=new HashSet<>(binance); common.retainAll(kraken);
            Set<String> exclusive=new HashSet<>(binance); exclusive.addAll(kraken);
            Set<String> both=new HashSet<>(binance); both.retainAll(kraken); exclusive.removeAll(both);
            List<TradeOrder> orders=new ArrayList<>(List.of(
                new TradeOrder("o1","BTC/USDT",60000,0.2),
                new TradeOrder("o2","SOL/USDT",100,5),
                new TradeOrder("o3","ETH/USDT",3000,0),
                new TradeOrder("o4","ETH/USDT",3000,2)));
            double liquidity=0; Iterator<TradeOrder> it=orders.iterator();
            while(it.hasNext()) {
                TradeOrder o=it.next();
                if(!common.contains(o.pair)||o.volume<=0) it.remove();
                else liquidity+=o.price*o.volume;
            }
            System.out.println("Спільні пари: " + common + ", ексклюзивні: " + exclusive);
            System.out.println("Валідні ордери: " + orders + ", ліквідність=" + liquidity);
        }
    }
