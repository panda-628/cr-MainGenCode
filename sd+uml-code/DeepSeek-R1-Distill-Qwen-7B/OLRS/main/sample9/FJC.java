package com.example olssystem;

import java.util.ArrayList;
import java.util.List;

enum OrderStatus {
    PENDING,
    COMPLETED
}

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public boolean addItemLine(ItemLine itemLine) {
        if (status != null && status == OrderStatus.PENDING) {
            if (itemLine.getLibraryItem() != null) {
                for (ItemLine existing : itemLines) {
                    if (existing.getLibraryItem() == itemLine.getLibraryItem()) {
                        return false;
                    }
                }
                setItemLine(itemLine);
                if (itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT ||
                    itemLine.getLibraryItem().getType() == LibraryItem.DISC) {
                    itemLine.getLibraryItem().setStatus(HOLD);
                } else {
                    itemLine.getLibraryItem().setStatus(AVAILABLE);
                }
                return true;
            }
        }
        return false;
    }

    public void removeItemLine(ItemLine itemLine) {
        if (status != null && status == OrderStatus.PENDING) {
            itemLines.remove(itemLine);
            if (itemLine.getLibraryItem() != null) {
                if (itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT ||
                    itemLine.getLibraryItem().getType() == LibraryItem.DISC) {
                    itemLine.getLibraryItem().setStatus(AVAILABLE);
                } else {
                    itemLine.getLibraryItem().setStatus(HOLD);
                }
            }
            return true;
        }
        return false;
    }

    public void handleOrder() {
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.COMPLETED;
            if (getItemLines().stream().anyMatch(itemLine -> itemLine.getLibraryItem() != null &&
                itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT ||
                itemLine.getLibraryItem().getType() == LibraryItem.DISC)) {
                if (getItemLines().stream().anyMatch(itemLine -> itemLine.getLibraryItem() != null &&
                    itemLine.getLibraryItem().getStatus() == HOLD)) {
                    itemLine.getLibraryItem().setStatus(LOAN);
                } else {
                    itemLine.getLibraryItem().setStatus(HOLD);
                }
            }
        }
        return true;
    }

    public int countPrintBookItemAppears() {
        return itemLines.stream().filter(itemLine -> itemLine.getLibraryItem() != null &&
            itemLine.getLibraryItem().getType() == BookItemType.PRINT_FORMAT).count();
    }
}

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

abstract class LibraryItem {
    private LibraryItemStatus status;
    private boolean isAvailable;
    private boolean isHold;
    private boolean isLoan;

    public LibraryItem() {
        this.status = LibraryItemStatusAVAILABLE;
        this.isAvailable = true;
        this.isHold = false;
        this.isLoan = false;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
        if (status == LibraryItemStatusHOLD || status == LibraryItemStatusLOAN) {
            isAvailable = false;
            isHold = (status == LibraryItemStatusHOLD);
            isLoan = (status == LibraryItemStatusLOAN);
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public boolean isHold() {
        return isHold;
    }

    public boolean isLoan() {
        return isLoan;
    }
}

class BookItem extends LibraryItem {
    private BookItemType type;
    public BookItem() {
        super();
        this.type = null;
    }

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
    public DigitalItem() {
        super();
        this.option = null;
        this.type = null;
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

 class Program {
    public static void main(String[] args) {
        // Example usage:
        Order order = new Order();
        order.setStatus(OrderStatus.PENDING);
        order.setItemLines(List.of(new ItemLine(10, new BookItem().setType( BookItemType.PRINT_FORMAT ))));

        // Adding item line
        ItemLine itemLine = new ItemLine(1, new BookItem().setType(BookItemType.PRINT_FORMAT));
        if (order.addItemLine(itemLine)) {
            System.out.println("Item line added successfully.");
        } else {
            System.out.println("Failed to add item line.");
        }

        // Removing item line
        if (order.removeItemLine(itemLine)) {
            System.out.println("Item line removed successfully.");
        } else {
            System.out.println("Failed to remove item line.");
        }

        // Handling order
        if (order.handleOrder()) {
            System.out.println("Order handled successfully.");
        } else {
            System.out.println("Failed to handle order.");
        }

        // Counting print book items
        int count = order.countPrintBookItemAppears();
        System.out.println("Count of print book items: " + count);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample9\src\FJC.java:1: 错误: 需要';'
package com.example olssystem;
                   ^
1 个错误
=== END COMPILE LOG ===*/
