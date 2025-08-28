 class Order {
    private String orderId;
    private List<ItemLine> itemLines;
    private String status;

public Order() {
    }
    public Order(String orderId, List<ItemLine> itemLines, String status) {
        this.orderId = orderId;
        this.itemLines = itemLines;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

 class ItemLine {
    private Reference.LibraryItem libraryItemRef;
    private String orderRef;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(Reference.LibraryItem libraryItemRef, String orderRef, int quantity) {
        this.libraryItemRef = libraryItemRef;
        this.orderRef = orderRef;
        this.quantity = quantity;
    }

    public Reference.LibraryItem getLibraryItemRef() { return libraryItemRef; }
    public void setLibraryItemRef(Reference.LibraryItem libraryItemRef) { this.libraryItemRef = libraryItemRef; }
    public String getOrderRef() { return orderRef; }
    public void setOrderRef(String orderRef) { this.orderRef = orderRef; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

 class LibraryItem {
    private String itemId;
    private String type;
    private String format;
    private String subtype;
    private String status;

public LibraryItem() {
    }
    public LibraryItem(String itemId, String type, String format, String subtype, String status) {
        this.itemId = itemId;
        this.type = type;
        this.format = format;
        this.subtype = subtype;
        this.status = status;
    }

    public String getId() { return itemId; }
    public void setId(String itemId) { this.itemId = itemId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    public String getSubtype() { return subtype; }
    public void setSubtype(String subtype) { this.subtype = subtype; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

 class DigitalItem {
    private String digitalItemId;
    private String subtype;

public DigitalItem() {
    }
    public DigitalItem(String digitalItemId, String subtype) {
        this.digitalItemId = digitalItemId;
        this.subtype = subtype;
    }

    public String getDigitalItemId() { return digitalItemId; }
    public void setDigitalItemId(String digitalItemId) { this.digitalItemId = digitalItemId; }
    public String getSubtype() { return subtype; }
    public void setSubtype(String subtype) { this.subtype = subtype; }
}

 class Order {
    public void addNewItem(ItemLine itemLine) {
        if (status != Pending) {
            return;
        }
        Reference.LibraryItem libraryItemRef = itemLine.getLibraryItemRef();
        if (libraryItemRef.getStatus() != Available) {
            return;
        }
        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItemRef() == libraryItemRef) {
                return false;
            }
        }
        ItemLine newLine = new ItemLine();
        newLine.setOrderRef(orderId);
        newLine.setItemRef(libraryItemRef.getId());
        newLine.setQuantity(itemLine.getQuantity());
        itemLines.add(newLine);
        LibraryItem libraryItem = libraryItemRef;
        if (libraryItem.getType() == "book" && libraryItem.format == "print" ||
            libraryItem.type == "digital" && libraryItem.subtype == "disc") {
            libraryItem.setStatus(Hold);
        } else {
            libraryItem.setStatus(Available);
        }
        return true;
    }

    public boolean removeItemLine(ItemLine itemLine) {
        if (status != Pending) {
            return false;
        }
        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItemRef() == itemLine.getLibraryItemRef()) {
                itemLines.remove(existing);
                LibraryItem libraryItem = existing.getLibraryItemRef();
                if (libraryItem.getStatus() == Hold) {
                    if (libraryItem.getType() == "book" && libraryItem.format == "print" ||
                        libraryItem.type == "digital" && libraryItem.subtype == "disc") {
                        libraryItem.setStatus(Available);
                    } else {
                        libraryItem.setStatus(Hold);
                    }
                } else {
                    libraryItem.setStatus(Hold);
                }
                return existing.getQuantity();
            }
        }
        return false;
    }

    public void handleOrder() {
        if (status != Completed) {
            return;
        }
        order.setStatus(Completed);
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItemRef();
            if (item.getStatus() == Hold) {
                if (item.getType() == "book" && item.format == "print" ||
                    item.type == "digital" && item.subtype == "disc") {
                    item.setStatus(Available);
                } else {
                    item.setStatus(Hold);
                }
            }
        }
        return;
    }

    public int calculateTotalDownloads(DigitalItem digitalItem) {
        int total = 0;
        for (Order order : orders) {
            if (order.status != Completed) continue;
            for (ItemLine itemLine : order.itemLines) {
                Reference.LibraryItem libraryItemRef = itemLine.getLibraryItemRef();
                if (libraryItemRef.getDigitalItemId() == digitalItem.getDigitalItemId() &&
                    libraryItemRef.getSubtype() == "downloadable") {
                    total += itemLine.getQuantity();
                }
            }
        }
        return total;
    }

    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.status != Completed) continue;
            for (ItemLine itemLine : order.itemLines) {
                Reference.LibraryItem libraryItemRef = itemLine.getLibraryItemRef();
                if (libraryItemRef.getType() == "book" &&
                    libraryItemRef.getFormat() == "print") {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}

 class Orders {
    private List<Order> orders;

    public Orders() {
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:15:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:81: 错误: 类重复: Order
 class Order {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:3: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:6: 错误: 找不到符号
public Order() {
        this.orders = new ArrayList<>();
    }
    public Order(String orderId, List<ItemLine> itemLines, String status) {
                                 ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:14: 错误: 找不到符号
    public List<ItemLine> getItemLines() { return itemLines; }
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:15: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }
                             ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:21: 错误: 程序包Reference不存在
    private Reference.LibraryItem libraryItemRef;
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:25: 错误: 程序包Reference不存在
    public ItemLine(Reference.LibraryItem libraryItemRef, String orderRef, int quantity) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:31: 错误: 程序包Reference不存在
    public Reference.LibraryItem getLibraryItemRef() { return libraryItemRef; }
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:32: 错误: 程序包Reference不存在
    public void setLibraryItemRef(Reference.LibraryItem libraryItemRef) { this.libraryItemRef = libraryItemRef; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:186: 错误: 找不到符号
    private List<Order> orders;
            ^
  符号:   类 List
  位置: 类 Orders
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:189: 错误: 找不到符号
        this.orders = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Orders
11 个错误
=== END COMPILE LOG ===*/
