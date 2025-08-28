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
        return itemLines;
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
     * Calculates the total downloads for this audio digital item, considering completed orders and downloadable option.
     * @return The total number of downloads, or 0 if the item is not an audio downloadable item.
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
        if (libraryItem != null) {
            libraryItem.getItemLines().add(this);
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

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to the order.
     * Preconditions: The order must be in Pending status; the library item must be available. 
     * Checks for duplicate item lines (same library item). If valid, adds the item line and updates the library item's status to HOLD if it's a print book or disc digital item.
     * @param itemLine The item line to add.
     * @return true if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem == null || libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem().equals(libraryItem)) {
                return false;
            }
        }
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        boolean shouldHold = false;
        if (libraryItem instanceof BookItem) {
            BookItem bookItem = (BookItem) libraryItem;
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                shouldHold = true;
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) libraryItem;
            if (digitalItem.getOption() == DigitalItemOption.DISC) {
                shouldHold = true;
            }
        }
        if (shouldHold) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * Preconditions: The order must be in Pending status.
     * If successful, resets the library item's status to available if applicable and returns the new item line count.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines if successful, -1 if the order is not pending.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            itemLine.setOrder(null);
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) 
                    || (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                    libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the status of library items to LOAN if applicable.
     * Changes the order status to Completed and updates the library items' statuses from HOLD to LOAN for print books and disc digital items.
     */
    public void handleOrder() {
        if (status != OrderStatus.PENDING) {
            return;
        }
        setStatus(OrderStatus.COMPLETED);
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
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
     * Counts the number of print format book item appearances in this order if it's completed.
     * @return The total quantity of print book items in this completed order, 0 otherwise.
     */
    public int countPrintBookItemAppears() {
        if (this.getStatus() != OrderStatus.COMPLETED) {
            return 0;
        }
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
/*=== COMPILE LOG ===
2025-06-27 12:28:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
