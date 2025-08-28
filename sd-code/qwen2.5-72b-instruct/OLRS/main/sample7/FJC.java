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

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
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

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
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
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!"Available".equals(libraryItem.getStatus())) {
            return false; // Library item must be available
        }
        for (ItemLine existingItemLine : itemLines) {
            if (existingItemLine.getLibraryItem().equals(libraryItem)) {
                return false; // Duplicate item line not allowed
            }
        }
        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
            libraryItem.setStatus("Hold");
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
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
        if (!"Pending".equals(this.status)) {
            return -1; // Order must be in Pending status
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ("Hold".equals(libraryItem.getStatus())) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                    libraryItem.setStatus("Available");
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
                    libraryItem.setStatus("Available");
                }
            }
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handles an existing order by marking it as completed and updating item statuses.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                libraryItem.setStatus("Loan");
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
                libraryItem.setStatus("Loan");
            }
        }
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LibraryItem that = (LibraryItem) obj;
        return itemId.equals(that.itemId);
    }
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private boolean isPrintFormat; // True for Print, False for eBook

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
    private boolean isDownloadable; // True for Downloadable, False for Disc
    private boolean isAudio;       // True for Audio, False for Video

public DigitalItem() {
    }
    public DigitalItem(String itemId, boolean isDownloadable, boolean isAudio) {
        super(itemId);
        this.isDownloadable = isDownloadable;
        this.isAudio = isAudio;
    }

    public boolean isDownloadable() {
        return isDownloadable;
    }

    public void setDownloadable(boolean downloadable) {
        isDownloadable = downloadable;
    }

    public boolean isAudio() {
        return isAudio;
    }

    public void setAudio(boolean audio) {
        isAudio = audio;
    }

    public boolean isDiscOption() {
        return !isDownloadable;
    }
}

/**
 * Utility class for computational requirements.
 */
class LibrarySystemUtils {
    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param digitalItem The audio digital item to calculate downloads for.
     * @param orders List of all orders in the system.
     * @return Total download count, or 0 if no downloads.
     */
public LibrarySystemUtils() {
    }
    public static int calculateTotalDownloads(DigitalItem digitalItem, List<Order> orders) {
        if (!digitalItem.isAudio() || !digitalItem.isDownloadable()) {
            return 0;
        }
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem().equals(digitalItem)) {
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
                        break; // Count each order only once
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:33:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
