import java.util.ArrayList;
import java.util.List;

// Enums
enum OrderStatus {
    PENDING,
    COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

enum DigitalItemType {
    AUDIO,
    VIDEO
}

// Classes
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

abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItem(LibraryItemStatus status, BookItemType type) {
        super(status);
        this.type = type;
    }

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

    public DigitalItem(LibraryItemStatus status, DigitalItemOption option, DigitalItemType type) {
        super(status);
        this.option = option;
        this.type = type;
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

    /**
     * Calculate the total downloads for this Audio DigitalItem that's downloadable.
     * @param orders List of all orders to check
     * @return Total download count
     */
    public int calculateTotalDownloads(List<Order> orders) {
        if (this.getType() != DigitalItemType.AUDIO || this.getOption() != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }
        int downloadCount = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() == this) {
                        downloadCount += itemLine.getQuantity();
                    }
                }
            }
        }
        return downloadCount;
    }
}

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order(OrderStatus status) {
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines); // Return a copy to avoid external modification
    }

    /**
     * Add a new item line to the order if conditions are met.
     * @param itemLine ItemLine to add
     * @return true if added, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        // Check if order is pending
        if (this.status != OrderStatus.PENDING) {
            return false;
        }

        // Check if library item is available
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        // Check for duplicate item line
        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem() == item) {
                return false;
            }
        }

        // Add the item line
        this.itemLines.add(itemLine);

        // Update item status if necessary
        if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
            item.setStatus(LibraryItemStatus.HOLD);
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
            item.setStatus(LibraryItemStatus.HOLD);
        }

        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine ItemLine to remove
     * @return New count of item lines, or -1 if order is completed
     */
    public int removeItemLine(ItemLine itemLine) {
        // Check if order is pending
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }

        // Remove the item line
        boolean removed = this.itemLines.remove(itemLine);
        if (!removed) {
            return this.itemLines.size(); // Return current size if not removed
        }

        // Reset item status if it was on hold
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() == LibraryItemStatus.HOLD) {
            item.setStatus(LibraryItemStatus.AVAILABLE);
        }

        return this.itemLines.size();
    }

    /**
     * Handle the order by marking it as completed and updating item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : this.itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                item.setStatus(LibraryItemStatus.LOAN);
            } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                item.setStatus(LibraryItemStatus.LOAN);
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
     * Count the number of print book items in this order.
     * @return Count of print book items
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : this.itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:31:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
