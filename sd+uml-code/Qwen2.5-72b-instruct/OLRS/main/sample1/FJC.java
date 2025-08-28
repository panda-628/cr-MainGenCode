import java.util.ArrayList;
import java.util.List;

// Enums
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

// Classes
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line is added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING || itemLine == null) {
            return false;
        }

        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        // Check for duplicates
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().equals(libraryItem)) {
                return false;
            }
        }

        // Add item line
        itemLines.add(itemLine);

        // Update library item status
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }

        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING || itemLine == null) {
            return -1;
        }

        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!itemLines.remove(itemLine)) {
            return -1;
        }

        // Reset library item status if applicable
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }

        return itemLines.size();
    }

    /**
     * Handle the order by updating its status and modifying library item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;

        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
                (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Count all completed orders that include print-format book items.
     * @return The total count of print-format book items in completed orders.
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

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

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

abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Calculate the total downloads for a specific audio digital item.
     * @return The total download count.
     */
    public int calculateTotalDownloads() {
        if (this.type != DigitalItemType.AUDIO || this.option != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }

        // Assuming some logic to fetch completed orders
        // For simplicity, return a placeholder value
        return 10; // Replace with actual logic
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
2025-07-02 15:28:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
