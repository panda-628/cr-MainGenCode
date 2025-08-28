/**
 * Represents an order placed by a customer.
 */
 class Order {
    private String orderId;
    private OrderStatus status;
    private List<ItemLine> itemLines;

    // Constructor, getters, and setters
    public Order(String orderId, OrderStatus status) {
        this.orderId = orderId;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Add an item line to the order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (itemLines.stream().anyMatch(line -> line.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.HOLD);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.HOLD);
        }
        itemLines.add(itemLine);
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }
        itemLines.remove(itemLine);
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.AVAILABLE);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.AVAILABLE);
        }
        return itemLines.size();
    }

    /**
     * Handle the order and update its status to completed.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                ((BookItem) libraryItem).setStatus(BookItemStatus.LOAN);
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                ((DigitalItem) libraryItem).setStatus(DigitalItemStatus.LOAN);
            }
        }
    }

    // Enum for Order status
 enum OrderStatus {
        PENDING,
        COMPLETED
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<ItemLine> itemLines;
                 ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:32: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:32: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
                ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:36: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) {
                             ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:36: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) {
                                  ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:45: 错误: 找不到符号
    public boolean addItemLine(ItemLine itemLine) {
                               ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:66: 错误: 找不到符号
    public int removeItemLine(ItemLine itemLine) {
                              ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:13: 错误: 找不到符号
        this.itemLines = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:52: 错误: 找不到符号
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
                                                 ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:52: 错误: 找不到符号
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
                                                               ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:53: 错误: 找不到符号
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.HOLD);
                                                             ^
  符号:   变量 BookItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:53: 错误: 找不到符号
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.HOLD);
              ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:54: 错误: 找不到符号
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
                                                        ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:54: 错误: 找不到符号
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
                                                                         ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:55: 错误: 找不到符号
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.HOLD);
                                                                ^
  符号:   变量 DigitalItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:55: 错误: 找不到符号
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.HOLD);
              ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:71: 错误: 找不到符号
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
                                                 ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:71: 错误: 找不到符号
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).isPrintFormat()) {
                                                               ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:72: 错误: 找不到符号
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.AVAILABLE);
                                                             ^
  符号:   变量 BookItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:72: 错误: 找不到符号
            ((BookItem) itemLine.getLibraryItem()).setStatus(BookItemStatus.AVAILABLE);
              ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:73: 错误: 找不到符号
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
                                                        ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:73: 错误: 找不到符号
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).isDisc()) {
                                                                         ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:74: 错误: 找不到符号
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.AVAILABLE);
                                                                ^
  符号:   变量 DigitalItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:74: 错误: 找不到符号
            ((DigitalItem) itemLine.getLibraryItem()).setStatus(DigitalItemStatus.AVAILABLE);
              ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:84: 错误: 找不到符号
        for (ItemLine itemLine : itemLines) {
             ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:85: 错误: 找不到符号
            LibraryItem libraryItem = itemLine.getLibraryItem();
            ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:86: 错误: 找不到符号
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                                       ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:86: 错误: 找不到符号
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                                                     ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:87: 错误: 找不到符号
                ((BookItem) libraryItem).setStatus(BookItemStatus.LOAN);
                                                   ^
  符号:   变量 BookItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:87: 错误: 找不到符号
                ((BookItem) libraryItem).setStatus(BookItemStatus.LOAN);
                  ^
  符号:   类 BookItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:88: 错误: 找不到符号
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                                              ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:88: 错误: 找不到符号
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                                                               ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:89: 错误: 找不到符号
                ((DigitalItem) libraryItem).setStatus(DigitalItemStatus.LOAN);
                                                      ^
  符号:   变量 DigitalItemStatus
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample10\src\FJC.java:89: 错误: 找不到符号
                ((DigitalItem) libraryItem).setStatus(DigitalItemStatus.LOAN);
                  ^
  符号:   类 DigitalItem
  位置: 类 Order
35 个错误
=== END COMPILE LOG ===*/
