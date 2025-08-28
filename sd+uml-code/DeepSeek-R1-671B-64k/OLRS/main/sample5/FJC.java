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

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines);
    }

    /**
     * Adds a new item line to the order if preconditions are met.
     * Preconditions: Order status must be PENDING, library item must be AVAILABLE, and no duplicate item lines exist.
     * Modifies library item status to HOLD if it's a print book or disc digital item.
     * @param itemLine The item line to add
     * @return true if item line is added, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || itemLine == null) return false;
        LibraryItem item = itemLine.getLibraryItem();
        if (item == null || item.getStatus() != LibraryItemStatus.AVAILABLE) return false;

        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem().equals(item)) return false;
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);

        if (item instanceof BookItem) {
            BookItem book = (BookItem) item;
            if (book.getType() == BookItemType.PRINT_FORMAT) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) item;
            if (digital.getOption() == DigitalItemOption.DISC) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        }

        return true;
    }

    /**
     * Removes an item line from the order if it's in PENDING status.
     * Resets library item status to AVAILABLE if applicable.
     * @param itemLine The item line to remove
     * @return Updated item line count if successful, -1 otherwise
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || !itemLines.contains(itemLine)) return -1;

        itemLines.remove(itemLine);
        itemLine.setOrder(null);

        LibraryItem item = itemLine.getLibraryItem();
        if (item != null) {
            boolean isPrintOrDisc = false;
            if (item instanceof BookItem) {
                isPrintOrDisc = ((BookItem) item).getType() == BookItemType.PRINT_FORMAT;
            } else if (item instanceof DigitalItem) {
                isPrintOrDisc = ((DigitalItem) item).getOption() == DigitalItemOption.DISC;
            }

            if (isPrintOrDisc && item.getStatus() == LibraryItemStatus.HOLD) {
                item.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }

        return itemLines.size();
    }

    /**
     * Completes the order and updates library item statuses to LOAN if applicable.
     */
    public void handleOrder() {
        if (status != OrderStatus.PENDING) return;

        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                if (item instanceof BookItem) {
                    BookItem book = (BookItem) item;
                    if (book.getType() == BookItemType.PRINT_FORMAT) {
                        item.setStatus(LibraryItemStatus.LOAN);
                    }
                } else if (item instanceof DigitalItem) {
                    DigitalItem digital = (DigitalItem) item;
                    if (digital.getOption() == DigitalItemOption.DISC) {
                        item.setStatus(LibraryItemStatus.LOAN);
                    }
                }
            }
        }
    }

    /**
     * Counts print format book items in completed orders.
     * @return Total quantity of print book items in this completed order
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) return 0;

        int count = 0;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem book = (BookItem) item;
                if (book.getType() == BookItemType.PRINT_FORMAT) {
                    count += line.getQuantity();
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
        if (libraryItem != null && !libraryItem.getItemLines().contains(this)) {
            libraryItem.getItemLines().add(this);
        }
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        if (this.order == order) return;

        Order oldOrder = this.order;
        this.order = order;

        if (oldOrder != null) {
            oldOrder.getItemLines().remove(this);
        }
        if (order != null && !order.getItemLines().contains(this)) {
            order.getItemLines().add(this);
        }
    }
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

    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
            itemLine.setLibraryItem(this);
        }
    }

    public void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
        if (itemLine.getLibraryItem() == this) {
            itemLine.setLibraryItem(null);
        }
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
     * Calculates total downloads for this audio digital item in completed orders.
     * @return Total download count if item is downloadable audio, 0 otherwise
     */
    public int calculateTotalDownloads() {
        if (type != DigitalItemType.AUDIO || option != DigitalItemOption.DOWNLOADABLE) return 0;

        int total = 0;
        for (ItemLine line : getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
                total += line.getQuantity();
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
2025-06-27 12:29:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
