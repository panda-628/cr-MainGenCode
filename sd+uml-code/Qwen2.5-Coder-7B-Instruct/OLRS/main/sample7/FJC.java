import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system.
 */
 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds a new item line to the order if it meets the conditions.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (itemLines.stream().anyMatch(il -> il.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        if (itemLine.getLibraryItem().getStatus() == LibraryItemStatus.HOLD) {
            return false;
        }
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DOWNLOADABLE) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }
        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order if it meets the conditions.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines in the order, -1 if failed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DOWNLOADABLE) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
        itemLines.remove(itemLine);
        return itemLines.size();
    }

    /**
     * Handles an existing order, marking it as completed and updating library item status.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DOWNLOADABLE) {
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts the number of print-format book items in completed orders.
     * @return the total count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT && status == OrderStatus.COMPLETED) {
                    count++;
                }
            }
        }
        return count;
    }

    // Getters and Setters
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

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    // Getters and Setters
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

    // Getters and Setters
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

    // Getters and Setters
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
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Calculates the total downloads for a specific audio digital item.
     * @return the total download count.
     */
    public int calculateTotalDownloads() {
        return 0; // Placeholder implementation
    }

    // Getters and Setters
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

/**
 * Enum for book item types.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Enum for digital item options.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Enum for digital item types.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Enum for order statuses.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}
/*=== COMPILE LOG ===
2025-06-28 21:00:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:134: 错误: 找不到符号
    private LibraryItemStatus status;
            ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:137: 错误: 找不到符号
    public LibraryItemStatus getStatus() {
           ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:141: 错误: 找不到符号
    public void setStatus(LibraryItemStatus status) {
                          ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:23: 错误: 找不到符号
        if (itemLine.getLibraryItem().getStatus() == LibraryItemStatus.HOLD) {
                                                     ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:27: 错误: 找不到符号
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
                                                ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:29: 错误: 找不到符号
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
                                                ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:45: 错误: 找不到符号
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                                       ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:47: 错误: 找不到符号
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                                      ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:49: 错误: 找不到符号
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                                      ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:63: 错误: 找不到符号
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                                           ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:65: 错误: 找不到符号
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                                          ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:67: 错误: 找不到符号
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                                          ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
12 个错误
=== END COMPILE LOG ===*/
