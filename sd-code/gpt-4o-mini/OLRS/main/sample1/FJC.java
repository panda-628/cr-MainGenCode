import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer who can place multiple orders.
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
     * Adds a new item line to the order if conditions are met.
     * @param itemLine The item line to add.
     * @return true if the item line was added; false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return false; // Order must be pending
        }
        
        if (itemLines.stream().anyMatch(il -> il.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false; // Duplicate item line
        }

        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItem.Status.AVAILABLE) {
            return false; // Item must be available
        }

        itemLines.add(itemLine);
        libraryItem.setStatus(libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat() == BookItem.Format.PRINT
                            ? LibraryItem.Status.HOLD
                            : LibraryItem.Status.AVAILABLE);
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return Updated count of item lines if successful; -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return -1; // Order must be pending
        }

        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItem.Status.HOLD &&
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat() == BookItem.Format.PRINT ||
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItem.Option.DISC)) {
                libraryItem.setStatus(LibraryItem.Status.AVAILABLE);
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates item statuses.
     */
    public void completeOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat() == BookItem.Format.PRINT ||
                libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItem.Option.DISC) {
                libraryItem.setStatus(LibraryItem.Status.LOAN);
            }
        }
    }
}

/**
 * Represents a line item within an order.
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
 enum Status { AVAILABLE, HOLD, LOAN }
    
    private String title;
    private Status status;

public LibraryItem() {
        this.status = Status.AVAILABLE;
    }
    protected LibraryItem(String title) {
        this.title = title;
        this.status = Status.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
 enum Format { EBOOK, PRINT }
    
    private Format format;

public BookItem() {
    }
    public BookItem(String title, Format format) {
        super(title);
        this.format = format;
    }

    public Format getFormat() {
        return format;
    }

    public void setFormat(Format format) {
        this.format = format;
    }
}

/**
 * Represents a digital item.
 */
abstract class DigitalItem extends LibraryItem {
 enum Option { DOWNLOADABLE, DISC }
    
    private Option option;

public DigitalItem() {
    }
    protected DigitalItem(String title, Option option) {
        super(title);
        this.option = option;
    }

    public Option getOption() {
        return option;
    }

    public void setOption(Option option) {
        this.option = option;
    }
}

/**
 * Represents an audio digital item.
 */
class AudioItem extends DigitalItem {
public AudioItem() {
    }
    public AudioItem(String title, Option option) {
        super(title, option);
    }
}

/**
 * Represents a video digital item.
 */
class VideoItem extends DigitalItem {
public VideoItem() {
    }
    public VideoItem(String title, Option option) {
        super(title, option);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:41:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
