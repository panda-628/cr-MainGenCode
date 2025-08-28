import java.util.ArrayList;
import java.util.List;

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
        return new ArrayList<>(itemLines);
    }

    void addItemLine(ItemLine itemLine) {
        itemLines.add(itemLine);
    }

    void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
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
     * Calculates total downloads for this Audio downloadable digital item.
     * Only counts COMPLETED orders and downloadable items.
     * @return Total quantity across valid orders
     */
    public int calculateTotalDownloads() {
        if (this.getType() != DigitalItemType.AUDIO || this.getOption() != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }

        int total = 0;
        for (ItemLine itemLine : getItemLines()) {
            Order order = itemLine.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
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

class ItemLine {
    private Order order;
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
        if (this.libraryItem != null) {
            this.libraryItem.removeItemLine(this);
        }
        this.libraryItem = libraryItem;
        if (this.libraryItem != null) {
            this.libraryItem.addItemLine(this);
        }
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds item line to order if PENDING status and validations pass
     * @param itemLine ItemLine to be added
     * @return true if addition successful
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) return false;
        LibraryItem libItem = itemLine.getLibraryItem();

        if (libItem == null || libItem.getStatus() != LibraryItemStatus.AVAILABLE) return false;
        if (itemLine.getOrder() != null) return false;
        
        for (ItemLine il : itemLines) {
            if (il.getLibraryItem().equals(libItem)) return false;
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);

        if (libItem instanceof BookItem && ((BookItem) libItem).getType() == BookItemType.PRINT_FORMAT) {
            libItem.setStatus(LibraryItemStatus.HOLD);
        } else if (libItem instanceof DigitalItem && ((DigitalItem) libItem).getOption() == DigitalItemOption.DISC) {
            libItem.setStatus(LibraryItemStatus.HOLD);
        }

        return true;
    }

    /**
     * Removes item line from PENDING order and resets status
     * @param itemLine ItemLine to remove
     * @return New item count or -1 if failed
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || !itemLines.contains(itemLine)) return -1;

        itemLines.remove(itemLine);
        itemLine.setOrder(null);
        LibraryItem libItem = itemLine.getLibraryItem();

        if (libItem instanceof BookItem && ((BookItem) libItem).getType() == BookItemType.PRINT_FORMAT
            && libItem.getStatus() == LibraryItemStatus.HOLD) {
            libItem.setStatus(LibraryItemStatus.AVAILABLE);
        } else if (libItem instanceof DigitalItem && ((DigitalItem) libItem).getOption() == DigitalItemOption.DISC
            && libItem.getStatus() == LibraryItemStatus.HOLD) {
            libItem.setStatus(LibraryItemStatus.AVAILABLE);
        }

        return itemLines.size();
    }

    /**
     * Completes order and updates relevant items to LOAN status
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine il : itemLines) {
            LibraryItem libItem = il.getLibraryItem();
            if (libItem.getStatus() != LibraryItemStatus.HOLD) continue;

            if (libItem instanceof BookItem && ((BookItem) libItem).getType() == BookItemType.PRINT_FORMAT) {
                libItem.setStatus(LibraryItemStatus.LOAN);
            } else if (libItem instanceof DigitalItem && ((DigitalItem) libItem).getOption() == DigitalItemOption.DISC) {
                libItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Counts print book items in COMPLETED order
     * @return Number of print book items
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;
        int count = 0;
        for (ItemLine il : itemLines) {
            LibraryItem li = il.getLibraryItem();
            if (li instanceof BookItem && ((BookItem) li).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }

    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:29:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
