import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library item which can be either a book or a digital item.
 */
abstract class LibraryItem {
    private String title;
    private String status; // available, hold, loan

public LibraryItem() {
    }
    public LibraryItem(String title) {
        this.title = title;
        this.status = "available"; // default status
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a book item, which can be in print or eBook format.
 */
class BookItem extends LibraryItem {
    private String format; // eBook or print

public BookItem() {
    }
    public BookItem(String title, String format) {
        super(title);
        this.format = format;
    }

    public String getFormat() {
        return format;
    }
}

/**
 * Represents a digital item which can be an audio or video item.
 */
class DigitalItem extends LibraryItem {
    private String type; // audio or video
    private String option; // downloadable or disc

public DigitalItem() {
    }
    public DigitalItem(String title, String type, String option) {
        super(title);
        this.type = type;
        this.option = option;
    }

    public String getType() {
        return type;
    }

    public String getOption() {
        return option;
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

    public int getQuantity() {
        return quantity;
    }
}

/**
 * Represents a customer's order, which can have multiple item lines.
 */
class Order {
    private List<ItemLine> itemLines;
    private String status; // pending or completed

    public Order() {
        this.itemLines = new ArrayList<>();
        this.status = "pending"; // default status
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
     * @return true if the item line was added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("pending") || !itemLine.getLibraryItem().getStatus().equals("available")) {
            return false;
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().getTitle().equals(itemLine.getLibraryItem().getTitle())) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        LibraryItem item = itemLine.getLibraryItem();
        if (item instanceof BookItem && ((BookItem) item).getFormat().equals("print")
                || item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("disc")) {
            item.setStatus("hold"); // Change status to hold if conditions met
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status.equals("completed")) {
            return -1; // Cannot remove from completed order
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus().equals("hold")) {
                item.setStatus("available"); // Reset to available only if it was hold
            }
            return itemLines.size(); // Return updated count
        }
        return itemLines.size();
    }

    /**
     * Marks the order as completed and updates item statuses.
     */
    public void completeOrder() {
        setStatus("completed");
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getFormat().equals("print")
                    || item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("disc")) {
                item.setStatus("loan"); // Change status from hold to loan
            }
        }
    }
}

/**
 * Represents a customer who can place orders.
 */
class Customer {
    private String name;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Order> getOrders() {
        return orders;
    }

    /**
     * Places a new order for the customer.
     * @return The newly created order.
     */
    public Order placeOrder() {
        Order newOrder = new Order();
        orders.add(newOrder);
        return newOrder;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return The total order count with print-format books.
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getFormat().equals("print")) {
                        count++;
                        break; // Count this order once if it contains any print-format book
                    }
                }
            }
        }
        return count;
    }

    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param item The audio digital item to check.
     * @return The total download count.
     */
    public int calculateTotalDownloads(DigitalItem item) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem().equals(item) && item.getOption().equals("downloadable")) {
                        totalDownloads += line.getQuantity(); // Count the quantity of downloads
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:31:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
