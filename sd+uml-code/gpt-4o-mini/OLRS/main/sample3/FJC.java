import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the possible statuses of an order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Class representing an order containing multiple item lines.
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
     * Preconditions: The order must be in Pending status; the library item must be available (not Hold or Loan).
     * Ensures no duplicate item line (same library item) exists in the order.
     * Modifies the library item’s status from available to hold if it's a print format book item or disc digital item.
     * @param itemLine the item line to be added.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING || itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == itemLine.getLibraryItem()) {
                return false; // Duplicate item line
            }
        }

        itemLines.add(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        
        return true;
    }

    /**
     * Removes an item line from the order.
     * If successful, resets the library item’s status to available if it was previously Hold.
     * @param itemLine the item line to be removed.
     * @return the updated count of item lines in the order, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1; // Cannot remove item line from completed order
        }

        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE); // Reset status to available
            }
        }

        return itemLines.size();
    }

    /**
     * Handles the order by updating the status to completed and modifies library item statuses.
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
     * Counts the number of print-format book items in the order.
     * @return the count of print-format book items.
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
 * Enum representing the possible statuses of a library item.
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
 * Class representing a book item.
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
 * Class representing a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;
    private int downloadCount = 0; // to track downloads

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
     * Calculates the total downloads for this digital item.
     * Only counts completed orders with this item and if the option is Downloadable.
     * @return total download count.
     */
    public int calculateTotalDownloads(List<Order> orders) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() == this && this.option == DigitalItemOption.DOWNLOADABLE) {
                        totalDownloads += itemLine.getQuantity(); // Assuming quantity reflects download count
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:27:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
