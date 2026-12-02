import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("Артикул не може бути порожнім");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна має бути більшою за 0");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " (" + sku + ", " + String.format("%.2f", price) + " грн)";
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) return false;
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        int current = stock.getOrDefault(sku, 0);
        if (!catalog.containsKey(sku) || qty <= 0 || current < qty) return false;
        stock.put(sku, current - qty);
        return true;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            Product product = catalog.get(entry.getKey());
            if (product != null) {
                total += product.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }

    public HashMap<String, Product> getCatalogCopy() {
        return new HashMap<>(catalog);
    }
}

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();

        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);

        System.out.println("================ СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.printf("Початкова вартість складу (4 позиції): %.2f грн%n",
                warehouse.getTotalInventoryValue());

        System.out.println("\n--- Операції руху товарів ---");
        warehouse.restock("SKU-2", 3);
        System.out.println("Поповнення SKU-2 (+3 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-2"));

        warehouse.sell("SKU-1", 1);
        System.out.println("Продаж SKU-1 (-1 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-1"));

        warehouse.sell("SKU-3", 2);
        System.out.println("Продаж SKU-3 (-2 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-3"));

        if (!warehouse.sell("SKU-4", 10)) {
            System.out.println("Відхилено продаж SKU-4 (10 шт.) — на складі лише 4 шт.!");
        }

        warehouse.sell("SKU-4", 4);
        System.out.println("Продаж SKU-4 (-4 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-4"));

        System.out.println("\n--- Очищення нульових залишків через Iterator ---");
        int removed = warehouse.removeOutOfStock();
        System.out.println("Видалено позицій із залишком 0: " + removed);
        System.out.println("Активних позицій залишилось: " + warehouse.getCatalogCopy().size());

        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            Product p = warehouse.getCatalogCopy().get(entry.getKey());
            System.out.printf("%s (%s): %d шт. x %.2f = %.2f грн%n",
                    entry.getKey(), p.getName(), entry.getValue(), p.getPrice(),
                    entry.getValue() * p.getPrice());
        }
        System.out.printf("Підсумкова вартість складу: %.2f грн%n",
                warehouse.getTotalInventoryValue());
    }
}
