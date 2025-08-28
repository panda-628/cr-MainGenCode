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

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Add an order to the customer's orders.
     * @param order The order to add.
     */
    public void addOrder(Order order) {
        orders.add(order);
    }
}

/**
 * Represents an order in the Online Library System.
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

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line was added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("Pending")) {
            return false; // Order must be in Pending status
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus().equals("Available")) {
            for (ItemLine line : itemLines) {
                if (line.getLibraryItem().equals(libraryItem)) {
                    return false; // Duplicate item line
                }
            }
            itemLines.add(itemLine);
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print") ||
                libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc")) {
                libraryItem.setStatus("Hold");
            }
            return true;
        }
        return false; // Item is not available
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status.equals("Completed")) {
            return -1; // Cannot remove item lines from completed orders
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus().equals("Hold")) {
                libraryItem.setStatus("Available");
            }
            return itemLines.size();
        }
        return itemLines.size(); // Item line not found
    }

    /**
     * Complete the order and update the library item's status appropriately.
     */
    public void completeOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print") ||
                libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc")) {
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
 * Abstract class representing a library item.
 */
abstract class LibraryItem {
    private String status; // "Available", "Hold", "Loan"

    public LibraryItem() {
        this.status = "Available";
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
    private String format; // "eBook" or "Print"

public BookItem() {
    }
    public BookItem(String format) {
        super();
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
abstract class DigitalItem extends LibraryItem {
    private String option; // "Downloadable" or "Disc"

public DigitalItem() {
    }
    public DigitalItem(String option) {
        super();
        this.option = option;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}

/**
 * Represents an audio digital item.
 */
class AudioItem extends DigitalItem {
public AudioItem() {
    }
    public AudioItem(String option) {
        super(option);
    }
}

/**
 * Represents a video digital item.
 */
class VideoItem extends DigitalItem {
public VideoItem() {
    }
    public VideoItem(String option) {
        super(option);
    }
}

/**
 * Main class to demonstrate the Online Library System functionalities.
 */
 class OnlineLibrarySystem {
public OnlineLibrarySystem() {
    }
    public static void main(String[] args) {
        // Example usage of the Online Library System
        Customer customer = new Customer("John Doe");
        Order order = new Order();
        BookItem book = new BookItem("Print");
        ItemLine itemLine = new ItemLine(book, 1);
        
        // Add item line to order
        boolean added = order.addItemLine(itemLine);
        System.out.println("Item line added: " + added); // Should print true

        // Complete the order
        order.completeOrder();
        System.out.println("Order status: " + order.getStatus()); // Should print "Completed"
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:38:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
