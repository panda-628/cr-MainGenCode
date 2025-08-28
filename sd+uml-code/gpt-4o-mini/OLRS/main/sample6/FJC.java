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
 * Represents a customer order containing multiple item lines.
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
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine existingItemLine : itemLines) {
            if (existingItemLine.getLibraryItem() == libraryItem) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        // Update the status of the library item if necessary
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1;
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            // Reset status if it was on hold
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
        return itemLines.size();
    }

    /**
     * Handles the order by completing it and updating item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            // Update status to LOAN if applicable
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Gets the status of the order.
     * @return The status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the order.
     * @param status The new status of the order.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return Total order count with print-format book items, 0 if none.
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
}

/**
 * Represents an item line in an order, containing quantity and the associated library item.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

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
 * Represents a book item in the library.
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
 * Represents a digital item in the library.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;
    private int downloadCount; // To store total downloads

    /**
     * Counts total downloads for the digital item if it's an audio type and downloadable.
     * @return Total downloads for the audio digital item.
     */
    public int calculateTotalDownloads() {
        if (this.type == DigitalItemType.AUDIO && this.option == DigitalItemOption.DOWNLOADABLE) {
            return downloadCount; // Assuming downloadCount is tracked elsewhere.
        }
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
2025-06-30 14:31:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
