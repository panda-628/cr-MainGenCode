package online.library system;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system.
 */
 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Constructs an Order with a given status and empty item lines.
     */
    public Order(OrderStatus status, List<ItemLine> itemLines) {
        this.status = status;
        this.itemLines = itemLines;
    }

    /**
     * Retrieves the list of item lines in the order.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds an item line to the order.
     * Precondition: Order must be in PENDING status and library item must be available.
     * Postcondition: The item line is added to the order, and library item status is updated if necessary.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }

        Integer existingQuantity = getItemLines().stream()
                .filter(itemLine -> itemLine.getLibraryItem().equals(getLibraryItem()))
                .mapToInteger(itemLine::getQuantity)
                .findFirst();
        if (existingQuantity.isPresent()) {
            return false;
        }

        if (itemLine.getLibraryItem().getClass() == BookItemType.PRINT_FORMAT ||
                itemLine.getLibraryItem().getClass() == DigitalItemType.DISC) {
            setLibraryItemStatus(LibraryItemStatus.HOLD);
        }

        add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order.
     * Precondition: Order must be in PENDING status.
     * Postcondition: The item line is removed from the order, and library item status is reset if necessary.
     */
    public Integer removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }

        List<ItemLine> newItemLines = new ArrayList<>();
        for (ItemLine item : getItemLines()) {
            if (!item.equals(itemLine)) {
                newItemLines.add(item);
            }
        }
        setItemLines(newItemLines);

        if (itemLine.getLibraryItem().getClass() == BookItemType.PRINT_FORMAT ||
                itemLine.getLibraryItem().getClass() == DigitalItemType.DISC) {
            setLibraryItemStatus(LibraryItemStatus.AVAILABLE);
        }

        return itemLine.getQuantity();
    }

    /**
     * Handles the order completion by updating status and library item status.
     */
    public void handleOrder() {
        setStatus(OrderStatus.COMPLETED);
        if (getItemLines().stream()
                .filter(itemLine -> itemLine.getLibraryItem().getClass()
                        .equals(DigitalItemType.DISC) || itemLine.getLibraryItem().getClass().equals(BookItemType.PRINT_FORMAT))
                .findFirst() != null) {
            setLibraryItemStatus(LibraryItemStatus LOAN);
        }
    }

    /**
     * Retrieves the current status of the order.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the order.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

/**
 * Represents an item line associated with a library item.
 */
 class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    /**
     * Constructs an ItemLine with given quantity and library item.
     */
    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    /**
     * Retrieves the quantity of the item line.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the item line.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Retrieves the associated library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Sets the associated library item.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

/**
 * Represents a library item that can be checked out.
 */
public abstract class LibraryItem {
    private LibraryItemStatus status;

    /**
     * Retrieves the current status of the library item.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Sets the status of the library item.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item, which can be of print or eBook format.
 */
 class BookItem extends LibraryItem {
    private BookItemType type;

    /**
     * Constructs a BookItem with given type.
     */
    public BookItem(BookItemType type) {
        this.type = type;
    }

    /**
     * Retrieves the type of the book item.
     */
    public BookItemType getType() {
        return type;
    }

    /**
     * Sets the type of the book item.
     */
    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Represents a digital item, which can be audio or video and has an option.
 */
 class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    /**
     * Constructs a DigitalItem with given option and type.
     */
    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
        this.option = option;
        this.type = type;
    }

    /**
     * Retrieves the option of the digital item.
     */
    public DigitalItemOption getOption() {
        return option;
    }

    /**
     * Sets the option of the digital item.
     */
    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    /**
     * Retrieves the type of the digital item.
     */
    public DigitalItemType getType() {
        return type;
    }

    /**
     * Sets the type of the digital item.
     */
    public void setType(DigitalItemType type) {
        this.type = type;
    }
}

/**
 * Calculates the total downloads for a specific audio digital item.
 */
 class DigitalItem extends LibraryItem {
    private Integer totalDownloads;

    /**
     * Constructs a DigitalItem with given total downloads.
     */
    public DigitalItem(Integer totalDownloads) {
        this.totalDownloads = totalDownloads;
    }

    /**
     * Retrieves the total downloads for the digital item.
     */
    public Integer getTotalDownloads() {
        return totalDownloads;
    }

    /**
     * Sets the total downloads for the digital item.
     */
    public void setTotalDownloads(Integer totalDownloads) {
        this.totalDownloads = totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:1: 错误: 需要';'
package online.library system;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:90: 错误: 需要')'或','
            setLibraryItemStatus(LibraryItemStatus LOAN);
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:90: 错误: 不是语句
            setLibraryItemStatus(LibraryItemStatus LOAN);
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample10\src\FJC.java:90: 错误: 需要';'
            setLibraryItemStatus(LibraryItemStatus LOAN);
                                                       ^
4 个错误
=== END COMPILE LOG ===*/
