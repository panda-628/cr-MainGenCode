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

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public void addItemLine(ItemLine itemLine) {
        itemLines.add(itemLine);
    }

    public void removeItemLine(ItemLine itemLine) {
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
     * Calculates the total download count for this audio digital item in completed orders.
     * Only considers downloadable items.
     * @return The total download count.
     */
    public int calculateTotalDownloads() {
        if (this.getType() != DigitalItemType.AUDIO || this.getOption() != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }

        int total = 0;
        for (ItemLine itemLine : this.getItemLines()) {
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

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Adds a new item line to the order if the order is pending and the library item is available.
     * Checks for duplicate library items and updates their status to HOLD if applicable.
     * @param itemLine The item line to add. Must not be null.
     * @return true if the item line is added successfully, false otherwise.
     * @throws IllegalArgumentException if itemLine is null.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (itemLine == null) {
            throw new IllegalArgumentException("itemLine cannot be null");
        }
        if (this.status != OrderStatus.PENDING) {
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

        boolean shouldSetHold = false;
        if (libraryItem instanceof BookItem) {
            BookItem bookItem = (BookItem) libraryItem;
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                shouldSetHold = true;
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) libraryItem;
            if (digitalItem.getOption() == DigitalItemOption.DISC) {
                shouldSetHold = true;
            }
        }

        if (shouldSetHold) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * Resets the library item's status to AVAILABLE if applicable.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is not pending.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }

        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            itemLine.setOrder(null);
            LibraryItem libItem = itemLine.getLibraryItem();
            if (libItem.getStatus() == LibraryItemStatus.HOLD) {
                boolean shouldReset = false;
                if (libItem instanceof BookItem) {
                    BookItem bookItem = (BookItem) libItem;
                    if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                        shouldReset = true;
                    }
                } else if (libItem instanceof DigitalItem) {
                    DigitalItem digitalItem = (DigitalItem) libItem;
                    if (digitalItem.getOption() == DigitalItemOption.DISC) {
                        shouldReset = true;
                    }
                }

                if (shouldReset) {
                    libItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }

        return itemLines.size();
    }

    /**
     * Marks the order as completed and updates the status of relevant library items to LOAN.
     * Affects print format books and disc digital items that were on HOLD.
     */
    public void handleOrder() {
        this.setStatus(OrderStatus.COMPLETED);
        for (ItemLine itemLine : itemLines) {
            LibraryItem libItem = itemLine.getLibraryItem();
            if (libItem.getStatus() == LibraryItemStatus.HOLD) {
                if (libItem instanceof BookItem) {
                    BookItem bookItem = (BookItem) libItem;
                    if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                        libItem.setStatus(LibraryItemStatus.LOAN);
                    }
                } else if (libItem instanceof DigitalItem) {
                    DigitalItem digitalItem = (DigitalItem) libItem;
                    if (digitalItem.getOption() == DigitalItemOption.DISC) {
                        libItem.setStatus(LibraryItemStatus.LOAN);
                    }
                }
            }
        }
    }

    /**
     * Counts the instances of print format book items in this completed order.
     * @return The total count of print book items, or 0 if the order is not completed.
     */
    public int countPrintBookItemAppears() {
        if (this.status != OrderStatus.COMPLETED) {
            return 0;
        }

        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libItem = itemLine.getLibraryItem();
            if (libItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libItem;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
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
2025-06-27 12:32:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
