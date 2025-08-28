import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the Online Library System.
 */
class Customer {
    private String customerId;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String customerId) {
        this.customerId = customerId;
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
}

/**
 * Represents an order placed by a customer.
 */
class Order {
    private String orderId;
    private String status; // "Pending" or "Completed"
    private List<ItemLine> itemLines;

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = "Pending";
        this.itemLines = new ArrayList<>();
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if the item line was added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return false; // Order must be in Pending status
        }
        if (!itemLine.getLibraryItem().getStatus().equals("Available")) {
            return false; // Library item must be available
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().equals(itemLine.getLibraryItem())) {
                return false; // No duplicate item lines allowed
            }
        }

        // Add the item line
        itemLines.add(itemLine);

        // Update the library item's status
        LibraryItem item = itemLine.getLibraryItem();
        if ((item instanceof BookItem && ((BookItem) item).getType().equals("Print")) ||
            (item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("Disc"))) {
            item.setStatus("Hold");
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return -1; // Order must be in Pending status
        }
        boolean removed = itemLines.remove(itemLine);
        if (!removed) {
            return -1; // Item line not found
        }

        // Reset the library item's status if applicable
        LibraryItem item = itemLine.getLibraryItem();
        if ((item instanceof BookItem && ((BookItem) item).getType().equals("Print")) ||
            (item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("Disc"))) {
            if (item.getStatus().equals("Hold")) {
                item.setStatus("Available");
            }
        }

        return itemLines.size();
    }

    /**
     * Handles the order by marking it as completed and updating item statuses.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if ((item instanceof BookItem && ((BookItem) item).getType().equals("Print")) ||
                (item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("Disc"))) {
                if (item.getStatus().equals("Hold")) {
                    item.setStatus("Loan");
                }
            }
        }
    }

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}

/**
 * Represents a line in an order, associating a library item with a quantity.
 */
class ItemLine {
    private LibraryItem libraryItem;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(LibraryItem libraryItem, int quantity) {
        this.libraryItem = libraryItem;
        this.quantity = quantity;
    }

    // Getters and Setters
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Base class for all library items.
 */
abstract class LibraryItem {
    private String itemId;
    private String status; // "Available", "Hold", or "Loan"

public LibraryItem() {
    }
    public LibraryItem(String itemId, String status) {
        this.itemId = itemId;
        this.status = status;
    }

    // Getters and Setters
    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a book item in the library.
 */
class BookItem extends LibraryItem {
    private String type; // "eBook" or "Print"

public BookItem() {
    }
    public BookItem(String itemId, String status, String type) {
        super(itemId, status);
        this.type = type;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a digital item in the library.
 */
class DigitalItem extends LibraryItem {
    private String type; // "Audio" or "Video"
    private String option; // "Downloadable" or "Disc"

public DigitalItem() {
    }
    public DigitalItem(String itemId, String status, String type, String option) {
        super(itemId, status);
        this.type = type;
        this.option = option;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}

/**
 * Utility class for computational requirements.
 */
class LibrarySystemUtils {
    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param audioItem The audio digital item to calculate downloads for.
     * @param orders A list of all orders in the system.
     * @return The total download count for the specified audio item.
     */
public LibrarySystemUtils() {
    }
    public static int calculateTotalDownloads(DigitalItem audioItem, List<Order> orders) {
        if (!audioItem.getType().equals("Audio") || !audioItem.getOption().equals("Downloadable")) {
            return 0; // Only downloadable audio items are considered
        }

        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item.equals(audioItem)) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @param orders A list of all orders in the system.
     * @return The total count of completed orders with print-format book items.
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item instanceof BookItem && ((BookItem) item).getType().equals("Print")) {
                        count++;
                        break; // Count the order only once
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:33:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
