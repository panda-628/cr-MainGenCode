import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system.
 */
 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Adds an item line to the order if the order is pending and the library item is available.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        if (itemLines.stream().anyMatch(line -> line.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        itemLines.add(itemLine);
        itemLine.getLibraryItem().updateStatus(itemLine.getLibraryItem());
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * @param itemLine The item line to remove.
     * @return updated count of item lines in the order or -1 if order is completed.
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
     * Handles an existing order by marking it as completed and updating the library item status.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Counts the number of print-format book items in the order.
     * @return total order count.
     */
    public int countPrintBookItemAppears() {
        return (int) itemLines.stream()
                .filter(line -> line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                .count();
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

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

/**
 * Represents a library item with a status.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }

    public abstract void updateStatus();
}

/**
 * Represents a book item with a type.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItem(BookItemType type, LibraryItemStatus status) {
        super(status);
        this.type = type;
    }

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }

    @Override
    public void updateStatus() {
        if (status == LibraryItemStatus.HOLD && (type == BookItemType.PRINT_FORMAT || type == BookItemType.DISC)) {
            status = LibraryItemStatus.LOAN;
        }
    }
}

/**
 * Represents a digital item with an option and type.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public DigitalItem(DigitalItemOption option, DigitalItemType type, LibraryItemStatus status) {
        super(status);
        this.option = option;
        this.type = type;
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

    public int calculateTotalDownloads() {
        return itemLines.stream()
                .filter(line -> line.getLibraryItem() instanceof DigitalItem && ((DigitalItem) line.getLibraryItem()).getType() == DigitalItemType.AUDIO && ((DigitalItem) line.getLibraryItem()).getOption() == DigitalItemOption.DOWNLOADABLE)
                .mapToInt(line -> line.getQuantity())
                .sum();
    }

    @Override
    public void updateStatus() {
        if (status == LibraryItemStatus.HOLD && (type == DigitalItemType.AUDIO || type == DigitalItemType.VIDEO)) {
            status = LibraryItemStatus.LOAN;
        }
    }
}

/**
 * Represents the status of an order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Represents the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Represents the type of a book item.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Represents the option of a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Represents the type of a digital item.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}
/*=== COMPILE LOG ===
2025-06-28 21:00:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:29: 错误: 无法将类 LibraryItem中的方法 updateStatus应用到给定类型;
        itemLine.getLibraryItem().updateStatus(itemLine.getLibraryItem());
                                 ^
  需要: 没有参数
  找到:    LibraryItem
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:161: 错误: status 在 LibraryItem 中是 private 访问控制
        if (status == LibraryItemStatus.HOLD && (type == BookItemType.PRINT_FORMAT || type == BookItemType.DISC)) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:161: 错误: 找不到符号
        if (status == LibraryItemStatus.HOLD && (type == BookItemType.PRINT_FORMAT || type == BookItemType.DISC)) {
                                                                                                          ^
  符号:   变量 DISC
  位置: 类 BookItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:162: 错误: status 在 LibraryItem 中是 private 访问控制
            status = LibraryItemStatus.LOAN;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:197: 错误: 找不到符号
        return itemLines.stream()
               ^
  符号:   变量 itemLines
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:205: 错误: status 在 LibraryItem 中是 private 访问控制
        if (status == LibraryItemStatus.HOLD && (type == DigitalItemType.AUDIO || type == DigitalItemType.VIDEO)) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:206: 错误: status 在 LibraryItem 中是 private 访问控制
            status = LibraryItemStatus.LOAN;
            ^
7 个错误
=== END COMPILE LOG ===*/
