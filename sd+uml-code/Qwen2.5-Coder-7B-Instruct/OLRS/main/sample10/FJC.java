import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system.
 */
 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Constructor for Order.
     */
    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Get the list of item lines in this order.
     * @return List of ItemLine
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to this order.
     * @param itemLine The item line to be added.
     * @return true if the item line is successfully added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        if (itemLines.stream().anyMatch(line -> line.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        itemLines.add(itemLine);
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT ||
            itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Remove an item line from this order.
     * @param itemLine The item line to be removed.
     * @return The updated count of item lines in the order, or -1 if the order is already completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1;
        }
        itemLines.remove(itemLine);
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT ||
            itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
        }
        return itemLines.size();
    }

    /**
     * Handle this order by marking it as completed.
     * @return void
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT ||
                itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Get the status of this order.
     * @return OrderStatus
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Set the status of this order.
     * @param status The new status.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Count the number of print-format book items in the order.
     * @return The count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        return (int) itemLines.stream().filter(line -> line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT).count();
    }
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    /**
     * Constructor for ItemLine.
     * @param quantity The quantity of the item line.
     * @param libraryItem The library item in the item line.
     */
    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Get the quantity of this item line.
     * @return Integer
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Set the quantity of this item line.
     * @param quantity The new quantity.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Get the library item in this item line.
     * @return LibraryItem
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Set the library item in this item line.
     * @param libraryItem The new library item.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    /**
     * Constructor for LibraryItem.
     * @param status The initial status of the library item.
     */
    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    /**
     * Get the status of this library item.
     * @return LibraryItemStatus
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Set the status of this library item.
     * @param status The new status.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

class BookItem extends LibraryItem {
    private BookItemType type;

    /**
     * Constructor for BookItem.
     * @param status The initial status of the book item.
     * @param type The type of the book item.
     */
    public BookItem(LibraryItemStatus status, BookItemType type) {
        super(status);
        this.type = type;
    }

    /**
     * Get the type of this book item.
     * @return BookItemType
     */
    public BookItemType getType() {
        return type;
    }

    /**
     * Set the type of this book item.
     * @param type The new type.
     */
    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Represents a digital item.
 */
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
     * Constructor for DigitalItem.
     * @param status The initial status of the digital item.
     * @param option The option of the digital item.
     * @param type The type of the digital item.
     */
    public DigitalItem(LibraryItemStatus status, DigitalItemOption option, DigitalItemType type) {
        super(status);
        this.option = option;
        this.type = type;
    }

    /**
     * Calculate the total downloads for this digital item.
     * @return Integer
     */
    public int calculateTotalDownloads() {
        // Assuming a method to fetch completed orders and count downloads
        return 0; // Placeholder
    }

    /**
     * Get the option of this digital item.
     * @return DigitalItemOption
     */
    public DigitalItemOption getOption() {
        return option;
    }

    /**
     * Set the option of this digital item.
     * @param option The new option.
     */
    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    /**
     * Get the type of this digital item.
     * @return DigitalItemType
     */
    public DigitalItemType getType() {
        return type;
    }

    /**
     * Set the type of this digital item.
     * @param type The new type.
     */
    public void setType(DigitalItemType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:8: 错误: 找不到符号
    private OrderStatus status;
            ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:82: 错误: 找不到符号
    public OrderStatus getStatus() {
           ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:90: 错误: 找不到符号
    public void setStatus(OrderStatus status) {
                          ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:157: 错误: 找不到符号
    private LibraryItemStatus status;
            ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:163: 错误: 找不到符号
    public LibraryItem(LibraryItemStatus status) {
                       ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:171: 错误: 找不到符号
    public LibraryItemStatus getStatus() {
           ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:179: 错误: 找不到符号
    public void setStatus(LibraryItemStatus status) {
                          ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:200: 错误: 找不到符号
    public BookItem(LibraryItemStatus status, BookItemType type) {
                    ^
  符号:   类 LibraryItemStatus
  位置: 类 BookItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:245: 错误: 找不到符号
    public DigitalItem(LibraryItemStatus status, DigitalItemOption option, DigitalItemType type) {
                       ^
  符号:   类 LibraryItemStatus
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:15: 错误: 找不到符号
        this.status = OrderStatus.PENDING;
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:33: 错误: 找不到符号
        if (this.status != OrderStatus.PENDING) {
                           ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:41: 错误: 找不到符号
            itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
                                                                                                                                      ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:42: 错误: 找不到符号
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
                                                ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:53: 错误: 找不到符号
        if (this.status == OrderStatus.COMPLETED) {
                           ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:58: 错误: 找不到符号
            itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
                                                                                                                                      ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:59: 错误: 找不到符号
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
                                                ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:69: 错误: 找不到符号
        this.status = OrderStatus.COMPLETED;
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:72: 错误: 找不到符号
                itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.DISC) {
                                                                                                                                          ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:73: 错误: 找不到符号
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
                                                    ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
19 个错误
=== END COMPILE LOG ===*/
