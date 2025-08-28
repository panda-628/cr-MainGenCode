package olssystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system.
 */
 class Order {
    private final OrderStatus status;
    private final List<ItemLine> itemLines;

    public Order(OrderStatus status, List<ItemLine> itemLines) {
        this.status = status;
        this.itemLines = itemLines;
    }

    /**
     * Gets the list of item lines in the order.
     * @return The list of item lines.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Sets the status of the order.
     * @param newStatus The new status of the order.
     */
    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    /**
     * Adds an item line to the order.
     * @param itemLine The item line to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!isPending()) {
            return false;
        }

        if (itemLine.getItemLine()) {
            return false;
        }

        if (!getItemLine(itemLine).getItem().getStatus().isAvailable()) {
            return false;
        }

        List<ItemLine> existingLines = getItemLines();
        for (ItemLine existing : existingLines) {
            if (existing == itemLine) {
                return false;
            }
        }

        add(itemLine);
        if (getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
            setItemLine(itemLine, new LibraryItem(getItemLine(itemLine).getItem().getId(), HOLD));
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!isPending()) {
            return -1;
        }

        List<ItemLine> newItemLines = new ArrayList<>();
        for (ItemLine existing : getItemLines()) {
            if (existing != itemLine) {
                newItemLines.add(existing);
            }
        }

        if (!getItemLine(itemLine).getItem().getStatus().isAvailable() ||
                !getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) &&
                !getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
            return -1;
        }

        replaceItemLines(newItemLines);
        return newItemLines.size();
    }

    /**
     * Handles an existing order by completing it and modifying the library item status.
     */
    public void handleOrder() {
        if (!getStatus().isPending()) {
            return;
        }

        setStatus(OrderStatus.COMPLETED);

        if (getItemLine().getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                getItemLine().getItem().getType().equals(DigitalItemType.DISC)) {
            setItemLine(new LibraryItem(itemLine.getItemLine().getItem().getId(), LOAN));
        }
    }

    /**
     * Gets the status of the order.
     * @return The status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }
}

/**
 * Represents an item line associated with an order.
 */
 class ItemLine {
    private final Integer quantity;
    private final LibraryItem libraryItem;

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Gets the quantity of the item line.
     * @return The quantity.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item line.
     * @param quantity The new quantity.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the associated library item.
     * @return The library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Sets the associated library item.
     * @param libraryItem The new library item.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemLine)) return false;
        return quantity == ((ItemLine) o).getQuantity() &&
               this.libraryItem == ((ItemLine) o).libraryItem;
    }

    public int hashCode() {
        return quantity * 31 + ((ItemLine) this).libraryItem.hashCode();
    }
}

/**
 * Represents a library item.
 */
public abstract class LibraryItem {
    private final LibraryItemStatus status;

    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    /**
     * Gets the status of the library item.
     * @return The status.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the library item.
     * @param newStatus The new status.
     */
    public void setStatus(LibraryItemStatus newStatus) {
        this.status = newStatus;
    }
}

/**
 * Represents a book item.
 */
 class BookItem extends LibraryItem {
    private final BookItemType type;

    public BookItem(BookItemType type) {
        super();
        this.type = type;
    }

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
    private final DigitalItemOption option;
    private final DigitalItemType type;

    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
        super();
        this.option = option;
        this.type = type;
    }

    public Integer calculateTotalDownloads() {
        int total = 0;
        for (Order order : getOrderList()) {
            if (order.getStatus().isCompleted() &&
                    order.getItemLines().stream().anyMatch(itemLine -> 
                            itemLine.getLibraryItem().getOption() == option &&
                            itemLine.getLibraryItem().getType() == type)) {
                    total++;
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

 class Order {
    private final List<ItemLine> itemLines;

    public Order(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public void addItemLine(ItemLine itemLine) {
        if (getItemLine(itemLine).getItem().getStatus().isAvailable()) {
            List<ItemLine> existingLines = getItemLines();
            if (existingLines.contains(itemLine)) {
                return;
            }
            add(itemLine);
            if (getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                    getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
                setItemLine(new LibraryItem(itemLine.getItemLine().getItem().getId(), HOLD));
            }
        }
        return;
    }

    public int removeItemLine(ItemLine itemLine) {
        List<ItemLine> newLines = new ArrayList<>();
        for (ItemLine line : getItemLines()) {
            if (line != itemLine) {
                newLines.add(line);
            }
        }
        if (!getItemLine(itemLine).getItem().isAvailable() ||
                getItemLine(itemLine).getItem().getType() != BookItemType.PRINT_FORMAT &&
                getItemLine(itemLine).getItem().getType() != DigitalItemType.DISC) {
            return -1;
        }
        replaceItemLines(newLines);
        return newLines.size();
    }

    public void handleOrder() {
        setStatus(OrderStatus.COMPLETED);
        if (getItemLine().getItem().getType() == BookItemType.PRINT_FORMAT ||
                getItemLine().getItem().getType() == DigitalItemType.DISC) {
            setStatus(LibraryItemStatus.HOLD);
        }
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:179: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:266: 错误: 类重复: olssystem.Order
 class Order {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:10: 错误: 找不到符号
    private final OrderStatus status;
                  ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:13: 错误: 找不到符号
    public Order(OrderStatus status, List<ItemLine> itemLines) {
                 ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:30: 错误: 找不到符号
    public void setStatus(OrderStatus newStatus) {
                          ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:115: 错误: 找不到符号
    public OrderStatus getStatus() {
           ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:180: 错误: 找不到符号
    private final LibraryItemStatus status;
                  ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:182: 错误: 找不到符号
    public LibraryItem(LibraryItemStatus status) {
                       ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:190: 错误: 找不到符号
    public LibraryItemStatus getStatus() {
           ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:198: 错误: 找不到符号
    public void setStatus(LibraryItemStatus newStatus) {
                          ^
  符号:   类 LibraryItemStatus
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:207: 错误: 找不到符号
    private final BookItemType type;
                  ^
  符号:   类 BookItemType
  位置: 类 BookItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:209: 错误: 找不到符号
    public BookItem(BookItemType type) {
                    ^
  符号:   类 BookItemType
  位置: 类 BookItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:214: 错误: 找不到符号
    public BookItemType getType() {
           ^
  符号:   类 BookItemType
  位置: 类 BookItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:218: 错误: 找不到符号
    public void setType(BookItemType type) {
                        ^
  符号:   类 BookItemType
  位置: 类 BookItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:227: 错误: 找不到符号
    private final DigitalItemOption option;
                  ^
  符号:   类 DigitalItemOption
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:228: 错误: 找不到符号
    private final DigitalItemType type;
                  ^
  符号:   类 DigitalItemType
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:230: 错误: 找不到符号
    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
                       ^
  符号:   类 DigitalItemOption
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:230: 错误: 找不到符号
    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
                                                 ^
  符号:   类 DigitalItemType
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:249: 错误: 找不到符号
    public DigitalItemOption getOption() {
           ^
  符号:   类 DigitalItemOption
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:253: 错误: 找不到符号
    public void setOption(DigitalItemOption option) {
                          ^
  符号:   类 DigitalItemOption
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:257: 错误: 找不到符号
    public DigitalItemType getType() {
           ^
  符号:   类 DigitalItemType
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:261: 错误: 找不到符号
    public void setType(DigitalItemType type) {
                        ^
  符号:   类 DigitalItemType
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:31: 错误: 无法为 final 变量 status 分配值
        this.status = newStatus;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:40: 错误: 找不到符号
        if (!isPending()) {
             ^
  符号:   方法 isPending()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:44: 错误: 找不到符号
        if (itemLine.getItemLine()) {
                    ^
  符号:   方法 getItemLine()
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:48: 错误: 找不到符号
        if (!getItemLine(itemLine).getItem().getStatus().isAvailable()) {
             ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:59: 错误: 找不到符号
        add(itemLine);
        ^
  符号:   方法 add(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:60: 错误: 找不到符号
        if (getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                                                             ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:60: 错误: 找不到符号
        if (getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
            ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:61: 错误: 找不到符号
                getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
                                                                 ^
  符号:   变量 DigitalItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:61: 错误: 找不到符号
                getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
                ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:62: 错误: 找不到符号
            setItemLine(itemLine, new LibraryItem(getItemLine(itemLine).getItem().getId(), HOLD));
                                                                                           ^
  符号:   变量 HOLD
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:62: 错误: LibraryItem是抽象的; 无法实例化
            setItemLine(itemLine, new LibraryItem(getItemLine(itemLine).getItem().getId(), HOLD));
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:74: 错误: 找不到符号
        if (!isPending()) {
             ^
  符号:   方法 isPending()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:85: 错误: 找不到符号
        if (!getItemLine(itemLine).getItem().getStatus().isAvailable() ||
             ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:86: 错误: 找不到符号
                !getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) &&
                                                                  ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:86: 错误: 找不到符号
                !getItemLine(itemLine).getItem().getType().equals(BookItemType.PRINT_FORMAT) &&
                 ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:87: 错误: 找不到符号
                !getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
                                                                  ^
  符号:   变量 DigitalItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:87: 错误: 找不到符号
                !getItemLine(itemLine).getItem().getType().equals(DigitalItemType.DISC)) {
                 ^
  符号:   方法 getItemLine(ItemLine)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:91: 错误: 找不到符号
        replaceItemLines(newItemLines);
        ^
  符号:   方法 replaceItemLines(List<ItemLine>)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:103: 错误: 找不到符号
        setStatus(OrderStatus.COMPLETED);
                  ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:105: 错误: 找不到符号
        if (getItemLine().getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                                                     ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:105: 错误: 找不到符号
        if (getItemLine().getItem().getType().equals(BookItemType.PRINT_FORMAT) ||
            ^
  符号:   方法 getItemLine()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:106: 错误: 找不到符号
                getItemLine().getItem().getType().equals(DigitalItemType.DISC)) {
                                                         ^
  符号:   变量 DigitalItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:106: 错误: 找不到符号
                getItemLine().getItem().getType().equals(DigitalItemType.DISC)) {
                ^
  符号:   方法 getItemLine()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:107: 错误: 找不到符号
            setItemLine(new LibraryItem(itemLine.getItemLine().getItem().getId(), LOAN));
                                                                                  ^
  符号:   变量 LOAN
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:107: 错误: LibraryItem是抽象的; 无法实例化
            setItemLine(new LibraryItem(itemLine.getItemLine().getItem().getId(), LOAN));
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:145: 错误: 无法为 final 变量 quantity 分配值
        this.quantity = quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:161: 错误: 无法为 final 变量 libraryItem 分配值
        this.libraryItem = libraryItem;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:199: 错误: 无法为 final 变量 status 分配值
        this.status = newStatus;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:210: 错误: 无法将类 LibraryItem中的构造器 LibraryItem应用到给定类型;
        super();
        ^
  需要: LibraryItemStatus
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:219: 错误: 无法为 final 变量 type 分配值
        this.type = type;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:231: 错误: 无法将类 LibraryItem中的构造器 LibraryItem应用到给定类型;
        super();
        ^
  需要: LibraryItemStatus
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:238: 错误: 找不到符号
        for (Order order : getOrderList()) {
                           ^
  符号:   方法 getOrderList()
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:241: 错误: 找不到符号
                            itemLine.getLibraryItem().getOption() == option &&
                                                     ^
  符号:   方法 getOption()
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:242: 错误: 找不到符号
                            itemLine.getLibraryItem().getType() == type)) {
                                                     ^
  符号:   方法 getType()
  位置: 类 LibraryItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:254: 错误: 无法为 final 变量 option 分配值
        this.option = option;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample3\src\FJC.java:262: 错误: 无法为 final 变量 type 分配值
        this.type = type;
            ^
58 个错误
=== END COMPILE LOG ===*/
