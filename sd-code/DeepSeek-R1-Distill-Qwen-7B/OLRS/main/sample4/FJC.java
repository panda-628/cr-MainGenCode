import java.util.ArrayList;
import java.util.List;

 class Order {
    private final int id;
    private final String customerId;
    private final List<ItemLine> itemLines = new ArrayList<>();
    private final String status;
    private final int totalQuantity;

public Order() {
    }
    public Order(int id, String customerId, String status, int totalQuantity) {
        this.id = id;
        this.customerId = customerId;
        this.status = status;
        this.totalQuantity = totalQuantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(int totalQuantity) { this.totalQuantity = totalQuantity; }
}

 class ItemLine {
    private final int id;
    private final int orderId;
    private final int libraryitemId;
    private final int quantity;
    private final String status;

public ItemLine() {
    }
    public ItemLine(int id, int orderId, int libraryitemId, int quantity, String status) {
        this.id = id;
        this.orderId = orderId;
        this.libraryitemId = libraryitemId;
        this.quantity = quantity;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getLibraryitemId() { return libraryitemId; }
    public void setLibraryitemId(int libraryitemId) { this.libraryitemId = libraryitemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

public abstract class LibraryItem {
    private final int id;
    private final String type;
    private final String subType;
    private final String status;

public LibraryItem() {
    }
    public LibraryItem(int id, String type, String subType, String status) {
        this.id = id;
        this.type = type;
        this.subType = subType;
        this.status = status;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getSubType() { return subType; }
    public void setSubType(String subType) { this.subType = subType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

 class BookItem extends LibraryItem {
public BookItem() {
    }
    public BookItem(int id, String subType, String status) {
        super(id, "book", subType, status);
    }
}

 class DigitalItem extends LibraryItem {
    private final boolean downloadable;

public DigitalItem() {
    }
    public DigitalItem(int id, String subType, boolean downloadable, String status) {
        super(id, "digital", subType, status);
        this.downloadable = downloadable;
    }

    public boolean isDownloadable() { return downloadable; }
}

 class Order extends Object {
    // Other methods...
public Order() {
    }
}

 class ItemLine extends Object {
    // Other methods...
public ItemLine() {
    }
}

 class LibraryItem extends Object {
    // Other methods...
public LibraryItem() {
    }
}

 class BookItem extends LibraryItem {
    // Other methods...
public BookItem() {
    }
}

 class DigitalItem extends LibraryItem {
    // Other methods...
public DigitalItem() {
    }
}

 class Order extends Object {
    // Other methods...
public Order() {
    }
}

 class ItemLine extends Object {
    // Other methods...
public ItemLine() {
    }
}

 class LibraryItem extends Object {
    // Other methods...
public LibraryItem() {
    }
}

 class BookItem extends LibraryItem {
    // Other methods...
public BookItem() {
    }
}

 class DigitalItem extends LibraryItem {
    // Other methods...
public DigitalItem() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:59: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:97: 错误: 类重复: Order
 class Order extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:101: 错误: 类重复: ItemLine
 class ItemLine extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:105: 错误: 类重复: LibraryItem
 class LibraryItem extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:109: 错误: 类重复: BookItem
 class BookItem extends LibraryItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:113: 错误: 类重复: DigitalItem
 class DigitalItem extends LibraryItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:117: 错误: 类重复: Order
 class Order extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:121: 错误: 类重复: ItemLine
 class ItemLine extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:125: 错误: 类重复: LibraryItem
 class LibraryItem extends Object {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:129: 错误: 类重复: BookItem
 class BookItem extends LibraryItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:133: 错误: 类重复: DigitalItem
 class DigitalItem extends LibraryItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:20: 错误: 无法为 final 变量 id 分配值
public LibraryItem() {
    }
    public void setId(int id) { this.id = id; }
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:22: 错误: 无法为 final 变量 customerId 分配值
    public void setCustomerId(String customerId) { this.customerId = customerId; }
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:24: 错误: 无法为 final 变量 itemLines 分配值
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }
                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:26: 错误: 无法为 final 变量 status 分配值
    public void setStatus(String status) { this.status = status; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:28: 错误: 无法为 final 变量 totalQuantity 分配值
    public void setTotalQuantity(int totalQuantity) { this.totalQuantity = totalQuantity; }
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:48: 错误: 无法为 final 变量 id 分配值
    public void setId(int id) { this.id = id; }
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:50: 错误: 无法为 final 变量 orderId 分配值
    public void setOrderId(int orderId) { this.orderId = orderId; }
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:52: 错误: 无法为 final 变量 libraryitemId 分配值
    public void setLibraryitemId(int libraryitemId) { this.libraryitemId = libraryitemId; }
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:54: 错误: 无法为 final 变量 quantity 分配值
    public void setQuantity(int quantity) { this.quantity = quantity; }
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:56: 错误: 无法为 final 变量 status 分配值
    public void setStatus(String status) { this.status = status; }
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:73: 错误: 无法为 final 变量 type 分配值
    public void setType(String type) { this.type = type; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:75: 错误: 无法为 final 变量 subType 分配值
    public void setSubType(String subType) { this.subType = subType; }
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:77: 错误: 无法为 final 变量 status 分配值
    public void setStatus(String status) { this.status = status; }
                                               ^
24 个错误
=== END COMPILE LOG ===*/
 END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
 END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
