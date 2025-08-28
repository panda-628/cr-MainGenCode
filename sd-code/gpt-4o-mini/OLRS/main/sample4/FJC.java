import java.util.ArrayList;
import java.util.List;

/**
 * Represents a general library item.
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
 * Represents a book item which can be an eBook or print format.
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
 * Represents a digital item which can be audio or video.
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
    private String status; // pending or completed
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

    /**
     * Adds a new item line to the order.
     * @param itemLine the item line to add
     * @return true if the item line was added, false if validation fails
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"pending".equals(this.status) || itemLine.getLibraryItem().getStatus().equals("hold") || itemLine.getLibraryItem().getStatus().equals("loan")) {
            return false;
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().getTitle().equals(itemLine.getLibraryItem().getTitle())) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        // Update library item status if applicable
        if (itemLine.getLibraryItem() instanceof BookItem && "print".equals(((BookItem) itemLine.getLibraryItem()).getFormat())) {
            itemLine.getLibraryItem().setStatus("hold");
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && "disc".equals(((DigitalItem) itemLine.getLibraryItem()).getOption())) {
            itemLine.getLibraryItem().setStatus("hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine the item line to remove
     * @return the updated count of item lines, or -1 if the order is completed
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"pending".equals(this.status)) {
            return -1; // Order is completed
        }
        if (itemLines.remove(itemLine)) {
            // Reset library item status if applicable
            if (itemLine.getLibraryItem().getStatus().equals("hold")) {
                itemLine.getLibraryItem().setStatus("available");
            }
        }
        return itemLines.size();
    }

    /**
     * Completes the order.
     */
    public void completeOrder() {
        this.status = "completed";
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem() instanceof BookItem && "print".equals(((BookItem) itemLine.getLibraryItem()).getFormat())) {
                itemLine.getLibraryItem().setStatus("loan");
            } else if (itemLine.getLibraryItem() instanceof DigitalItem && "disc".equals(((DigitalItem) itemLine.getLibraryItem()).getOption())) {
                itemLine.getLibraryItem().setStatus("loan");
            }
        }
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }
}

/**
 * Represents a customer who places orders.
 */
class Customer {
    private List<Order> orders;

    public Customer() {
        orders = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    /**
     * Calculates total downloads for a specific audio digital item.
     * @param audioItem the audio digital item to check
     * @return total download count for completed orders
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem().equals(audioItem) && "Downloadable".equals(audioItem.getOption())) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return total order count including print-format book items
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if ("completed".equals(order.getStatus())) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem && "print".equals(((BookItem) line.getLibraryItem()).getFormat())) {
                        count++;
                        break; // Only count the order once
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:32:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
