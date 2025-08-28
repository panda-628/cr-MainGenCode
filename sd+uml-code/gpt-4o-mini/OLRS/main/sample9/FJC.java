import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the status of an order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Represents an order containing multiple item lines.
 */
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to be added.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false; // Order must be in PENDING status
        }
        if (itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false; // Library item must be available
        }
        for (ItemLine existingItemLine : itemLines) {
            if (existingItemLine.getLibraryItem() == itemLine.getLibraryItem()) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        if (itemLine.getLibraryItem() instanceof BookItem && 
            ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to be removed.
     * @return The updated count of item lines in the order, or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1; // Cannot remove item line from a completed order
        }
        if (itemLines.remove(itemLine)) {
            if (itemLine.getLibraryItem().getStatus() == LibraryItemStatus.HOLD) {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size(); // Return updated count
        }
        return itemLines.size(); // Item line was not present
    }

    /**
     * Handle the order by updating its status to completed.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem() instanceof BookItem && 
                ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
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
 * Enum representing the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Abstract class representing a library item.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Enum representing types of book items.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Enum representing options for digital items.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enum representing types of digital items.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Represents a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;
    private int downloadCount;

    public int calculateTotalDownloads() {
        return (this.option == DigitalItemOption.DOWNLOADABLE) ? downloadCount : 0;
    }

    public DigitalItemOption getOption() {
        return option;
    }

    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    public DigitalItemType getType() {
        return type;
    }

    public void setType(DigitalItemType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:29:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
