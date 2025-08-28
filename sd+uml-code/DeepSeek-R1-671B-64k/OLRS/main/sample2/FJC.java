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
     * Preconditions: Order must be PENDING, library item available, no duplicate item lines.
     * Updates library item status to HOLD for print books/disc items.
     * @param itemLine The item line to add
     * @return true if added successfully, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return false;
        LibraryItem item = itemLine.getLibraryItem();
        
        if (item == null || item.getStatus() != LibraryItemStatus.AVAILABLE) return false;
        if (hasDuplicate(item)) return false;
        
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        updateItemStatusOnAdd(item);
        return true;
    }

    private boolean hasDuplicate(LibraryItem newItem) {
        return itemLines.stream().anyMatch(line -> line.getLibraryItem().equals(newItem));
    }

    private void updateItemStatusOnAdd(LibraryItem item) {
        if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
            item.setStatus(LibraryItemStatus.HOLD);
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
            item.setStatus(LibraryItemStatus.HOLD);
        }
    }

    /**
     * Removes an item line from a PENDING order.
     * Resets library item status to AVAILABLE if applicable.
     * @param itemLine The item line to remove
     * @return New item line count if successful, -1 if order isn't PENDING
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return -1;
        if (!itemLines.remove(itemLine)) return itemLines.size();
        
        itemLine.setOrder(null);
        resetItemStatusOnRemove(itemLine.getLibraryItem());
        return itemLines.size();
    }

    private void resetItemStatusOnRemove(LibraryItem item) {
        if (item.getStatus() == LibraryItemStatus.HOLD) {
            if ((item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) ||
                (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC)) {
                item.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
    }

    /**
     * Completes the order and updates library items to LOAN status where applicable
     */
    public void handleOrder() {
        setStatus(OrderStatus.COMPLETED);
        itemLines.forEach(line -> {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if ((item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) ||
                    (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC)) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        });
    }

    /**
     * Counts print book items in completed orders
     * @return Count of print books in completed order, 0 otherwise
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;
        return (int) itemLines.stream()
                .filter(line -> line.getLibraryItem() instanceof BookItem)
                .filter(line -> ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                .count();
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
        if (this.libraryItem != null) this.libraryItem.removeReferencingItemLine(this);
        this.libraryItem = libraryItem;
        if (libraryItem != null) libraryItem.addReferencingItemLine(this);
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
    private List<ItemLine> referencingItemLines = new ArrayList<>();

    public LibraryItemStatus getStatus() { return status; }
    public void setStatus(LibraryItemStatus status) { this.status = status; }

    public void addReferencingItemLine(ItemLine line) {
        if (!referencingItemLines.contains(line)) referencingItemLines.add(line);
    }
    public void removeReferencingItemLine(ItemLine line) {
        referencingItemLines.remove(line);
    }
    public List<ItemLine> getReferencingItemLines() {
        return new ArrayList<>(referencingItemLines);
    }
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
     * Calculates total downloads for audio/downloadable items in completed orders
     * @return Total download count
     */
    public int calculateTotalDownloads() {
        if (type != DigitalItemType.AUDIO || option != DigitalItemOption.DOWNLOADABLE) return 0;
        
        return getReferencingItemLines().stream()
                .filter(line -> line.getOrder() != null && line.getOrder().getStatus() == OrderStatus.COMPLETED)
                .mapToInt(ItemLine::getQuantity)
                .sum();
    }

    public DigitalItemOption getOption() { return option; }
    public void setOption(DigitalItemOption option) { this.option = option; }
    public DigitalItemType getType() { return type; }
    public void setType(DigitalItemType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-27 12:28:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
