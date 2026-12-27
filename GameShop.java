import game.inventory.*;

/**
 * Demonstrates inventory management, sales, listing, and package-level auditing.
 *
 * Name: SAFİYE ZEYNEP DEMİRYÜLEK
 * Student ID: 240440010
 * Date: 28/12/2026
 */
public class GameShop {
    public static void main(String[] args) {
        System.out.println("=== Exercise 2: Game Shop Inventory ===");

        Inventory inventory = new Inventory();

        Item galaxyRacer = new Item("Galaxy Racer", "Racing", 5, "GR-1001");
        Item shadowRealm = new Item("Shadow Realm", "Role-Playing", 2, "SR-2002");
        Item pixelLegends = new Item("Pixel Legends", "Adventure", 8, "PL-3003");

        inventory.addItem(galaxyRacer);
        inventory.addItem(shadowRealm);
        inventory.addItem(pixelLegends);

        System.out.println("\n-- Sales tests --");
        galaxyRacer.sell(2);  // Successful sale.
        shadowRealm.sell(5);  // Insufficient stock: stock must not change.
        pixelLegends.sell(3); // Successful sale.

        inventory.displayAll();
        inventory.auditSerialCodes();

        // Not accessible here:
        // System.out.println(galaxyRacer.getSerialCode());
        //
        // getSerialCode() has package-private (default) access. GameShop is in
        // the unnamed/default package, while Item is in game.inventory.
        // Therefore GameShop is outside the declaring package and the compiler
        // rejects this call. Inventory can call it because Inventory and Item
        // are members of the same package. This is intentional least privilege.
    }
}
