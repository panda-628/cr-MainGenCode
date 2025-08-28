import java.util.ArrayList;
import java.util.List;

 class Order {
    private final String orderId;
    private final String status;
    private final List<ItemLine> itemLines;

    public Order(String orderId, String status) {
        this.orderId = orderId;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    public boolean addItemLine(DigitalItem item, int quantity, String itemLineId) {
        if (!isPending()) {
            return false;
        }

        if (!item.getStatus().equals("available")) {
            return false;
        }

        int libraryItemId = item.getLibraryItemId();

        if ((item.getType().equals("book") && item.getFormat().equals("print")) ||
            (item.getType().equals("digital") && item.getOption().equals("disc"))) {
            item.setStatus("hold");
        } else {
            item.setStatus("available");
        }

        ItemLine itemLine = new ItemLine(getOrderRef(), libraryItemId, quantity, itemLineId);
        this.itemLines.add(itemLine);
        return true;
    }

    public boolean removeItemLine(String itemLineId) {
        if (!isPending()) {
            return -1;
        }

        for (ItemLine itemLine : get_itemLines()) {
            if (itemLine.getId().equals(itemLineId)) {
                if (itemLine.libraryItem.getStatus().equals("hold")) {
                    if ((itemLine.libraryItem.getType().equals("book") && itemLine.libraryItem.getFormat().equals("print")) ||
                        (itemLine.libraryItem.getType().equals("digital") && itemLine.libraryItem.getOption().equals("disc"))) {
                        itemLine.libraryItem.setStatus("available");
                    }
                }

                this.itemLines.remove(itemLine);
                return 1;
            }
        }

        return -1;
    }

    public void handleOrder() {
        if (!isPending()) {
            return;
        }

        for (Order order : orders) {
            if (!order.completed) continue;

            for (ItemLine itemLine : order.itemLines) {
                LibraryItem item = itemLine.getLibraryItem();
                if (item.getType().equals("book") && item.getFormat().equals("print") ||
                    (item.getType().equals("digital") && item.getOption().equals("disc"))) {
                    item.setStatus("loan");
                }
            }

            order.completed = true;
        }
    }

    public int calculateDownloads(DigitalItem audioItem) {
        int total = 0;
        for (Order order : orders) {
            if (!order.completed) continue;

            for (ItemLine itemLine : order.itemLines) {
                if (itemLine.digitalItem != null && itemLine.digitalItem.getOption().equals("downloadable")) {
                    total += itemLine.quantity;
                }
            }
        }
        return total;
    }

    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (!order.completed) continue;

            for (ItemLine itemLine : order.itemLines) {
                LibraryItem item = itemLine.getLibraryItem();
                if (item.getType().equals("book") && item.getFormat().equals("print")) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // Placeholder for actual testing logic
        // This should be implemented with proper test cases
        System.out.println("Test cases coming soon!");
    }
}

 class LibraryItem {
    private final int type;
    private final String format;
    private final String option;

public LibraryItem() {
    }
    public LibraryItem(int type, String format, String option) {
        this.type = type;
        this.format = format;
        this.option = option;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public String getFormat() {
        return this.format;
    }

    public String getOption() {
        return this.option;
    }
}

 class ItemLine {
    private final int orderRef;
    private final int libraryItemID;
    private final int quantity;
    private final String itemLineID;

public ItemLine() {
    }
    public ItemLine(int orderRef, int libraryItemID, int quantity, String itemLineID) {
        this.orderRef = orderRef;
        this.libraryItemID = libraryItemID;
        this.quantity = quantity;
        this.itemLineID = itemLineID;
    }

    public String getOrderRef() {
        return orderRef;
    }

    public int getLibraryItemID() {
        return libraryItemID;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getItemLineID() {
        return itemLineID;
    }

    public void setOrderRef(String orderRef) {
        this.orderRef = orderRef;
    }

    public void setLibraryItemID(int libraryItemID) {
        this.libraryItemID = libraryItemID;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setItemLineID(String itemLineID) {
        this.itemLineID = itemLineID;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:15: 错误: 找不到符号
    public boolean addItemLine(DigitalItem item, int quantity, String itemLineId) {
                               ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:80: 错误: 找不到符号
    public int calculateDownloads(DigitalItem audioItem) {
                                  ^
  符号:   类 DigitalItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:16: 错误: 找不到符号
        if (!isPending()) {
             ^
  符号:   方法 isPending()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:33: 错误: 找不到符号
        ItemLine itemLine = new ItemLine(getOrderRef(), libraryItemId, quantity, itemLineId);
                                         ^
  符号:   方法 getOrderRef()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:39: 错误: 找不到符号
        if (!isPending()) {
             ^
  符号:   方法 isPending()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:40: 错误: 不兼容的类型: int无法转换为boolean
            return -1;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:43: 错误: 找不到符号
        for (ItemLine itemLine : get_itemLines()) {
                                 ^
  符号:   方法 get_itemLines()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:44: 错误: 找不到符号
            if (itemLine.getId().equals(itemLineId)) {
                        ^
  符号:   方法 getId()
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:45: 错误: 找不到符号
                if (itemLine.libraryItem.getStatus().equals("hold")) {
                            ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:46: 错误: 找不到符号
                    if ((itemLine.libraryItem.getType().equals("book") && itemLine.libraryItem.getFormat().equals("print")) ||
                                 ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:46: 错误: 找不到符号
                    if ((itemLine.libraryItem.getType().equals("book") && itemLine.libraryItem.getFormat().equals("print")) ||
                                                                                  ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:47: 错误: 找不到符号
                        (itemLine.libraryItem.getType().equals("digital") && itemLine.libraryItem.getOption().equals("disc"))) {
                                 ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:47: 错误: 找不到符号
                        (itemLine.libraryItem.getType().equals("digital") && itemLine.libraryItem.getOption().equals("disc"))) {
                                                                                     ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:48: 错误: 找不到符号
                        itemLine.libraryItem.setStatus("available");
                                ^
  符号:   变量 libraryItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:53: 错误: 不兼容的类型: int无法转换为boolean
                return 1;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:57: 错误: 不兼容的类型: int无法转换为boolean
        return -1;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:61: 错误: 找不到符号
        if (!isPending()) {
             ^
  符号:   方法 isPending()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:65: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:66: 错误: 找不到符号
            if (!order.completed) continue;
                      ^
  符号:   变量 completed
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:69: 错误: 找不到符号
                LibraryItem item = itemLine.getLibraryItem();
                                           ^
  符号:   方法 getLibraryItem()
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:76: 错误: 找不到符号
            order.completed = true;
                 ^
  符号:   变量 completed
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:82: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:83: 错误: 找不到符号
            if (!order.completed) continue;
                      ^
  符号:   变量 completed
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:86: 错误: 找不到符号
                if (itemLine.digitalItem != null && itemLine.digitalItem.getOption().equals("downloadable")) {
                            ^
  符号:   变量 digitalItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:86: 错误: 找不到符号
                if (itemLine.digitalItem != null && itemLine.digitalItem.getOption().equals("downloadable")) {
                                                            ^
  符号:   变量 digitalItem
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:87: 错误: quantity 在 ItemLine 中是 private 访问控制
                    total += itemLine.quantity;
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:96: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:97: 错误: 找不到符号
            if (!order.completed) continue;
                      ^
  符号:   变量 completed
  位置: 类型为Order的变量 order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:100: 错误: 找不到符号
                LibraryItem item = itemLine.getLibraryItem();
                                           ^
  符号:   方法 getLibraryItem()
  位置: 类型为ItemLine的变量 itemLine
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:163: 错误: 不兼容的类型: int无法转换为String
        return orderRef;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:179: 错误: 无法为 final 变量 orderRef 分配值
        this.orderRef = orderRef;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:179: 错误: 不兼容的类型: String无法转换为int
        this.orderRef = orderRef;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:183: 错误: 无法为 final 变量 libraryItemID 分配值
        this.libraryItemID = libraryItemID;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:187: 错误: 无法为 final 变量 quantity 分配值
        this.quantity = quantity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:191: 错误: 无法为 final 变量 itemLineID 分配值
        this.itemLineID = itemLineID;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:129: 错误: 找不到符号
        this.status = status;
            ^
  符号: 变量 status
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:133: 错误: 找不到符号
        return this.status;
                   ^
  符号: 变量 status
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:137: 错误: 不兼容的类型: int无法转换为String
        return this.type;
                   ^
38 个错误
=== END COMPILE LOG ===*/
