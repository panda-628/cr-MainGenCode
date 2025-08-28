import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

enum OrderStatus {
    PENDING, COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
}

enum BookItemType {
    EBOOK, PRINT_FORMAT
}

enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

enum DigitalItemType {
    AUDIO, VIDEO
}

class Order {
    private OrderStatus status;
    private final List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds a new item line to the order if preconditions are met.
     * @param itemLine The item line to be added.
     * @return true if the item line is added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return false;
        
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem == null || libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) 
            return false;
        
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(libraryItem)) 
                return false;
        }
        
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        
        if (libraryItem instanceof BookItem) {
            BookItem book = (BookItem) libraryItem;
            if (book.getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) libraryItem;
            if (digital.getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Removes an item line from the order and updates associated library item status.
     * @param itemLine The item line to be removed.
     * @return Updated count of item lines if successful, -1 otherwise.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || !itemLines.remove(itemLine)) 
            return -1;
        
        itemLine.setOrder(null);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates associated library item statuses to LOAN if applicable.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.LOAN);
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts print format book items in the order when it's completed.
     * @return Total quantity of print book items in completed orders, 0 otherwise.
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;
        int count = 0;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                count += line.getQuantity();
            }
        }
        return count;
    }

    // Getters and Setters
    public List<ItemLine> getItemLines() { return Collections.unmodifiableList(itemLines); }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}

class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;
    private Order order;

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LibraryItem getLibraryItem() { return libraryItem; }
    public void setLibraryItem(LibraryItem libraryItem) {
        if (this.libraryItem != null) this.libraryItem.removeItemLine(this);
        this.libraryItem = libraryItem;
        if (libraryItem != null) libraryItem.addItemLine(this);
    }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}

abstract class LibraryItem {
    private LibraryItemStatus status;
    private final List<ItemLine> itemLines = new ArrayList<>();

    public void addItemLine(ItemLine line) { itemLines.add(line); }
    public void removeItemLine(ItemLine line) { itemLines.remove(line); }
    public List<ItemLine> getItemLines() { return Collections.unmodifiableList(itemLines); }
    
    public LibraryItemStatus getStatus() { return status; }
    public void setStatus(LibraryItemStatus status) { this.status = status; }
}

class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() { return type; }
    public void setType(BookItemType type) { this.type = type; }
}

class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Calculates total downloads for an Audio digital item with Downloadable option in completed orders.
     * @return Total download count, 0 if conditions are not met.
     */
    public int calculateTotalDownloads() {
        if (type != DigitalItemType.AUDIO || option != DigitalItemOption.DOWNLOADABLE) return 0;
        int total = 0;
        for (ItemLine line : getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
                total += line.getQuantity();
            }
        }
        return total;
    }

    public DigitalItemOption getOption() { return option; }
    public void setOption(DigitalItemOption option) { this.option = option; }
    public DigitalItemType getType() { return type; }
    public void setType(DigitalItemType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-27 12:27:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
