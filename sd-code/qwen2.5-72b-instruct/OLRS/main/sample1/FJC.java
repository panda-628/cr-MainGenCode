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

    public String getCustomerId() {
        return customerId;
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
     * @return true if the item line was added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return false; // Order must be in Pending status
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!"Available".equals(libraryItem.getStatus())) {
            return false; // Library item must be available
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().equals(libraryItem)) {
                return false; // Duplicate item line exists
            }
        }
        itemLines.add(itemLine);
        itemLine.setOrder(this); // Maintain back-reference
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc"))) {
            libraryItem.setStatus("Hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return -1; // Order must be in Pending status
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ("Hold".equals(libraryItem.getStatus()) &&
                ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
                 (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc")))) {
                libraryItem.setStatus("Available");
            }
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handles an existing order by updating its status and modifying library item statuses.
     */
    public void handleOrder() {
        status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (("Hold".equals(libraryItem.getStatus())) &&
                ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
                 (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc")))) {
                libraryItem.setStatus("Loan");
            }
        }
    }

    public String getStatus() {
        return status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public String getOrderId() {
        return orderId;
    }
}

/**
 * Represents a line item in an order.
 */
class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;
    private Order order;

public ItemLine() {
    }
    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

/**
 * Base class for all library items.
 */
abstract class LibraryItem {
    private String itemId;
    private String status; // "Available", "Hold", or "Loan"

public LibraryItem() {
        this.status = "Available";
    }
    public LibraryItem(String itemId) {
        this.itemId = itemId;
        this.status = "Available";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getItemId() {
        return itemId;
    }
}

/**
 * Represents a book item in the library.
 */
class BookItem extends LibraryItem {
    private String format; // "eBook" or "Print"

public BookItem() {
    }
    public BookItem(String itemId, String format) {
        super(itemId);
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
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
    public DigitalItem(String itemId, String type, String option) {
        super(itemId);
        this.type = type;
        this.option = option;
    }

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
 * Utility methods for computational requirements.
 */
class LibrarySystemUtils {
    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param audioItem The Audio digital item.
     * @param orders List of all orders in the system.
     * @return Total download count, or 0 if none.
     */
public LibrarySystemUtils() {
    }
    public static int calculateTotalDownloads(DigitalItem audioItem, List<Order> orders) {
        if (!"Audio".equals(audioItem.getType()) || !"Downloadable".equals(audioItem.getOption())) {
            return 0;
        }
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem().equals(audioItem)) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @param orders List of all orders in the system.
     * @return Total order count, or 0 if none.
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) {
                        count++;
                        break; // Count each order only once
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:27:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
