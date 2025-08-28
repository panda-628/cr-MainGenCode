import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the status of an order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Enum representing the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Enum representing the type of a book item.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Enum representing the type of a digital item.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Enum representing the option of a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Abstract class representing a library item.
 */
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

    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
        }
    }

    public void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
    }
}

/**
 * Class representing a book item.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Class representing a digital item.
 */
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
     * Calculate the total downloads for this audio digital item.
     * @return Total download count for this item.
     */
    public int calculateTotalDownloads() {
        int totalDownloads = 0;
        for (ItemLine itemLine : getItemLines()) {
            if (itemLine.getOrder().getStatus() == OrderStatus.COMPLETED &&
                this.getType() == DigitalItemType.AUDIO &&
                this.getOption() == DigitalItemOption.DOWNLOADABLE) {
                totalDownloads += itemLine.getQuantity();
            }
        }
        return totalDownloads;
    }
}

/**
 * Class representing an item line in an order.
 */
class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;
    private Order order;

    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
        this.libraryItem.addItemLine(this);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

/**
 * Class representing an order.
 */
class Order {
    private OrderStatus status = OrderStatus.PENDING;
    private List<ItemLine> itemLines = new ArrayList<>();

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem() == libraryItem) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        libraryItem.setStatus(LibraryItemStatus.HOLD);

        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        } else {
            libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
                 (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC))) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            libraryItem.removeItemLine(itemLine);
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handle the order by completing it.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) ||
                (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC)) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Count the number of print-format book items in the order.
     * @return The count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Utility class for additional computations.
 */
 class LibrarySystemUtils {

    /**
     * Calculate the total downloads for a specific audio digital item.
     * @param digitalItem The digital item to calculate downloads for.
     * @return Total download count for the item.
     */
    public static int calculateTotalDownloadsForAudioItem(DigitalItem digitalItem) {
        if (digitalItem.getType() != DigitalItemType.AUDIO || digitalItem.getOption() != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }
        return digitalItem.calculateTotalDownloads();
    }

    /**
     * Count all completed orders that include print-format book items.
     * @param orders List of all orders.
     * @return Total count of completed orders with print-format book items.
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED && order.countPrintBookItemAppears() > 0) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:28:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
