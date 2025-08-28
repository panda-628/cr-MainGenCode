package com.examplelibrary;

import java.util.ArrayList;
import java.util.List;

enum OrderStatus {
    PENDING,
    COMPLETED
}

 class Order {
    private final List<ItemLine> itemLines = new ArrayList<>();
    private final OrderStatus status;
    private final String orderId;

    public Order(String id, OrderStatus status) {
        this.orderId = id;
        this.status = status;
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add
     * @param orderId The order's ID
     * @return true if added, false if failed
     */
    public boolean addItemLine(String orderId, ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (getItemLines().contains(itemLine)) {
            return false;
        }
        try {
            if (!isAvailable(itemLine.libraryItem)) {
                return false;
            }
            if (isPrintFormatOrDiscDigital(itemLine.libraryItem)) {
                setStatus(HANDLING);
            } else {
                setStatus(AVAILABLE);
            }
            itemLines.add(itemLine);
            return true;
        } catch (Exception e) {
            System.out.println("Error adding item line: " + e.getMessage());
            return false;
        }
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove
     * @param orderId The order's ID
     * @return The previous count of item lines or -1 if failed
     */
    public int removeItemLine(String orderId, ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        if (!getItemLines().contains(itemLine)) {
            return -1;
        }
        try {
            itemLines.remove(itemLine);
            if (getItemLines().isEmpty()) {
                setStatus(AVAILABLE);
            }
            if (getItemLines().get(0).libraryItem.getStatus() == OrderStatus.HANDLING) {
                if (isPrintFormatOrDiscDigital(itemLines.get(0).libraryItem)) {
                    setStatus(AVAILABLE);
                }
            }
            return itemLines.size() + 1;
        } catch (Exception e) {
            System.out.println("Error removing item line: " + e.getMessage());
            return -1;
        }
    }

    /**
     * Handles an existing order by completing it.
     * @return void
     */
    public void handleOrder() {
        try {
            if (status != OrderStatus.PENDING) {
                return;
            }
            status = OrderStatus.COMPLETED;
            for (ItemLine itemLine : itemLines) {
                if (itemLine.libraryItem.getStatus() == OrderStatus.HANDLING) {
                    if (isPrintFormatOrDiscDigital(itemLine.libraryItem)) {
                        setStatus(AVAILABLE);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error handling order: " + e.getMessage());
        }
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param digitalItem The digital item to check
     * @return The total download count, or 0 if none
     */
    public int calculateTotalDownloads(DigitalItem digitalItem) {
        if (status != OrderStatus.COMPLETED) {
            return 0;
        }
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.libraryItem.getOption() == DigitalItemOption.DOWNLOADABLE &&
                    itemLine.libraryItem.getType() == DigitalItemType.AUDIO) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts completed orders that include print-format book items.
     * @return The total order count (0 if none)
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.itemLines) {
                    if (itemLine.libraryItem instanceof BookItem) {
                        BookItem book = (BookItem) itemLine.libraryItem;
                        if (book.getType() == BookItemType.PRINT_FORMAT) {
                            count++;
                            break;
                        }
                    }
                }
            }
        }
        return count;
    }

    /**
     * Checks if the order contains the given item line.
     * @param itemLine The item line to check
     * @return true if found, false otherwise
     */
    public boolean containsItemLine(ItemLine itemLine) {
        for (ItemLine itemLineInOrder : itemLines) {
            if (itemLineInOrder.libraryItem.equals(itemLine.libraryItem)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if an item is a print format or disc digital item.
     * @return true if applicable
     */
    private boolean isPrintFormatOrDiscDigitalLibraryItem(LibraryItem item) {
        return item.getType() == LibraryItemType.PRINT_FORMAT || item.getType() == LibraryItemType.DISC;
    }

    /**
     * Checks if an item is a print format or disc digital item.
     * @return true if applicable
     */
    private boolean isPrintFormatOrDiscDigital(LibraryItem item) {
        return item.getType() == BookItem.TYPE_PRINT_FORMAT || item.getType() == DigitalItem.TYPE_DISC;
    }
}

 enum BookItemType {
    EBOOK, PRINT_FORMAT
}

 enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

 enum DigitalItemType {
    AUDIO, VIDEO
}

 enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN, DISC
}

 class ItemLine {
    private final int quantity;
    private final Integer price;
    private final LibraryItem libraryItem;

    public ItemLine(int quantity, Integer price, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.price = price;
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    /**
     * Indicates available (not held)
     * @param status The item's status
     */
    public void setStatus(String status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:108: 错误: 找不到符号
    public int calculateTotalDownloads(DigitalItem digitalItem) {
                                       ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:162: 错误: 找不到符号
    private boolean isPrintFormatOrDiscDigitalLibraryItem(LibraryItem item) {
                                                          ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:170: 错误: 找不到符号
    private boolean isPrintFormatOrDiscDigital(LibraryItem item) {
                                               ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:194: 错误: 找不到符号
    private final LibraryItem libraryItem;
                  ^
  符号:   类 LibraryItem
  位置: 类 ItemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:196: 错误: 找不到符号
    public ItemLine(int quantity, Integer price, LibraryItem libraryItem) {
                                                 ^
  符号:   类 LibraryItem
  位置: 类 ItemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:218: 错误: 找不到符号
    public LibraryItem getLibraryItem() {
           ^
  符号:   类 LibraryItem
  位置: 类 ItemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:222: 错误: 找不到符号
    public void setLibraryItem(LibraryItem libraryItem) {
                               ^
  符号:   类 LibraryItem
  位置: 类 ItemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:31: 错误: 找不到符号
        if (getItemLines().contains(itemLine)) {
            ^
  符号:   方法 getItemLines()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:35: 错误: libraryItem 在 ItemLine 中是 private 访问控制
            if (!isAvailable(itemLine.libraryItem)) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:38: 错误: libraryItem 在 ItemLine 中是 private 访问控制
            if (isPrintFormatOrDiscDigital(itemLine.libraryItem)) {
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:39: 错误: 找不到符号
                setStatus(HANDLING);
                          ^
  符号:   变量 HANDLING
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:41: 错误: 找不到符号
                setStatus(AVAILABLE);
                          ^
  符号:   变量 AVAILABLE
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:61: 错误: 找不到符号
        if (!getItemLines().contains(itemLine)) {
             ^
  符号:   方法 getItemLines()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:66: 错误: 找不到符号
            if (getItemLines().isEmpty()) {
                ^
  符号:   方法 getItemLines()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:67: 错误: 找不到符号
                setStatus(AVAILABLE);
                          ^
  符号:   变量 AVAILABLE
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:69: 错误: 找不到符号
            if (getItemLines().get(0).libraryItem.getStatus() == OrderStatus.HANDLING) {
                ^
  符号:   方法 getItemLines()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:69: 错误: 找不到符号
            if (getItemLines().get(0).libraryItem.getStatus() == OrderStatus.HANDLING) {
                                                                            ^
  符号:   变量 HANDLING
  位置: 类 OrderStatus
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:70: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                if (isPrintFormatOrDiscDigital(itemLines.get(0).libraryItem)) {
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:71: 错误: 找不到符号
                    setStatus(AVAILABLE);
                              ^
  符号:   变量 AVAILABLE
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:90: 错误: 无法为 final 变量 status 分配值
            status = OrderStatus.COMPLETED;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:92: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                if (itemLine.libraryItem.getStatus() == OrderStatus.HANDLING) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:92: 错误: 找不到符号
                if (itemLine.libraryItem.getStatus() == OrderStatus.HANDLING) {
                                                                   ^
  符号:   变量 HANDLING
  位置: 类 OrderStatus
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:93: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                    if (isPrintFormatOrDiscDigital(itemLine.libraryItem)) {
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:94: 错误: 找不到符号
                        setStatus(AVAILABLE);
                                  ^
  符号:   变量 AVAILABLE
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:114: 错误: libraryItem 在 ItemLine 中是 private 访问控制
            if (itemLine.libraryItem.getOption() == DigitalItemOption.DOWNLOADABLE &&
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:115: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                    itemLine.libraryItem.getType() == DigitalItemType.AUDIO) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:128: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:129: 错误: 找不到符号
            if (order.getStatus() == OrderStatus.COMPLETED) {
                     ^
  符号:   方法 getStatus()
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:131: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                    if (itemLine.libraryItem instanceof BookItem) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:131: 错误: 找不到符号
                    if (itemLine.libraryItem instanceof BookItem) {
                                                        ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:132: 错误: 找不到符号
                        BookItem book = (BookItem) itemLine.libraryItem;
                        ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:132: 错误: 找不到符号
                        BookItem book = (BookItem) itemLine.libraryItem;
                                         ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:132: 错误: libraryItem 在 ItemLine 中是 private 访问控制
                        BookItem book = (BookItem) itemLine.libraryItem;
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:151: 错误: libraryItem 在 ItemLine 中是 private 访问控制
            if (itemLineInOrder.libraryItem.equals(itemLine.libraryItem)) {
                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:151: 错误: libraryItem 在 ItemLine 中是 private 访问控制
            if (itemLineInOrder.libraryItem.equals(itemLine.libraryItem)) {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:163: 错误: 找不到符号
        return item.getType() == LibraryItemType.PRINT_FORMAT || item.getType() == LibraryItemType.DISC;
                                 ^
  符号:   变量 LibraryItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:163: 错误: 找不到符号
        return item.getType() == LibraryItemType.PRINT_FORMAT || item.getType() == LibraryItemType.DISC;
                                                                                   ^
  符号:   变量 LibraryItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:171: 错误: 找不到符号
        return item.getType() == BookItem.TYPE_PRINT_FORMAT || item.getType() == DigitalItem.TYPE_DISC;
                                 ^
  符号:   变量 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:171: 错误: 找不到符号
        return item.getType() == BookItem.TYPE_PRINT_FORMAT || item.getType() == DigitalItem.TYPE_DISC;
                                                                                 ^
  符号:   变量 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:207: 错误: 无法为 final 变量 quantity 分配值
        this.quantity = quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:215: 错误: 无法为 final 变量 price 分配值
        this.price = price;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:223: 错误: 无法为 final 变量 libraryItem 分配值
        this.libraryItem = libraryItem;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:231: 错误: 找不到符号
        this.status = status;
            ^
  符号: 变量 status
43 个错误
=== END COMPILE LOG ===*/
