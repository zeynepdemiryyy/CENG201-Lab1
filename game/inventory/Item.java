package game.inventory;

/**
 * Represents a game item held in an inventory.
 *
 * Name: SAFİYE ZEYNEP DEMİRYÜLEK
 * Student ID: 240440010
 * Date: 28/12/2026
 */
public class Item {
    private String name;
    private String genre;
    private int stockCount;
    private String serialCode;

    /** Creates an inventory item with its identifying and stock information. */
    public Item(String name, String genre, int stockCount, String serialCode) {
        this.name = name;
        this.genre = genre;
        this.stockCount = Math.max(0, stockCount);
        this.serialCode = serialCode;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getStockCount() {
        return stockCount;
    }

    /**
     * Package-private by design: only classes in game.inventory can audit it.
     * There is deliberately no public serial-code getter.
     */
    String getSerialCode() {
        return serialCode;
    }

    /** Checks privately whether the requested quantity is in stock. */
    private boolean isAvailable(int quantity) {
        return quantity > 0 && stockCount >= quantity;
    }

    /**
     * Sells the requested quantity when enough stock is available.
     * Stock remains unchanged if the request cannot be fulfilled.
     */
    public void sell(int quantity) {
        if (isAvailable(quantity)) {
            stockCount -= quantity;
            System.out.println("Sale successful: " + quantity + " x " + name
                    + ". Remaining stock: " + stockCount);
        } else {
            System.out.println("Warning: Insufficient stock (or invalid quantity) for "
                    + name + ". Available: " + stockCount
                    + ", requested: " + quantity + ". Stock unchanged.");
        }
    }

    @Override
    public String toString() {
        return name + " | Genre: " + genre + " | Stock: " + stockCount;
    }
}
