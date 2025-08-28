/**
 * Represents an order in the Online Library System (OLS).
 */
 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Constructs a new Order with the given status.
     * @param status The initial status of the order.
     */
    public Order(OrderStatus status) {
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line was added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING || !itemLine.getLibraryItem().isAvailable()) {
            return false;
        }
        if (itemLines.stream().anyMatch(il -> il.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        itemLines.add(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
            libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE) {
            libraryItem.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines in the order, or -1 if the removal failed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Handles the order by marking it as completed and updating the library item status.
     */
    public void handleOrder() {
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.COMPLETED;
            for (ItemLine itemLine : itemLines) {
                LibraryItem libraryItem = itemLine.getLibraryItem();
                if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                    (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                     libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts the total number of completed orders that include print-format book items.
     * @return the total order count.
     */
    public int countPrintBookItemAppears() {
        return (int) itemLines.stream()
                .filter(il -> il.getLibraryItem() instanceof BookItem && ((BookItem) il.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                .count();
    }

    /**
     * Gets the current status of the order.
     * @return the status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the order.
     * @param status The new status of the order.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Gets the list of item lines in the order.
     * @return the list of item lines.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Sets the list of item lines in the order.
     * @param itemLines The new list of item lines.
     */
    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:5: 错误: 找不到符号
    private OrderStatus status;
            ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<ItemLine> itemLines;
                 ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:12: 错误: 找不到符号
    public Order(OrderStatus status) {
                 ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:22: 错误: 找不到符号
    public boolean addItemLine(ItemLine itemLine) {
                               ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:43: 错误: 找不到符号
    public int removeItemLine(ItemLine itemLine) {
                              ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:90: 错误: 找不到符号
    public OrderStatus getStatus() {
           ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:98: 错误: 找不到符号
    public void setStatus(OrderStatus status) {
                          ^
  符号:   类 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:106: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:106: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
                ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:114: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) {
                             ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:114: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) {
                                  ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:14: 错误: 找不到符号
        this.itemLines = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:23: 错误: 找不到符号
        if (status != OrderStatus.PENDING || !itemLine.getLibraryItem().isAvailable()) {
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:30: 错误: 找不到符号
        LibraryItem libraryItem = itemLine.getLibraryItem();
        ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:31: 错误: 找不到符号
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                   ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:31: 错误: 找不到符号
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                 ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:31: 错误: 找不到符号
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                                                     ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:32: 错误: 找不到符号
            libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE) {
                                   ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:32: 错误: 找不到符号
            libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE) {
                                                    ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:32: 错误: 找不到符号
            libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE) {
                                                                                              ^
  符号:   变量 DigitalItemOption
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:33: 错误: 找不到符号
            libraryItem.setStatus(LibraryItemStatus.HOLD);
                                  ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:44: 错误: 找不到符号
        if (status == OrderStatus.COMPLETED) {
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:48: 错误: 找不到符号
            LibraryItem libraryItem = itemLine.getLibraryItem();
            ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:49: 错误: 找不到符号
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                                           ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:50: 错误: 找不到符号
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                        ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:50: 错误: 找不到符号
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                      ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:50: 错误: 找不到符号
                (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                                                          ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:51: 错误: 找不到符号
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                        ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:51: 错误: 找不到符号
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                                         ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:51: 错误: 找不到符号
                 libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                                                                                   ^
  符号:   变量 DigitalItemOption
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:52: 错误: 找不到符号
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                                      ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:63: 错误: 找不到符号
        if (status == OrderStatus.PENDING) {
                      ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:64: 错误: 找不到符号
            status = OrderStatus.COMPLETED;
                     ^
  符号:   变量 OrderStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:65: 错误: 找不到符号
            for (ItemLine itemLine : itemLines) {
                 ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:66: 错误: 找不到符号
                LibraryItem libraryItem = itemLine.getLibraryItem();
                ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:67: 错误: 找不到符号
                if (libraryItem.getStatus() == LibraryItemStatus.HOLD &&
                                               ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:68: 错误: 找不到符号
                    (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                            ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:68: 错误: 找不到符号
                    (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                          ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:68: 错误: 找不到符号
                    (libraryItem instanceof BookItem && ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT ||
                                                                                              ^
  符号:   变量 BookItemType
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:69: 错误: 找不到符号
                     libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                            ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:69: 错误: 找不到符号
                     libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                                             ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:69: 错误: 找不到符号
                     libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOptions() == DigitalItemOption.DOWNLOADABLE)) {
                                                                                                       ^
  符号:   变量 DigitalItemOption
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:70: 错误: 找不到符号
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                                          ^
  符号:   变量 LibraryItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:82: 错误: 找不到符号
                .filter(il -> il.getLibraryItem() instanceof BookItem && ((BookItem) il.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                                                             ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:82: 错误: 找不到符号
                .filter(il -> il.getLibraryItem() instanceof BookItem && ((BookItem) il.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                                                                           ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample6\src\FJC.java:82: 错误: 找不到符号
                .filter(il -> il.getLibraryItem() instanceof BookItem && ((BookItem) il.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT)
                                                                                                                       ^
  符号:   变量 BookItemType
  位置: 类 Order
47 个错误
=== END COMPILE LOG ===*/
