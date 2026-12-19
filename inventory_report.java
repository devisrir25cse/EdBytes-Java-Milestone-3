import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class InventoryReport {

    static final String[][] DATA = {
        {"Notebook", "Stationery", "35"},
        {"Pencil", "Stationery", "120"},
        {"Eraser", "Stationery", "8"},
        {"Water bottle", "Kitchen", "14"},
        {"Lunch box", "Kitchen", "6"},
        {"Desk lamp", "Electronics", "9"},
        {"USB cable", "Electronics", "22"},
        {"Phone stand", "Electronics", "17"}
    };

    static final int RESTOCK_BELOW = 10;

    public static void main(String[] args) {

        System.out.println("Sample Store A stock report (fictional data)");

        List<Item> items = new ArrayList<>();

        // TODO 1: Create Item objects and add them to ArrayList
        int number = 1;

        for (String[] row : DATA) {
            Item item = new Item(
                row[0],
                row[1],
                Integer.parseInt(row[2])
            );

            items.add(item);

            System.out.println(number + ". " + item);
            number++;
        }

        // TODO 2: Calculate category-wise totals
        Map<String, Integer> totals = new HashMap<>();

        for (Item item : items) {
            totals.put(
                item.getCategory(),
                totals.getOrDefault(item.getCategory(), 0)
                    + item.getQuantity()
            );
        }

        // TODO 3: Print categories in alphabetical order
        Map<String, Integer> sortedTotals = new TreeMap<>(totals);

        System.out.println("\nCategory totals:");

        for (Map.Entry<String, Integer> entry : sortedTotals.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }

        // TODO 4: Print restock alerts
        System.out.println("\nRestock alerts:");

        boolean needsRestock = false;

        for (Item item : items) {
            if (item.getQuantity() < RESTOCK_BELOW) {
                System.out.println(item.getName() + " - Only "
                    + item.getQuantity() + " units left!");
                needsRestock = true;
            }
        }

        if (!needsRestock) {
            System.out.println("No items need restocking.");
        }

        System.out.println("\nItems loaded: " + items.size());
    }
}