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
 * Enum representing the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Enum representing the type of a book item.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Enum representing the option of a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enum representing the type of a digital item.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Abstract class representing a library item.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    /**
     * Gets the status of the library item.
     * @return The current status of the library item.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the library item.
     * @param status The new status of the library item.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Class representing a book item.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    /**
     * Gets the type of the book item.
     * @return The type of the book item.
     */
    public BookItemType getType() {
        return type;
    }

    /**
     * Sets the type of the book item.
     * @param type The new type of the book item.
     */
    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Class representing a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Gets the option of the digital item.
     * @return The option of the digital item.
     */
    public DigitalItemOption getOption() {
        return option;
    }

    /**
     * Sets the option of the digital item.
     * @param option The new option of the digital item.
     */
    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    /**
     * Gets the type of the digital item.
     * @return The type of the digital item.
     */
    public DigitalItemType getType() {
        return type;
    }

    /**
     * Sets the type of the digital item.
     * @param type The new type of the digital item.
     */
    public void setType(DigitalItemType type) {
        this.type = type;
    }

    /**
     * Calculates the total downloads for a specific audio digital item.
     * Only considers orders with Completed status and downloadable items.
     * @return Total download count, or 0 if no downloads exist.
     */
    public int calculateTotalDownloads() {
        // Placeholder logic for calculating downloads
        return 0; // Replace with actual implementation
    }
}

/**
 * Class representing an item line in an order.
 */
class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;

    /**
     * Gets the quantity of the item line.
     * @return The quantity of the item line.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item line.
     * @param quantity The new quantity of the item line.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the library item associated with the item line.
     * @return The library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Sets the library item associated with the item line.
     * @param libraryItem The new library item.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Class representing an order in the online library system.
 */
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Constructor to initialize an order.
     */
    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Gets the status of the order.
     * @return The current status of the order.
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
     * Gets the list of item lines in the order.
     * @return The list of item lines.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to the order.
     * Preconditions: Order must be in Pending status, library item must be available,
     * and no duplicate item line exists.
     * @param itemLine The item line to add.
     * @return True if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING || itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        // Check for duplicate item line
        for (ItemLine existingItemLine : itemLines) {
            if (existingItemLine.getLibraryItem().equals(itemLine.getLibraryItem())) {
                return false;
            }
        }

        // Add item line
        itemLines.add(itemLine);

        // Modify library item status
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * Preconditions: Order must be in Pending status.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if removal fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }

        // Remove item line
        boolean removed = itemLines.remove(itemLine);
        if (!removed) {
            return -1;
        }

        // Reset library item status
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
            ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
             (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC))) {
            libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
        }

        return itemLines.size();
    }

    /**
     * Handles the order by updating its status to Completed and modifying library item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;

        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
                (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return The total count of such orders.
     */
    public int countPrintBookItemAppears() {
        if (this.status != OrderStatus.COMPLETED) {
            return 0;
        }

        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }

        return count;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:27:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
