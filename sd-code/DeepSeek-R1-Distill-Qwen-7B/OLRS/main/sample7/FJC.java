package online.library.system;

import java.util.ArrayList;
import java.util.List;

 class Order {
    private String orderId;
    private String orderId;
    private String orderDate;
    private String[] itemLines;
    private String status;
    private int itemLinesCount;

public Order() {
    }
    private Order(String orderId, String orderId, String orderDate, String[] itemLines, String status) {
        this.orderId = orderId;
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.itemLines = itemLines;
        this.status = status;
        this.itemLinesCount = itemLines.length;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getOrderStatus() { return status; }
    public void setOrderStatus(String status) { this.status = status; }
    public String getItemLinesCount() { return itemLinesCount; }
    public void setItemLinesCount(int itemLinesCount) { this.itemLinesCount = itemLinesCount; }
    public String[] getOrderItemLines() { return itemLines; }
    public void setOrderItemLines(String[] itemLines) { this.itemLines = itemLines; }
}

 class ItemLine {
    private String itemLineId;
    private String libraryItemId;
    private Integer quantity;
    private String status;
    private int itemLineId;

public ItemLine() {
    }
    public ItemLine(String itemLineId, String libraryItemId, Integer quantity, String status) {
        this.itemLineId = itemLineId;
        this.libraryItemId = libraryItemId;
        this.quantity = quantity;
        this.status = status;
    }

    public String getItemLineId() { return itemLineId; }
    public void setItemLineId(String itemLineId) { this.itemLineId = itemLineId; }
    public String getLibraryItemId() { return libraryItemId; }
    public void setLibraryItemId(String libraryItemId) { this.libraryItemId = libraryItemId; }
    public Integer getItemQuantity() { return quantity; }
    public void setItemQuantity(Integer quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

 class LibraryItem {
    private String libraryItemId;
    private String type;
    private String subtype;
    private String status;
    private int libraryItemId;

public LibraryItem() {
    }
    public LibraryItem(String libraryItemId, String type, String subtype, String status) {
        this.libraryItemId = libraryItemId;
        this.type = type;
        this.subtype = subtype;
        this.status = status;
    }

    public String getLibraryItemId() { return libraryItemId; }
    public void setLibraryItemId(String libraryItemId) { this.libraryItemId = libraryItemId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getSubtype() { return subtype; }
    public void setSubtype(String subtype) { this.subtype = subtype; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

 enum Status {
    available("available"),
    hold("hold"),
    loan("loan")
}

 class StatusHelper {
    private StatusHelper() {}
    public static boolean isAvailable(Status status) { return status == Status.available; }
    public static boolean isHold(Status status) { return status == Status.hold; }
    public static boolean isLoan(Status status) { return status == Status loans; }
    public static void setAvailable(Status status) { status = Status.available; }
    public static void setHold(Status status) { status = Status.hold; }
    public static void setLoan(Status status) { status = Status loans; }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:91: 错误: 需要';'
    public static boolean isLoan(Status status) { return status == Status loans; }
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:91: 错误: 不是语句
    public static boolean isLoan(Status status) { return status == Status loans; }
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:94: 错误: 需要';'
    public static void setLoan(Status status) { status = Status loans; }
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:94: 错误: 不是语句
    public static void setLoan(Status status) { status = Status loans; }
                                                                ^
4 个错误
=== END COMPILE LOG ===*/
