import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library item in the system.
 */
abstract class LibraryItem {
    private String title;
    private String status; // available, hold, loan

public LibraryItem() {
        this.status = "available";
    }
    public LibraryItem(String title) {
        this.title = title;
        this.status = "available";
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
 * Represents a book item in the library.
 */
class BookItem extends LibraryItem {
    private String format; // eBook or Print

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
 * Represents a digital item in the library.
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
 * Represents an order placed by a customer.
 */
class Order {
    private String status; // pending, completed
    private List<ItemLine> itemLines;

    public Order() {
        this.status = "pending";
        this.itemLines = new ArrayList<>();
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
     * 
     * @param itemLine The item line to be added.
     * @return true if the item line was added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"pending".equals(this.status)) {
            return false;
        }
        
        if (this.itemLines.stream().anyMatch(il -> il.getLibraryItem().getTitle().equals(itemLine.getLibraryItem().getTitle()))) {
            return false; // Duplicate item line
        }

        LibraryItem item = itemLine.getLibraryItem();
        if ("available".equals(item.getStatus())) {
            if (item instanceof BookItem && "Print".equals(((BookItem) item).getFormat())) {
                item.setStatus("hold");
            } else if (item instanceof DigitalItem && "disc".equals(((DigitalItem) item).getOption())) {
                item.setStatus("hold");
            }
            this.itemLines.add(itemLine);
            return true;
        }
        return false;
    }

    /**
     * Removes an item line from the order.
     * 
     * @param itemLine The item line to be removed.
     * @return the updated count of item lines or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if ("completed".equals(this.status)) {
            return -1; // Cannot remove from completed order
        }

        if (this.itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getLibraryItem();
            if ("hold".equals(item.getStatus())) {
                item.setStatus("available");
            }
        }

        return this.itemLines.size();
    }

    /**
     * Completes the order and updates the status of library items.
     */
    public void handleOrder() {
        this.status = "completed";
        for (ItemLine line : this.itemLines) {
            LibraryItem item = line.getLibraryItem();
            if ("hold".equals(item.getStatus())) {
                item.setStatus("loan");
            }
        }
    }
}

/**
 * Represents a customer in the online library system.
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

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * 
     * @param digitalItem The digital item to check downloads.
     * @return total download count for completed orders.
     */
    public int calculateTotalDownloads(DigitalItem digitalItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem().equals(digitalItem) && "Downloadable".equals(digitalItem.getOption())) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * 
     * @return the total order count with print-format book items.
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if ("completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem && "Print".equals(((BookItem) line.getLibraryItem()).getFormat())) {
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
2025-06-30 08:38:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
