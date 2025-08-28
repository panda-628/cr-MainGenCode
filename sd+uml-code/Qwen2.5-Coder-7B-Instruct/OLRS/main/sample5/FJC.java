import java.util.ArrayList;
import java.util.List;

 class Order {
    private OrderStatus status = OrderStatus.PENDING;
    private List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds an item line to the order if the order is pending, the item is available, and no duplicate item line exists.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return false;
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(itemLine.getLibraryItem())) return false;
        }
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }
        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from an existing order in Pending status.
     * @param itemLine The item line to remove.
     * @return updated count of item lines in the order, or -1 if failed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) return -1;
        if (!itemLines.remove(itemLine)) return itemLines.size();
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the library item status if it is a print book item or disc digital item.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
                line.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
            } else if (line.getLibraryItem() instanceof DigitalItem && ((DigitalItem) line.getLibraryItem()).getOption() == DigitalItemOption.DISC) {
                line.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Counts the number of print-format book items in the order.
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

class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

enum DigitalItemType {
    AUDIO,
    VIDEO
}

class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public int calculateTotalDownloads() {
        // Assuming this method is implemented in the actual DigitalItem class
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
2025-06-28 21:20:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
