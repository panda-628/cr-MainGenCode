import java.util.ArrayList;
import java.util.List;

 class Order {
    private final int id;
    private final String customerName;
    private final String status;
    private final List<ItemLine> itemLines = new ArrayList<>();
    private final int orderNumber;

    public Order(int id, String customerName, String status, int orderNumber) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.orderNumber = orderNumber;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getItemLineId() {
        return itemLines.get(0).getId() != null ? itemLines.get(0).getId() : "null";
    }

    public int getItemLineCount() {
        return itemLines.size();
    }

    public void addItemLine(ItemLine itemLine) {
        if (!isPendingOrder() || !isAvailableLibraryItem(itemLine)) {
            return false;
        }

        if (itemLines.contains(itemLine)) {
            return false;
        }

        itemLine.setOrder(this);
        itemLine.addToOrder();

        if (isBookOrDigitalItem(itemLine) && itemLine.getFormat() == "Print") {
            itemLine.setStatus(Hold);
        } else {
            itemLine.setStatus(Available);
        }

        return true;
    }

    public void removeItemLine(ItemLine itemLine) {
        if (!isPendingOrder()) {
            return -1;
        }

        ItemLine removed = getItemLine(itemLine.getId());
        if (removed == null) {
            return -1;
        }

        if (removed.getStatus() == Hold && (removed.getType() == Book || removed.getDigitalType() == Disc)) {
            removed.setStatus(Loan);
        } else {
            removed.setStatus(Available);
        }

        removed.addToOrder().remove(itemLine.getId());
        return itemLineCount() - 1;
    }

    public void handleOrder() {
        if (!isPendingOrder()) {
            return;
        }

        List<ItemLine> itemLines = getItemLine();
        if (itemLines == null || itemLines.isEmpty()) {
            return;
        }

        ItemLine firstItemLine = itemLines.get(0);
        LibraryItem libraryItem = firstItemLine.libraryItem;

        if (libraryItem.getStatus() == Hold && (libraryItem.getType() == Book || libraryItem.getDigitalType() == Disc)) {
            libraryItem.setStatus(Loan);
        } else {
            libraryItem.setStatus(Available);
        }

        setOrderStatus(Completed);
    }

    public void setOrderStatus(String status) {
        this.status = status;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getOrderStatus() {
        return status;
    }

    public boolean isPendingOrder() {
        return getStatus().equals(Pending);
    }

    public boolean isCompletedOrder() {
        return getStatus().equals(Completed);
    }

    public boolean isAvailableLibraryItem(ItemLine itemLine) {
        return getItemLine(itemLine.getId()) != null && getItemLine(itemLine.getId()).libraryItem.getStatus() == Available;
    }

    public boolean isBookOrDigitalItem(ItemLine itemLine) {
        return itemLine.libraryItem.getType() == Book || itemLine.libraryItem.getDigitalType() == Disc;
    }

    public List<ItemLine> getItemLine() {
        return itemLines;
    }

    public int getItemLineCount() {
        return itemLines.size();
    }
}

 enum ItemType {
    Book, 
    eBook, 
    Print, 
    eBook, 
    Disc, 
    Downloadable, 
    Previews;

    private final String type;

    ItemType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

 enum DigitalType {
    Downloadable, 
    Disc;

    private final String type;

    DigitalType(String type) {
        this.type = type;
    }

    public String getFormat() {
        return type;
    }
}

 enum Status {
    Pending, 
    Completed, 
    Available, 
    Holds;

    public static String toString(Status status) {
        return status;
    }
}

 enum CustomerStatus {
    Available, 
    Holds, 
    Loaned;

    public static String toString(CustomerStatus status) {
        return status;
    }
}

 enum LibraryItemType {
    Book, 
    Print, 
    Disc, 
    Downloadable, 
    Preview;

    public static LibraryItemType toString(LibraryItemType type) {
        return type;
    }
}

 enum OrderStatus {
    Pending, 
    Completed, 
    Available;
}

 enum Holds {
    Downloadable, 
    Disc;

    public static Holds toString(Holds hold) {
        return hold;
    }
}

 enum Available {
    Downloadable, 
    Disc;

    public static Available toString(Available available) {
        return available;
    }
}

 enum BookFormat {
    Print, 
    Preview;

    public static BookFormat toString(BookFormat format) {
        return format;
    }
}

 enum DigitalFormat {
    Downloadable, 
    Disc;

    public static DigitalFormat toString(DigitalFormat format) {
        return format;
    }
}

 enum LibraryItemFormat {
    Available, 
    Hold, 
    Loan;

    public static LibraryItemFormat toString(LibraryItemFormat format) {
        return format;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:8: 错误: 找不到符号
    private final List<ItemLine> itemLines = new ArrayList<>();
                       ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:50: 错误: 找不到符号
    public void addItemLine(ItemLine itemLine) {
                            ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:71: 错误: 找不到符号
    public void removeItemLine(ItemLine itemLine) {
                               ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:117: 错误: 已在类 Order中定义了方法 setOrderNumber(int)
    public void setOrderNumber(int orderNumber) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:133: 错误: 找不到符号
    public boolean isAvailableLibraryItem(ItemLine itemLine) {
                                          ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:137: 错误: 找不到符号
    public boolean isBookOrDigitalItem(ItemLine itemLine) {
                                       ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:141: 错误: 找不到符号
    public List<ItemLine> getItemLine() {
                ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:145: 错误: 已在类 Order中定义了方法 getItemLineCount()
    public int getItemLineCount() {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:154: 错误: 已在枚举 ItemType中定义了变量 eBook
    eBook, 
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:31: 错误: 无法为 final 变量 status 分配值
        this.status = status;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:39: 错误: 无法为 final 变量 orderNumber 分配值
        this.orderNumber = orderNumber;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:52: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:56: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:63: 错误: 找不到符号
            itemLine.setStatus(Hold);
                               ^
  符号:   变量 Hold
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:65: 错误: 找不到符号
            itemLine.setStatus(Available);
                               ^
  符号:   变量 Available
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:68: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:73: 错误: 不兼容的类型: 意外的返回值
            return -1;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:76: 错误: 找不到符号
        ItemLine removed = getItemLine(itemLine.getId());
        ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:78: 错误: 不兼容的类型: 意外的返回值
            return -1;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:81: 错误: 找不到符号
        if (removed.getStatus() == Hold && (removed.getType() == Book || removed.getDigitalType() == Disc)) {
                                   ^
  符号:   变量 Hold
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:81: 错误: 找不到符号
        if (removed.getStatus() == Hold && (removed.getType() == Book || removed.getDigitalType() == Disc)) {
                                                                 ^
  符号:   变量 Book
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:81: 错误: 找不到符号
        if (removed.getStatus() == Hold && (removed.getType() == Book || removed.getDigitalType() == Disc)) {
                                                                                                     ^
  符号:   变量 Disc
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:82: 错误: 找不到符号
            removed.setStatus(Loan);
                              ^
  符号:   变量 Loan
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:84: 错误: 找不到符号
            removed.setStatus(Available);
                              ^
  符号:   变量 Available
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:88: 错误: 不兼容的类型: 意外的返回值
        return itemLineCount() - 1;
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:88: 错误: 找不到符号
        return itemLineCount() - 1;
               ^
  符号:   方法 itemLineCount()
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:96: 错误: 找不到符号
        List<ItemLine> itemLines = getItemLine();
             ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:101: 错误: 找不到符号
        ItemLine firstItemLine = itemLines.get(0);
        ^
  符号:   类 ItemLine
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:102: 错误: 找不到符号
        LibraryItem libraryItem = firstItemLine.libraryItem;
        ^
  符号:   类 LibraryItem
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:104: 错误: 找不到符号
        if (libraryItem.getStatus() == Hold && (libraryItem.getType() == Book || libraryItem.getDigitalType() == Disc)) {
                                       ^
  符号:   变量 Hold
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:104: 错误: 找不到符号
        if (libraryItem.getStatus() == Hold && (libraryItem.getType() == Book || libraryItem.getDigitalType() == Disc)) {
                                                                         ^
  符号:   变量 Book
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:104: 错误: 找不到符号
        if (libraryItem.getStatus() == Hold && (libraryItem.getType() == Book || libraryItem.getDigitalType() == Disc)) {
                                                                                                                 ^
  符号:   变量 Disc
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:105: 错误: 找不到符号
            libraryItem.setStatus(Loan);
                                  ^
  符号:   变量 Loan
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:107: 错误: 找不到符号
            libraryItem.setStatus(Available);
                                  ^
  符号:   变量 Available
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:110: 错误: 找不到符号
        setOrderStatus(Completed);
                       ^
  符号:   变量 Completed
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:114: 错误: 无法为 final 变量 status 分配值
        this.status = status;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:118: 错误: 无法为 final 变量 orderNumber 分配值
        this.orderNumber = orderNumber;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:126: 错误: 找不到符号
        return getStatus().equals(Pending);
                                  ^
  符号:   变量 Pending
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:130: 错误: 找不到符号
        return getStatus().equals(Completed);
                                  ^
  符号:   变量 Completed
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:134: 错误: 找不到符号
        return getItemLine(itemLine.getId()) != null && getItemLine(itemLine.getId()).libraryItem.getStatus() == Available;
                                                                                                                 ^
  符号:   变量 Available
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:138: 错误: 找不到符号
        return itemLine.libraryItem.getType() == Book || itemLine.libraryItem.getDigitalType() == Disc;
                                                 ^
  符号:   变量 Book
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:138: 错误: 找不到符号
        return itemLine.libraryItem.getType() == Book || itemLine.libraryItem.getDigitalType() == Disc;
                                                                                                  ^
  符号:   变量 Disc
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:151: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    Book, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:152: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    eBook, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:153: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    Print, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:155: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    Disc, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:156: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    Downloadable, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:157: 错误: 无法将枚举 ItemType中的构造器 ItemType应用到给定类型;
    Previews;
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:171: 错误: 无法将枚举 DigitalType中的构造器 DigitalType应用到给定类型;
    Downloadable, 
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:172: 错误: 无法将枚举 DigitalType中的构造器 DigitalType应用到给定类型;
    Disc;
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:192: 错误: 不兼容的类型: Status无法转换为String
        return status;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample6\src\FJC.java:202: 错误: 不兼容的类型: CustomerStatus无法转换为String
        return status;
               ^
52 个错误
=== END COMPILE LOG ===*/
