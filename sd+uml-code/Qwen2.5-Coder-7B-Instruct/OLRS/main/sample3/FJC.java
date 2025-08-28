import java.util.ArrayList;
import java.util.List;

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

    /**
     * Get the list of item lines in this order.
     * @return The list of item lines.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Add a new item line to this order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (itemLines.stream().anyMatch(line -> line.getLibraryItem() == itemLine.getLibraryItem())) {
            return false;
        }
        itemLines.add(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DOWNLOADABLE) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Remove an item line from this order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines if successful, -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }
        itemLines.remove(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
            libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
        }
        return itemLines.size();
    }

    /**
     * Handle this order by setting its status to completed.
     * Also, modify the library item’s status from hold to loan if applicable.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Get the status of this order.
     * @return The order status.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Set the status of this order.
     * @param status The new order status.
     */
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

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Get the quantity of this item line.
     * @return The quantity.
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
     * Get the library item associated with this item line.
     * @return The library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Set the library item associated with this item line.
     * @param libraryItem The new library item.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Represents a library item in the Online Library System.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
    }

    /**
     * Get the status of this library item.
     * @return The library item status.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Set the status of this library item.
     * @param status The new library item status.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item in the Online Library System.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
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

/**
 * Represents a digital item in the Online Library System.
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
     * Calculate the total downloads for this digital item.
     * @return The total download count.
     */
    public int calculateTotalDownloads() {
        // Implement logic to calculate total downloads
        return 0;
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
2025-06-28 21:00:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:8: 错误: 找不到符号
    private OrderStatus status;
            ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:81: 错误: 找不到符号
    public OrderStatus getStatus() {
           ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:89: 错误: 找不到符号
    public void setStatus(OrderStatus status) {
                          ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:143: 错误: 找不到符号
    private LibraryItemStatus status;
            ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:153: 错误: 找不到符号
    public LibraryItemStatus getStatus() {
           ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:161: 错误: 找不到符号
    public void setStatus(LibraryItemStatus status) {
                          ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:12: 错误: 找不到符号
        this.status = OrderStatus.PENDING;
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:30: 错误: 找不到符号
        if (status != OrderStatus.PENDING) {
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:39: 错误: 找不到符号
            libraryItem.setStatus(LibraryItemStatus.HOLD);
                                  ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:41: 错误: 找不到符号
            libraryItem.setStatus(LibraryItemStatus.HOLD);
                                  ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:52: 错误: 找不到符号
        if (status == OrderStatus.COMPLETED) {
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:57: 错误: 找不到符号
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                                       ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:58: 错误: 找不到符号
            libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                                  ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:68: 错误: 找不到符号
        this.status = OrderStatus.COMPLETED;
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:71: 错误: 找不到符号
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                                           ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:72: 错误: 找不到符号
                libraryItem.setStatus(LibraryItemStatus.LOAN);
                                      ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:146: 错误: 找不到符号
        this.status = LibraryItemStatus.AVAILABLE;
                      ^
  符号:   变量 LibraryItemStatus
  位置: 类 LibraryItem
17 个错误
=== END COMPILE LOG ===*/
