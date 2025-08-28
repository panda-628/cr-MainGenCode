import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the library system.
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
 * Represents an order placed by a customer.
 */
class Order {
    private List<ItemLine> itemLines;
    private String status; // Pending or Completed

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
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line was added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("Pending")) return false; // Order must be pending
        if (itemLines.stream().anyMatch(il -> il.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false; // Duplicate item line
        }
        if (!itemLine.getLibraryItem().isAvailable()) {
            return false; // Library item must be available
        }

        // Modify status if necessary
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
            itemLine.getLibraryItem().setStatus("Hold");
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
            itemLine.getLibraryItem().setStatus("Hold");
        }
        
        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status.equals("Completed")) return -1; // Cannot remove from completed order

        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            LibraryItem libItem = itemLine.getLibraryItem();
            if (libItem.getStatus().equals("Hold")) {
                libItem.setStatus("Available"); // Reset status to available
            }
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the status and item statuses accordingly.
     */
    public void completeOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libItem = itemLine.getLibraryItem();
            if (libItem instanceof BookItem && ((BookItem) libItem).isPrintFormat()) {
                libItem.setStatus("Loan");
            } else if (libItem instanceof DigitalItem && ((DigitalItem) libItem).isDisc()) {
                libItem.setStatus("Loan");
            }
        }
    }
}

/**
 * Represents a line item in an order, linking an order to a library item.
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
    private String status; // Available, Hold, Loan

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

    public boolean isAvailable() {
        return "Available".equals(status);
    }
}

/**
 * Represents a book item, which can be of eBook or print format.
 */
class BookItem extends LibraryItem {
    private boolean isPrintFormat;

public BookItem() {
    }
    public BookItem(String title, boolean isPrintFormat) {
        super(title);
        this.isPrintFormat = isPrintFormat;
    }

    public boolean isPrintFormat() {
        return isPrintFormat;
    }
}

/**
 * Abstract class representing a digital item.
 */
abstract class DigitalItem extends LibraryItem {
    private boolean isDisc;

public DigitalItem() {
    }
    public DigitalItem(String title, boolean isDisc) {
        super(title);
        this.isDisc = isDisc;
    }

    public boolean isDisc() {
        return isDisc;
    }
}

/**
 * Represents an audio digital item.
 */
class AudioItem extends DigitalItem {
public AudioItem() {
    }
    public AudioItem(String title, boolean isDisc) {
        super(title, isDisc);
    }
}

/**
 * Represents a video digital item.
 */
class VideoItem extends DigitalItem {
public VideoItem() {
    }
    public VideoItem(String title, boolean isDisc) {
        super(title, isDisc);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
