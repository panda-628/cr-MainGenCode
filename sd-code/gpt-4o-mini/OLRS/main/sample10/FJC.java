import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library item that can be either a book or a digital item.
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
 * Represents a line item in an order.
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
        this.status = "pending"; // default status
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
     * Adds a new item line to the order if the order is pending and the library item is available.
     * @param itemLine The item line to be added.
     * @return True if the item line was added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("pending") || !itemLine.getLibraryItem().getStatus().equals("available")) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == itemLine.getLibraryItem()) {
                return false; // Duplicate item line
            }
        }

        itemLines.add(itemLine);
        if (itemLine.getLibraryItem() instanceof BookItem && "Print".equals(((BookItem) itemLine.getLibraryItem()).getFormat())) {
            itemLine.getLibraryItem().setStatus("hold");
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && "disc".equals(((DigitalItem) itemLine.getLibraryItem()).getOption())) {
            itemLine.getLibraryItem().setStatus("hold");
        }

        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * @param itemLine The item line to be removed.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status.equals("completed")) {
            return -1; // Cannot remove from completed order
        }

        if (itemLines.remove(itemLine)) {
            if (itemLine.getLibraryItem().getStatus().equals("hold")) {
                itemLine.getLibraryItem().setStatus("available");
            }
        }

        return itemLines.size();
    }

    /**
     * Completes the order and changes the status of item lines accordingly.
     */
    public void completeOrder() {
        setStatus("completed");
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() instanceof BookItem && "Print".equals(((BookItem) line.getLibraryItem()).getFormat())) {
                line.getLibraryItem().setStatus("loan");
            } else if (line.getLibraryItem() instanceof DigitalItem && "disc".equals(((DigitalItem) line.getLibraryItem()).getOption())) {
                line.getLibraryItem().setStatus("loan");
            }
        }
    }
}

/**
 * Represents a customer that can place orders.
 */
class Customer {
    private List<Order> orders;

    public Customer() {
        orders = new ArrayList<>();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    /**
     * Counts the completed orders that include print-format book items.
     * @return The total count of such orders.
     */
    public int countCompletedPrintBookOrders() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem && "Print".equals(((BookItem) line.getLibraryItem()).getFormat())) {
                        count++;
                        break; // Count this order and break to avoid counting again
                    }
                }
            }
        }
        return count;
    }

    /**
     * Calculates total downloads for a specific audio digital item.
     * @param audioItem The audio digital item to check for downloads.
     * @return Total download count, or 0 if none.
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() == audioItem && "downloadable".equals(audioItem.getOption())) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:31:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
