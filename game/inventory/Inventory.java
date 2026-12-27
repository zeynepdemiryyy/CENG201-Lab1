package game.inventory;

/**
 * Stores up to ten game items and provides inventory/audit operations.
 *
 * Name: SAFİYE ZEYNEP DEMİRYÜLEK
 * Student ID: 240440010
 * Date: 28/12/2026
 */
public class Inventory {
    private Item[] items;
    private int count;

    /** Initializes an inventory with a fixed capacity of ten items. */
    public Inventory() {
        items = new Item[10];
        count = 0;
    }

    /** Adds an item if there is an available slot. */
    public void addItem(Item item) {
        if (item == null) {
            System.out.println("Warning: Cannot add a null item.");
            return;
        }

        if (count >= items.length) {
            System.out.println("Warning: Inventory is full. Cannot add " + item.getName() + ".");
            return;
        }

        items[count] = item;
        count++;
        System.out.println("Added to inventory: " + item.getName());
    }

    /** Displays every item currently stored in the inventory. */
    public void displayAll() {
        System.out.println("\nInventory (" + count + "/" + items.length + "):");
        if (count == 0) {
            System.out.println("(empty)");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    /**
     * Prints serial codes for auditing.
     * This class can call getSerialCode because it belongs to the same package.
     */
    public void auditSerialCodes() {
        System.out.println("\nSerial code audit:");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + " -> " + items[i].getSerialCode());
        }
    }
}
