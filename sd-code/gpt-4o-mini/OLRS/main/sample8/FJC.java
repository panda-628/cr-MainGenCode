import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    private String title;
    private String status; // available, hold, loan

public LibraryItem() {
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
 * Represents a book item which can be in eBook or print format.
 */
class BookItem extends LibraryItem {
 enum Format { EBOOK, PRINT }
    
    private Format format;

public BookItem() {
    }
    public Format getFormat() {
        return format;
    }

    public void setFormat(Format format) {
        this.format = format;
    }
}

/**
 * Represents a digital item which can be audio or video.
 */
class DigitalItem extends LibraryItem {
 enum Type { AUDIO, VIDEO }
 enum Option { DOWNLOADABLE, DISC }
    
    private Type type;
    private Option option;

public DigitalItem() {
    }
    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Option getOption() {
        return option;
    }

    public void setOption(Option option) {
        this.option = option;
    }
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;

public ItemLine() {
    }
    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Represents a customer order.
 */
class Order {
 enum Status { PENDING, COMPLETED }
    
    private Status status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = Status.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to be added.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != Status.PENDING) {
            return false; // Order must be in Pending status
        }
        
        LibraryItem item = itemLine.getLibraryItem();
        if (!item.getStatus().equals("available")) {
            return false; // Library item must be available
        }
        
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) {
                return false; // Duplicate item line
            }
        }

        itemLines.add(itemLine);
        // Update status to hold if conditions are met
        if (item instanceof BookItem && ((BookItem) item).getFormat() == BookItem.Format.PRINT) {
            item.setStatus("hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to be removed.
     * @return the updated count of item lines or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == Status.COMPLETED) {
            return -1; // Cannot remove from completed order
        }
        
        if (itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getLibraryItem();
            // Reset status to available if it was previously hold
            if (item.getStatus().equals("hold") &&
                (item instanceof BookItem && ((BookItem) item).getFormat() == BookItem.Format.PRINT ||
                 item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItem.Option.DISC)) {
                item.setStatus("available");
            }
        }
        
        return itemLines.size();
    }

    /**
     * Completes the order and updates item statuses.
     */
    public void completeOrder() {
        this.status = Status.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus().equals("hold") &&
                (item instanceof BookItem && ((BookItem) item).getFormat() == BookItem.Format.PRINT ||
                 item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItem.Option.DISC)) {
                item.setStatus("loan");
            }
        }
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }
}

/**
 * Represents a customer who can place orders.
 */
class Customer {
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:42:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
