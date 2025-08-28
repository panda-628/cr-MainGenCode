import java.util.ArrayList;
import java.util.List;

enum OrderStatus {
    PENDING,
    COMPLETED
}

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to this order if preconditions are met.
     * Preconditions: Order is PENDING, library item is AVAILABLE, and no duplicate item line exists.
     * Updates library item status to HOLD if it's a PRINT_FORMAT book or DISC digital item.
     * @param itemLine The item line to add
     * @return true if added successfully, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return false;
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) return false;

        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem().equals(libraryItem)) return false;
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);

        if (libraryItem instanceof BookItem) {
            BookItem book = (BookItem) libraryItem;
            if (book.getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) libraryItem;
            if (digital.getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Removes an item line from this order if it's PENDING.
     * Resets library item status to AVAILABLE if applicable.
     * @param itemLine The item line to remove
     * @return Updated item line count if successful, -1 if order is not PENDING
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return -1;
        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            itemLine.setOrder(null);
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if ((item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) ||
                    (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC)) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }
        return itemLines.size();
    }

    /**
     * Marks the order as COMPLETED and updates associated library items to LOAN status if applicable.
     */
    public void handleOrder() {
        setStatus(OrderStatus.COMPLETED);
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if ((item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) ||
                    (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC)) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts PRINT_FORMAT book items in this COMPLETED order.
     * @return Total quantity of PRINT_FORMAT books in the order
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem book = (BookItem) item;
                if (book.getType() == BookItemType.PRINT_FORMAT) {
                    count += itemLine.getQuantity();
                }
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

class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;
    private Order order;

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
        if (this.libraryItem != null) {
            this.libraryItem.getItemLines().remove(this);
        }
        this.libraryItem = libraryItem;
        if (this.libraryItem != null) {
            this.libraryItem.getItemLines().add(this);
        }
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

abstract class LibraryItem {
    private LibraryItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }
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

    /**
     * Calculates total downloads for this item in COMPLETED orders with DOWNLOADABLE option.
     * @return Total download count
     */
    public int calculateTotalDownloads() {
        int total = 0;
        for (ItemLine itemLine : getItemLines()) {
            Order order = itemLine.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED &&
                type == DigitalItemType.AUDIO && option == DigitalItemOption.DOWNLOADABLE) {
                total += itemLine.getQuantity();
            }
        }
        return total;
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
2025-06-27 12:30:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
