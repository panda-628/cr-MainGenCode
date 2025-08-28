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
     * @return True if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return false; // Order must be in Pending status
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!"Available".equals(libraryItem.getStatus())) {
            return false; // Library item must be available
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().equals(libraryItem)) {
                return false; // No duplicate item lines
            }
        }
        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
            libraryItem.setStatus("Hold");
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
            libraryItem.setStatus("Hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return -1; // Order must be in Pending status
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ("Hold".equals(libraryItem.getStatus())) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                    libraryItem.setStatus("Available");
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                    libraryItem.setStatus("Available");
                }
            }
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handles the order by marking it as completed and updating library item statuses.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                libraryItem.setStatus("Loan");
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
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

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}

/**
 * Represents an item line in an order.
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
 * Abstract base class for library items.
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

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private boolean isPrintFormat; // true for print, false for eBook

public BookItem() {
    }
    public BookItem(String itemId, boolean isPrintFormat) {
        super(itemId);
        this.isPrintFormat = isPrintFormat;
    }

    public boolean isPrintFormat() {
        return isPrintFormat;
    }

    public void setPrintFormat(boolean printFormat) {
        isPrintFormat = printFormat;
    }
}

/**
 * Represents a digital item.
 */
class DigitalItem extends LibraryItem {
    private String type; // "Audio" or "Video"
    private boolean isDownloadable; // true for downloadable, false for disc

public DigitalItem() {
    }
    public DigitalItem(String itemId, String type, boolean isDownloadable) {
        super(itemId);
        this.type = type;
        this.isDownloadable = isDownloadable;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isDownloadable() {
        return isDownloadable;
    }

    public void setDownloadable(boolean downloadable) {
        isDownloadable = downloadable;
    }

    public boolean isDisc() {
        return !isDownloadable;
    }
}

/**
 * Utility class for computational requirements.
 */
class LibrarySystemUtils {
    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param audioItem The audio digital item.
     * @param orders List of all orders.
     * @return Total download count, or 0 if none.
     */
public LibrarySystemUtils() {
    }
    public static int calculateTotalDownloads(DigitalItem audioItem, List<Order> orders) {
        if (!"Audio".equals(audioItem.getType()) || !audioItem.isDownloadable()) {
            return 0;
        }
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem.equals(audioItem)) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @param orders List of all orders.
     * @return Total count of such orders.
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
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
2025-06-29 08:32:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
