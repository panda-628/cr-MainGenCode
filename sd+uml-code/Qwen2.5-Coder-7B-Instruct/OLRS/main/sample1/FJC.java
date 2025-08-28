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

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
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
     * Calculates the total downloads for a specific audio digital item.
     * @return The total download count or 0 if no downloads.
     */
    public int calculateTotalDownloads() {
        // Implementation logic here
        return 0;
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

class Order {
    private OrderStatus status = OrderStatus.PENDING;
    private List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds a new item line to the order if it meets the validation criteria.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || itemLines.stream().anyMatch(line -> line.getLibraryItem() == itemLine.getLibraryItem())) {
            return false;
        }

        LibraryItem item = itemLine.getLibraryItem();
        if (item instanceof BookItem) {
            if (((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            if (((DigitalItem) item).getType() == DigitalItemType.AUDIO && ((DigitalItem) item).getOption() == DigitalItemOption.DOWNLOADABLE) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        }

        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order if it meets the validation criteria.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if failed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }

        itemLines.remove(itemLine);
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() == LibraryItemStatus.HOLD) {
            if (item instanceof BookItem) {
                if (((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            } else if (item instanceof DigitalItem) {
                if (((DigitalItem) item).getType() == DigitalItemType.AUDIO && ((DigitalItem) item).getOption() == DigitalItemOption.DOWNLOADABLE) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }

        return itemLines.size();
    }

    /**
     * Handles the order by updating its status to completed and adjusting the library item's status.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;

        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem) {
                if (((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            } else if (item instanceof DigitalItem) {
                if (((DigitalItem) item).getType() == DigitalItemType.AUDIO && ((DigitalItem) item).getOption() == DigitalItemOption.DOWNLOADABLE) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts how many times print format book items appear in the order.
     * @return The count of print format book items.
     */
    public int countPrintBookItemAppears() {
        return (int) itemLines.stream()
                .filter(line -> line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                .count();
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
}
/*=== COMPILE LOG ===
2025-06-28 21:21:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
