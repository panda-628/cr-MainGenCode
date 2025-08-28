import java.util.*;

/**
 * Represents a customer in the Online Library System.
 */
class Customer {
    private String id;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.orders = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }
}

/**
 * Represents an order placed by a customer.
 */
class Order {
    private String id;
    private String status; // Pending or Completed
    private List<ItemLine> itemLines;

    public Order(String id) {
        this.id = id;
        this.status = "Pending";
        this.itemLines = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
     * @param item The library item to add.
     * @param quantity The quantity of the item.
     * @return True if the item line was added, false otherwise.
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        if (!"Pending".equals(this.status)) {
            return false; // Order must be in Pending status
        }
        if (!"Available".equals(item.getStatus())) {
            return false; // Library item must be available
        }
        for (ItemLine line : itemLines) {
            if (line.getItem().equals(item)) {
                return false; // No duplicate item lines allowed
            }
        }

        // Add the item line
        ItemLine newItemLine = new ItemLine(item, quantity);
        itemLines.add(newItemLine);

        // Update library item status
        if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
            item.setStatus("Hold");
        } else if (item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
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
        if (itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getItem();
            if ("Hold".equals(item.getStatus())) {
                if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
                    item.setStatus("Available");
                } else if (item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
                    item.setStatus("Available");
                }
            }
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handles the order by completing it and updating item statuses.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getItem();
            if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
                item.setStatus("Loan");
            } else if (item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
                item.setStatus("Loan");
            }
        }
    }
}

/**
 * Represents a line item in an order.
 */
class ItemLine {
    private LibraryItem item;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(LibraryItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // Getter and Setter methods
    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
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
    private String status; // Available, Hold, Loan

    public LibraryItem() {
        this.status = "Available";
    }

    // Getter and Setter methods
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
    private boolean isPrintFormat;

public BookItem() {
    }
    public BookItem(boolean isPrintFormat) {
        this.isPrintFormat = isPrintFormat;
    }

    // Getter and Setter methods
    public boolean isPrintFormat() {
        return isPrintFormat;
    }

    public void setPrintFormat(boolean printFormat) {
        isPrintFormat = printFormat;
    }
}

/**
 * Represents a digital item in the library.
 */
class DigitalItem extends LibraryItem {
    private String type; // Audio or Video
    private boolean isDownloadable;

public DigitalItem() {
    }
    public DigitalItem(String type, boolean isDownloadable) {
        this.type = type;
        this.isDownloadable = isDownloadable;
    }

    // Getter and Setter methods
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
class LibrarySystem {
    private List<Order> orders;

    public LibrarySystem() {
        this.orders = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Order> getOrders() {
        return orders;
    }

    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param audioItem The audio digital item.
     * @return Total download count, or 0 if no downloads exist.
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        if (!"Audio".equals(audioItem.getType()) || !audioItem.isDownloadable()) {
            return 0;
        }

        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    LibraryItem item = line.getItem();
                    if (item.equals(audioItem)) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return Total order count, or 0 if none exist.
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    LibraryItem item = line.getItem();
                    if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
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
2025-06-29 08:34:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
