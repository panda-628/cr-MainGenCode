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
        return new ArrayList<>(itemLines);
    }

    /**
     * Adds a new item line to the order if preconditions are met.
     * Preconditions: Order must be PENDING; library item must be AVAILABLE; no duplicate item lines.
     * For PRINT_FORMAT book or DISC digital items, updates status to HOLD.
     * @param newItemLine The item line to add
     * @return true if added, false otherwise
     */
    public boolean addItemLine(ItemLine newItemLine) {
        if (status != OrderStatus.PENDING) return false;
        LibraryItem item = newItemLine.getLibraryItem();
        if (item == null || item.getStatus() != LibraryItemStatus.AVAILABLE) return false;

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) return false;
        }

        itemLines.add(newItemLine);
        newItemLine.setOrder(this);

        if (item instanceof BookItem) {
            BookItem book = (BookItem) item;
            if (book.getType() == BookItemType.PRINT_FORMAT) {
                book.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) item;
            if (digital.getOption() == DigitalItemOption.DISC) {
                digital.setStatus(LibraryItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Removes an item line from the order if in PENDING status.
     * Resets item status to AVAILABLE if applicable.
     * @param itemLine The item line to remove
     * @return Updated item line count if successful, -1 otherwise
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return -1;
        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            itemLine.setOrder(null);
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates item statuses from HOLD to LOAN where applicable.
     */
    public void handleOrder() {
        if (status != OrderStatus.PENDING) return;
        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.LOAN);
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts print book items in completed orders.
     * @return Total count of print book items in this completed order
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;
        int count = 0;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                count += line.getQuantity();
            }
        }
        return count;
    }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}

class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;
    private Order order;

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LibraryItem getLibraryItem() { return libraryItem; }
    public void setLibraryItem(LibraryItem libraryItem) {
        if (this.libraryItem != null) {
            this.libraryItem.removeItemLine(this);
        }
        this.libraryItem = libraryItem;
        if (libraryItem != null) {
            libraryItem.addItemLine(this);
        }
    }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}

enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

abstract class LibraryItem {
    private LibraryItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItemStatus getStatus() { return status; }
    public void setStatus(LibraryItemStatus status) { this.status = status; }

    public void addItemLine(ItemLine itemLine) { itemLines.add(itemLine); }
    public void removeItemLine(ItemLine itemLine) { itemLines.remove(itemLine); }
    public List<ItemLine> getItemLines() { return new ArrayList<>(itemLines); }
}

enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() { return type; }
    public void setType(BookItemType type) { this.type = type; }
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
     * Calculates total downloads for AUDIO type with DOWNLOADABLE option in completed orders.
     * @return Total download count
     */
    public int calculateTotalDownloads() {
        int total = 0;
        for (ItemLine line : getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED 
                    && type == DigitalItemType.AUDIO 
                    && option == DigitalItemOption.DOWNLOADABLE) {
                total += line.getQuantity();
            }
        }
        return total;
    }

    public DigitalItemOption getOption() { return option; }
    public void setOption(DigitalItemOption option) { this.option = option; }
    public DigitalItemType getType() { return type; }
    public void setType(DigitalItemType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-27 12:29:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
