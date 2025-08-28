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
 * Class representing an order in the library system.
 */
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Get all item lines associated with this order.
     * @return A list of item lines in this order.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false; // Order must be pending
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false; // Library item must be available
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == libraryItem) {
                return false; // Duplicate item line
            }
        }

        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1; // Cannot remove from completed order
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size(); // Return updated count
        }
        return itemLines.size(); // Return unchanged count
    }

    /**
     * Handle the existing order by updating its status to completed.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Get the current status of the order.
     * @return The status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Set the status of the order.
     * @param status The new status to set.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Count all print-format book items in the order.
     * @return The count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Class representing an item line in an order.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Get the quantity of this item line.
     * @return The quantity of the item line.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Set the quantity of this item line.
     * @param quantity The new quantity to set.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Get the library item associated with this item line.
     * @return The library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Set the library item associated with this item line.
     * @param libraryItem The new library item to set.
     */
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

    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    /**
     * Get the status of the library item.
     * @return The status of the library item.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Set the status of the library item.
     * @param status The new status to set.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Enum representing the types of book items.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Class representing a book item in the library.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItem(BookItemType type) {
        super(LibraryItemStatus.AVAILABLE);
        this.type = type;
    }

    /**
     * Get the type of the book item.
     * @return The type of the book item.
     */
    public BookItemType getType() {
        return type;
    }

    /**
     * Set the type of the book item.
     * @param type The new type to set.
     */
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
 * Class representing a digital item in the library.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;
    private int totalDownloads = 0;

    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
        super(LibraryItemStatus.AVAILABLE);
        this.option = option;
        this.type = type;
    }

    /**
     * Calculate the total downloads for this digital item.
     * @return The total downloads if the item is downloadable, otherwise 0.
     */
    public int calculateTotalDownloads() {
        if (this.option == DigitalItemOption.DOWNLOADABLE) {
            return totalDownloads; // Only count downloadable items
        }
        return 0; // Not a downloadable item
    }

    /**
     * Get the option of this digital item.
     * @return The option of the digital item.
     */
    public DigitalItemOption getOption() {
        return option;
    }

    /**
     * Set the option of this digital item.
     * @param option The new option to set.
     */
    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    /**
     * Get the type of this digital item.
     * @return The type of the digital item.
     */
    public DigitalItemType getType() {
        return type;
    }

    /**
     * Set the type of this digital item.
     * @param type The new type to set.
     */
    public void setType(DigitalItemType type) {
        this.type = type;
    }

    /**
     * Increment the total download count for this digital item.
     */
    public void incrementDownloadCount() {
        this.totalDownloads++;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:25:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
