<Your Java code here>

 class BookItem extends LibraryItem {
    private BookItemType type;
    
    public BookItemType getType() {
        return type;
    }
    
    public void setType(BookItemType type) {
        this.type = type;
    }
}

 class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;
    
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
        int total = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem().getOption() == DigitalItemOption.DigitalItemOption.DOWNLOADABLE && 
                        itemLine.getLibraryItem().getType() == DigitalItemType.AUDIO) {
                        total += itemLine.getQuantity();
                    }
                }
            }
        }
        return total;
    }
}

 class Order extends java.util.AbstractMap.SimpleEntry<java.util.List<ItemLine>, java.lang.OrderStatus> {
    public Order() {
        super();
    }
    
    public Order(OrderStatus status) {
        super((java.util.List) null, status);
    }
    
    public java.util.List<ItemLine> getItemLines() {
        return getKey();
    }
    
    public void addItemLine(ItemLine itemLine) {
        super.put(new java.util.List<ItemLine>(Collections.singletonList(itemLine)), 
                getStatus());
    }
    
    public boolean countPrintBookItemAppears() {
        java.util.List<ItemLine> itemLines = getItemLines();
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
    
    public void removeItemLine(ItemLine itemLine) {
        super.remove(new java.util.List<ItemLine>(Collections.singletonList(itemLine)), 
                getStatus());
    }
    
    public void handleOrder() {
        set(Status.COMPLETED);
        if (getLibraryItem().getType() == BookItemType.PRINT_FORMAT ||
            getLibraryItem().getType() == DigitalItemType.DISC) {
            setStatus(LibraryItemStatus.HOLD);
        }
    }
}

 class OrderStatus {
    private enum {
        PENDING,
        COMPLETED
    }
    
    public static OrderStatus get() {
        return OrderStatus.class;
    }
    
    public static void set(OrderStatus status) {
        OrderStatus(status).putIfAbsent();
    }
    
    public void setStatus(OrderStatus status) {
        super(status);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<Your Java code here>
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample4\src\FJC.java:95: 错误: 需要<标识符>
    private enum {
                ^
2 个错误
=== END COMPILE LOG ===*/
