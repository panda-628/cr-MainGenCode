package ols;

// Order class
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public void addItemLine(ItemLine itemLine) {
        // Check if order is pending and library item is available
        if (status != OrderStatus.PENDING || 
            itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        // Check for duplicates
        if (itemLines.contains(itemLine)) {
            return false;
        }

        // Update library item status
        if (itemLine.getLibraryItem().getType().equals(BookItemType.PRINT_FORMAT) ||
            itemLine.getLibraryItem().getType().equals(DigitalItem.DISC)) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        } else {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
        }

        itemLines.add(itemLine);
        return true;
    }

    public void removeItemLine(ItemLine itemLine) {
        // Check if order is pending
        if (status != OrderStatus.PENDING) {
            return -1;
        }

        // Remove item line and update library item status
        List<ItemLine> newItemLines = itemLines.stream()
                .filter(item -> !item.equals(itemLine))
                .collect(Collectors.toList());
        if (newItemLines.size() == itemLines.size()) {
            // Order cannot be removed if it's completed
            return -1;
        }

        itemLines = newItemLines;
        if (itemLine.getLibraryItem().getType().equals(BookItemType.PRINT_FORMAT) ||
            itemLine.getLibraryItem().getType().equals(DigitalItem.DISC)) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
        } else {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }

        return newItemLines.size() - itemLines.size();
    }

    public void handleOrder() {
        // Update order status to completed
        status = OrderStatus.COMPLETED;

        // Update library item status to loan
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getLibraryItem().getType().equals(BookItemType.PRINT_FORMAT) ||
                itemLine.getLibraryItem().getType().equals(DigitalItem.DISC)) {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus LOAN);
            } else {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

// ItemLine class
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine() {
        this.quantity = null;
        this.libraryItem = null;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

// BookItem class extends LibraryItem
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

// DigitalItem class extends LibraryItem
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public DigitalItem() {
        this.option = null;
        this.type = null;
    }

    public Integer calculateTotalDownloads() {
        int total = 0;
        for (Order order : orders) {
            for (ItemLine itemLine : order.getItemLines()) {
                if (itemLine.getLibraryItem().getClass() == DigitalItem.class &&
                    itemLine.getLibraryItem().getOption() == DigitalItemOption.DOWNLOADABLE &&
                    order.getStatus() == OrderStatus.COMPLETED) {
                    total++;
                }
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

// Order helper methods
private static List<Order> orders = new ArrayList<>();

public static void addOrder(Order order) {
    if (orders.contains(order)) {
        return false;
    }

    orders.add(order);
    return true;
}

public static int removeOrder(Order order) {
    int count = 0;
    for (int i = 0; i < orders.size(); i++) {
        if (orders.get(i).equals(order)) {
            orders.remove(i);
            count++;
        }
    }
    return count;
}

// BookItem helper methods
private static int countPrintBookItemAppears(List<Order> orders, BookItem bookItem) {
    int count = 0;
    for (Order order : orders) {
        for (ItemLine itemLine : order.getItemLines()) {
            if (itemLine.getLibraryItem().getClass() == BookItem.class &&
                itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT &&
                itemLine.getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE) {
                count++;
            }
        }
    }
    return count;
}

// DigitalItem helper methods
private static int calculateDigitalItemDownloads(DigitalItem digitalItem) {
    int count = 0;
    for (Order order : orders) {
        for (ItemLine itemLine : order.getItemLines()) {
            if (itemLine.getLibraryItem().getClass() == DigitalItem.class &&
                itemLine.getLibraryItem().getOption() == DigitalItemOption.DOWNLOADABLE &&
                itemLine.getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE) {
                count++;
            }
        }
    }
    return count;
}
/*=== COMPILE LOG ===
2025-06-29 03:00:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample2\src\FJC.java:71: 错误: 需要')'或','
                itemLine.getLibraryItem().setStatus(LibraryItemStatus LOAN);
                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample2\src\FJC.java:71: 错误: 不是语句
                itemLine.getLibraryItem().setStatus(LibraryItemStatus LOAN);
                                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample2\src\FJC.java:71: 错误: 需要';'
                itemLine.getLibraryItem().setStatus(LibraryItemStatus LOAN);
                                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample2\src\FJC.java:169: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
private static List<Order> orders = new ArrayList<>();
               ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample2\src\FJC.java:1: 错误: 隐式声明的类不应有程序包声明
package ols;
^
5 个错误
=== END COMPILE LOG ===*/
