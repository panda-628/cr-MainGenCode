import java.util.ArrayList;
import java.util.List;

// Enum for Order Status
enum OrderStatus {
    PENDING,
    COMPLETED
}

// Class representing an Order
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false; // Cannot add item line if order is not pending
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false; // Library item must be available
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == libraryItem) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT
                || libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
            libraryItem.setStatus(LibraryItemStatus.HOLD); // Change status to HOLD
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines in the order or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1; // Cannot remove item line if order is completed
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE); // Reset status to AVAILABLE
            }
            return itemLines.size(); // Return updated count
        }
        return itemLines.size(); // Item line not found, return current count
    }

    /**
     * Handle the order, updating its status and library item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT
                    || libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.LOAN); // Change status to LOAN
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

// Class representing an Item Line
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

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

// Enum for Library Item Status
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

// Abstract class for Library Items
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

// Enum for Book Item Type
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

// Class representing a Book Item
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItem(BookItemType type) {
        this.type = type;
        setStatus(LibraryItemStatus.AVAILABLE); // Default status
    }

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

// Enum for Digital Item Option
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

// Enum for Digital Item Type
enum DigitalItemType {
    AUDIO,
    VIDEO
}

// Class representing a Digital Item
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
        this.option = option;
        this.type = type;
        setStatus(LibraryItemStatus.AVAILABLE); // Default status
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

    /**
     * Calculate the total downloads for this digital item.
     * @return total download count.
     */
    public int calculateTotalDownloads(List<Order> orders) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item == this && this.getOption() == DigitalItemOption.DOWNLOADABLE) {
                        totalDownloads += itemLine.getQuantity(); // Count downloads based on quantity
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:26:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
