import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the Online Library System (OLS).
 */
 class OnlineLibrarySystem {
    private List<Order> orders;

    public OnlineLibrarySystem() {
        this.orders = new ArrayList<>();
    }

    /**
     * Adds a new item line to an order.
     * @param order The order to which the item line will be added.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(Order order, ItemLine itemLine) {
        if (order.getStatus() != OrderStatus.PENDING) {
            return false;
        }

        if (order.getItemLines().stream()
                .anyMatch(line -> line.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }

        if (itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        order.addItemLine(itemLine);
        updateLibraryItemStatus(itemLine.getLibraryItem());

        return true;
    }

    /**
     * Removes an item line from an existing order in Pending status.
     * @param order The order from which the item line will be removed.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines in the order, or -1 if failed.
     */
    public int removeItemLine(Order order, ItemLine itemLine) {
        if (order.getStatus() != OrderStatus.PENDING) {
            return -1;
        }

        if (order.removeItemLine(itemLine)) {
            updateLibraryItemStatus(itemLine.getLibraryItem());
            return order.getItemLines().size();
        }

        return -1;
    }

    /**
     * Handles an existing order by updating its status to "completed".
     * @param order The order to handle.
     */
    public void handleOrder(Order order) {
        order.setStatus(OrderStatus.COMPLETED);
        order.getItemLines().forEach(line -> {
            if (line.getLibraryItem().getStatus() == LibraryItemStatus.HOLD) {
                updateLibraryItemStatus(line.getLibraryItem());
            }
        });
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param audioItem The Audio digital item.
     * @return total download count.
     */
    public int calculateTotalDownloads(AudioItem audioItem) {
        return orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .flatMapToInt(order -> order.getItemLines().stream()
                        .filter(line -> line.getLibraryItem().equals(audioItem))
                        .mapToInt(line -> line.getQuantity())
                ).sum();
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return the total order count.
     */
    public int countPrintBookItemAppears() {
        return (int) orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .flatMapToInt(order -> order.getItemLines().stream()
                        .filter(line -> line.getLibraryItem() instanceof BookItem &&
                                ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                        .mapToInt(line -> 1)
                ).sum();
    }

    /**
     * Updates the status of a library item based on its type and current status.
     * @param libraryItem The library item to update.
     */
    private void updateLibraryItemStatus(LibraryItem libraryItem) {
        if (libraryItem instanceof BookItem) {
            BookItem bookItem = (BookItem) libraryItem;
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            } else {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) libraryItem;
            if (digitalItem.getType() == DigitalItemType.DISC) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            } else {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        }
    }

    // Getters and setters for orders
    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

/**
 * Represents an order in the Online Library System.
 */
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

    public boolean addItemLine(ItemLine itemLine) {
        return itemLines.add(itemLine);
    }

    public int removeItemLine(ItemLine itemLine) {
        return itemLines.remove(itemLine) ? itemLines.size() : -1;
    }

    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Getters and setters for status
    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

/**
 * Represents an item line in an order.
 */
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

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item.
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
 * Represents a digital item.
 */
abstract class DigitalItem extends LibraryItem {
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

    public int calculateTotalDownloads() {
        return 0; // Placeholder implementation
    }
}

/**
 * Represents an audio digital item.
 */
class AudioItem extends DigitalItem {
    @Override
    public int calculateTotalDownloads() {
        return 0; // Placeholder implementation
    }
}

/**
 * Represents a video digital item.
 */
class VideoItem extends DigitalItem {
    @Override
    public int calculateTotalDownloads() {
        return 0; // Placeholder implementation
    }
}

/**
 * Enumerates the types of book items.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Enumerates the options for digital items.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enumerates the types of digital items.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Enumerates the statuses of orders.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Enumerates the statuses of library items.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}
/*=== COMPILE LOG ===
2025-06-28 21:00:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:169: 错误: 已在类 Order中定义了方法 getStatus()
    public OrderStatus getStatus() {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:173: 错误: 已在类 Order中定义了方法 setStatus(OrderStatus)
    public void setStatus(OrderStatus status) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:51: 错误: 不兼容的类型: int无法转换为boolean
        if (order.removeItemLine(itemLine)) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:114: 错误: 找不到符号
            if (digitalItem.getType() == DigitalItemType.DISC) {
                                                        ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
4 个错误
=== END COMPILE LOG ===*/
