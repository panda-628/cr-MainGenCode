import java.util.*;

/**
 * Represents the status of an order.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Represents the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

/**
 * Represents the type of a book item.
 */
enum BookItemType {
    EBOOK,
    PRINT_FORMAT
}

/**
 * Represents the type of a digital item.
 */
enum DigitalItemType {
    AUDIO,
    VIDEO
}

/**
 * Represents the option for a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    /**
     * Creates an item line with a specific quantity and library item.
     * @param quantity The quantity of the item line.
     * @param libraryItem The library item associated with the item line.
     */
    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Gets the quantity of the item line.
     * @return The quantity of the item line.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item line.
     * @param quantity The new quantity of the item line.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the library item associated with the item line.
     * @return The library item associated with the item line.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Sets the library item associated with the item line.
     * @param libraryItem The new library item associated with the item line.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    private LibraryItemStatus status;

    /**
     * Creates a library item with a specific status.
     * @param status The status of the library item.
     */
    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    /**
     * Gets the status of the library item.
     * @return The status of the library item.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the library item.
     * @param status The new status of the library item.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

    /**
     * Creates a book item with a specific status and type.
     * @param status The status of the book item.
     * @param type The type of the book item.
     */
    public BookItem(LibraryItemStatus status, BookItemType type) {
        super(status);
        this.type = type;
    }

    /**
     * Gets the type of the book item.
     * @return The type of the book item.
     */
    public BookItemType getType() {
        return type;
    }

    /**
     * Sets the type of the book item.
     * @param type The new type of the book item.
     */
    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Represents a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Creates a digital item with a specific status, option, and type.
     * @param status The status of the digital item.
     * @param option The option of the digital item.
     * @param type The type of the digital item.
     */
    public DigitalItem(LibraryItemStatus status, DigitalItemOption option, DigitalItemType type) {
        super(status);
        this.option = option;
        this.type = type;
    }

    /**
     * Calculates the total downloads for the digital item.
     * @return The total download count.
     */
    public int calculateTotalDownloads() {
        // Implementation to calculate total downloads
        return 0;
    }

    /**
     * Gets the option of the digital item.
     * @return The option of the digital item.
     */
    public DigitalItemOption getOption() {
        return option;
    }

    /**
     * Sets the option of the digital item.
     * @param option The new option of the digital item.
     */
    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    /**
     * Gets the type of the digital item.
     * @return The type of the digital item.
     */
    public DigitalItemType getType() {
        return type;
    }

    /**
     * Sets the type of the digital item.
     * @param type The new type of the digital item.
     */
    public void setType(DigitalItemType type) {
        this.type = type;
    }
}

/**
 * Represents an order.
 */
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Creates an order with a specific status.
     * @param status The status of the order.
     */
    public Order(OrderStatus status) {
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Gets the item lines in the order.
     * @return The item lines in the order.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if the item line is added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (itemLines.stream().anyMatch(iline -> iline.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            return false;
        }
        if (itemLine.getLibraryItem() instanceof BookItem) {
            BookItem bookItem = (BookItem) itemLine.getLibraryItem();
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                bookItem.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (itemLine.getLibraryItem() instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) itemLine.getLibraryItem();
            if (digitalItem.getType() == DigitalItemType.DISC) {
                digitalItem.setStatus(LibraryItemStatus.HOLD);
            }
        }
        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines if the operation is successful, -1 otherwise.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status == OrderStatus.COMPLETED) {
            return -1;
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem.getStatus() == LibraryItemStatus.HOLD) {
                    bookItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem.getStatus() == LibraryItemStatus.HOLD) {
                    digitalItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Handles the order, updating its status to completed.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem.getStatus() == LibraryItemStatus.HOLD) {
                    bookItem.setStatus(LibraryItemStatus.LOAN);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem.getStatus() == LibraryItemStatus.HOLD) {
                    digitalItem.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Gets the status of the order.
     * @return The status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the order.
     * @param status The new status of the order.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:262: 错误: 找不到符号
            if (digitalItem.getType() == DigitalItemType.DISC) {
                                                        ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
1 个错误
=== END COMPILE LOG ===*/
