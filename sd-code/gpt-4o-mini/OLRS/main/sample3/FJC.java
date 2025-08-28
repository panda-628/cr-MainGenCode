import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the Online Library System.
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

    public void setName(String name) {
        this.name = name;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }
}

/**
 * Represents an order that a customer can place.
 */
class Order {
    private List<ItemLine> itemLines;
    private String status; // "Pending" or "Completed"

    public Order() {
        this.itemLines = new ArrayList<>();
        this.status = "Pending";
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to be added.
     * @return true if the item line is added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!this.status.equals("Pending")) {
            return false; // Only allow adding to pending orders
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(itemLine.getLibraryItem())) {
                return false; // Duplicate item line
            }
        }
        if (itemLine.getLibraryItem().getStatus().equals("Available")) {
            itemLines.add(itemLine);
            // Update the library item's status if it's a print book or disc item
            if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getFormat().equals("Print")) {
                itemLine.getLibraryItem().setStatus("Hold");
            } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption().equals("Disc")) {
                itemLine.getLibraryItem().setStatus("Hold");
            }
            return true;
        }
        return false;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to be removed.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status.equals("Completed")) {
            return -1; // Cannot remove from completed order
        }
        if (itemLines.remove(itemLine)) {
            // Reset the library item's status if it was previously on hold
            if (itemLine.getLibraryItem().getStatus().equals("Hold")) {
                itemLine.getLibraryItem().setStatus("Available");
            }
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the status of library items.
     */
    public void completeOrder() {
        this.status = "Completed";
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getFormat().equals("Print")) {
                line.getLibraryItem().setStatus("Loan");
            } else if (line.getLibraryItem() instanceof DigitalItem && ((DigitalItem) line.getLibraryItem()).getOption().equals("Disc")) {
                line.getLibraryItem().setStatus("Loan");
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
 * Abstract class representing a library item.
 */
abstract class LibraryItem {
    private String title;
    private String status; // "Available", "Hold", "Loan"

public LibraryItem() {
        this.status = "Available";
    }
    public LibraryItem(String title) {
        this.title = title;
        this.status = "Available";
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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
    private String format; // "Print" or "eBook"

public BookItem() {
    }
    public BookItem(String title, String format) {
        super(title);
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
    private String option; // "Downloadable" or "Disc"

public DigitalItem() {
    }
    public DigitalItem(String title, String option) {
        super(title);
        this.option = option;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:37:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
