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
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line is added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == libraryItem) {
                return false;  // Duplicate item line found
            }
        }

        itemLines.add(itemLine);
        
        // Update library item status
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1;  // Cannot remove item line from completed order
        }
        
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size();
        }
        return itemLines.size(); // Return current size if the item line was not found
    }

    /**
     * Handles the order by updating its status to completed.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Counts the number of print book items in the order.
     * @return The count of print book items in the order.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() instanceof BookItem &&
                ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a line item in an order, containing a quantity and a library item.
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
 * Enum representing the types of book items.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Represents a book item that can be either an eBook or a print format.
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
 * Enum representing the options for digital items.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enum representing the types of digital items.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Represents a digital item, which can be audio or video.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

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

    /**
     * Calculates the total number of downloads for this digital item.
     * @return The total download count for completed orders.
     */
    public int calculateTotalDownloads(List<Order> orders) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() == this && this.option == DigitalItemOption.DOWNLOADABLE) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:22:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
