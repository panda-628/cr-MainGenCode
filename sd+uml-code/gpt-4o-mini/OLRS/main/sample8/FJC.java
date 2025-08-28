import java.util.ArrayList;
import java.util.List;

/**
 * Enumeration representing the possible statuses of an Order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Represents an Order containing multiple item lines.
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
     * Adds a new item line to the order if certain conditions are met.
     * @param itemLine The item line to be added.
     * @return True if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status == OrderStatus.PENDING && itemLine.getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE) {
            for (ItemLine existingLine : itemLines) {
                if (existingLine.getLibraryItem().equals(itemLine.getLibraryItem())) {
                    return false; // Duplicate item line
                }
            }
            itemLines.add(itemLine);
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
            return true;
        }
        return false;
    }

    /**
     * Removes an item line from the order if it is pending.
     * @param itemLine The item line to be removed.
     * @return The updated count of item lines in the order or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1; // Can't remove item line if order is completed
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the status of associated library items.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Counts the occurrences of print-format book items in the completed orders.
     * @return The total number of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem() instanceof BookItem &&
                ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

/**
 * Represents an item line in an order, containing a quantity and a library item.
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
 * Enumeration representing the possible statuses of a LibraryItem.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Abstract class representing a LibraryItem with a status.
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
 * Enumeration representing the types of BookItems.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Represents a book item, which can be of different types.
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
 * Enumeration representing the options for DigitalItems.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enumeration representing the types of DigitalItems.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Represents a digital item, which can be either audio or video.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public int calculateTotalDownloads() {
        // Implementation for counting downloads would go here
        // For now, it returns 0 as placeholder
        return 0;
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
2025-06-30 14:25:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
