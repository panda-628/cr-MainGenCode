// Enums
enum OrderStatus {
    PENDING,
    COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

enum DigitalItemType {
    AUDIO,
    VIDEO
}

// LibraryItem
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

// BookItem
class BookItem extends LibraryItem {
    private BookItemType type;

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

// DigitalItem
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

    /**
     * Calculate the total downloads for this audio digital item.
     * 
     * @param orders A list of orders to check.
     * @return The total number of downloads.
     */
    public int calculateTotalDownloads(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() == this && 
                        this.option == DigitalItemOption.DOWNLOADABLE && 
                        this.type == DigitalItemType.AUDIO) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}

// ItemLine
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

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

// Order
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to the order if conditions are met.
     * 
     * @param itemLine The item line to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        if (itemLines.contains(itemLine)) {
            return false;
        }
        boolean added = itemLines.add(itemLine);
        if (added) {
            if (libraryItem instanceof BookItem && 
                ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            } else if (libraryItem instanceof DigitalItem && 
                       ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        }
        return added;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * 
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        int initialSize = itemLines.size();
        boolean removed = itemLines.remove(itemLine);
        if (removed) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                if (libraryItem instanceof BookItem && 
                    ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                    libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                } else if (libraryItem instanceof DigitalItem && 
                           ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                    libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }
        return itemLines.size();
    }

    /**
     * Handles the order by marking it as completed and updating library items.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && 
                ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            } else if (libraryItem instanceof DigitalItem && 
                       ((DigitalItem) libraryItem).getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Counts the number of print-format book items in this order.
     * 
     * @return The count of print-format book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && 
                ((BookItem) libraryItem).getType() == BookItemType.PRINT_FORMAT) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:13:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OLRS_sample5\src\FJC.java:81: 错误: 找不到符号
    public int calculateTotalDownloads(List<Order> orders) {
                                       ^
  符号:   类 List
  位置: 类 DigitalItem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OLRS_sample5\src\FJC.java:123: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OLRS_sample5\src\FJC.java:130: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OLRS_sample5\src\FJC.java:127: 错误: 找不到符号
        this.itemLines = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Order
4 个错误
=== END COMPILE LOG ===*/
