import java.util.*;

class task28 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static abstract class FinancialAsset {
            private final String ticker;
            protected double investedAmount;
            FinancialAsset(String ticker, double amount) {
                this.ticker = Objects.requireNonNull(ticker); this.investedAmount = amount;
            }
            String getTicker() { return ticker; }
            abstract double annualYieldPercent();
            final double calculateAnnualProfit() { return investedAmount * annualYieldPercent() / 100.0; }
            public boolean equals(Object o) { return o instanceof FinancialAsset a && ticker.equals(a.ticker); }
            public int hashCode() { return ticker.hashCode(); }
            public String toString() { return ticker + " (" + annualYieldPercent() + "%)"; }
        }
        static class GovernmentBond extends FinancialAsset {
            private final double yield;
            GovernmentBond(String ticker, double amount, double yield) { super(ticker, amount); this.yield=yield; }
            double annualYieldPercent() { return yield; }
        }
        static class TechStock extends FinancialAsset {
            private final double yield;
            TechStock(String ticker, double amount, double yield) { super(ticker, amount); this.yield=yield; }
            double annualYieldPercent() { return yield; }
        }
        static void run() {
            header(28, "Фінансовий портфель");
            Set<FinancialAsset> portfolio = new LinkedHashSet<>();
            portfolio.add(new GovernmentBond("UA-BOND", 10000, 4.5));
            portfolio.add(new TechStock("NVDA", 5000, 12));
            portfolio.add(new TechStock("NVDA", 7000, 15)); // дублікат тикера
            portfolio.add(new TechStock("OLD-TECH", 2000, 3));
            Iterator<FinancialAsset> it = portfolio.iterator();
            while (it.hasNext()) if (it.next().annualYieldPercent() < 5) it.remove();
            double profit = 0;
            for (FinancialAsset a : portfolio) { profit += a.calculateAnnualProfit(); System.out.println(a); }
            System.out.printf("Сумарний річний прибуток: %.2f%n", profit);
        }
    }
