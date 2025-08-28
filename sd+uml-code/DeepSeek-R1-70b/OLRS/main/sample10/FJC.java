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

// Abstract LibraryItem class
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

// BookItem class extending LibraryItem
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

// DigitalItem class extending LibraryItem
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
     * Calculates the total downloads for this audio digital item.
     * @return The total number of downloads. Returns 0 if the item is not an audio downloadable or no downloads found.
     */
    public int calculateTotalDownloads() {
        if (this.getType() != DigitalItemType.AUDIO || this.getOption() != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }
        // Implementation note: This method would typically require access to a list of completed orders.
        // Since the current model does not provide this, it returns 0.
        return 0;
    }
}

// ItemLine class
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

// Order class with core functionality
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Adds a new item line to the order if preconditions are met.
     * @param itemLine The item line to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine il : itemLines) {
            if (il.getLibraryItem().equals(item)) {
                return false;
            }
        }
        if (item instanceof BookItem) {
            BookItem bookItem = (BookItem) item;
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) item;
            if (digitalItem.getOption() == DigitalItemOption.DISC) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        }
        this.itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        if (this.itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getLibraryItem();
            if ((item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) ||
                (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC)) {
                if (item.getStatus() == LibraryItemStatus.HOLD) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
            return this.itemLines.size();
        }
        return -1;
    }

    /**
     * Handles the order by marking it as completed and updating library item statuses.
     */
    public void handleOrder() {
        if (this.status == OrderStatus.COMPLETED) {
            return;
        }
        this.status = OrderStatus.COMPLETED;
        for (ItemLine il : itemLines) {
            LibraryItem item = il.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem bookItem = (BookItem) item;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    if (item.getStatus() == LibraryItemStatus.HOLD) {
                        item.setStatus(LibraryItemStatus.LOAN);
                    }
                }
            } else if (item instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) item;
                if (digitalItem.getOption() == DigitalItemOption.DISC) {
                    if (item.getStatus() == LibraryItemStatus.HOLD) {
                        item.setStatus(LibraryItemStatus.LOAN);
                    }
                }
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Counts the number of print-format book items in this order.
     * @return The count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine il : itemLines) {
            LibraryItem item = il.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem bookItem = (BookItem) item;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    count++;
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:34:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
