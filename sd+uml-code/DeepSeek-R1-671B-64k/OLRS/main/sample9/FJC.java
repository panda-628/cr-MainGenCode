// Enums
enum OrderStatus {
    PENDING, COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
}

enum BookItemType {
    EBOOK, PRINT_FORMAT
}

enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

enum DigitalItemType {
    AUDIO, VIDEO
}

// Classes
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class LibraryItem {
    private LibraryItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return Collections.unmodifiableList(itemLines);
    }

    void addItemLine(ItemLine itemLine) {
        itemLines.add(itemLine);
    }

    void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
    }
}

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

    /**
     * Calculates the total downloads for this audio digital item in completed orders with downloadable option.
     * @return Total download count (sum of quantities) if conditions met, otherwise 0.
     */
    public int calculateTotalDownloads() {
        if (this.type != DigitalItemType.AUDIO || this.option != DigitalItemOption.DOWNLOADABLE) {
            return 0;
        }
        int total = 0;
        for (ItemLine line : this.getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
                total += line.getQuantity();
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

 class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;
    private Order order;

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
        if (this.libraryItem != null) {
            this.libraryItem.removeItemLine(this);
        }
        this.libraryItem = libraryItem;
        if (this.libraryItem != null) {
            this.libraryItem.addItemLine(this);
        }
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

import java.util.ArrayList;
import java.util.List;

 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    /**
     * Adds an item line to the order after validating preconditions (pending status, item availability, no duplicates).
     * Updates item status to HOLD for print/disc items.
     * @param itemLine ItemLine to add
     * @return true if added successfully, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) return false;
        LibraryItem item = itemLine.getLibraryItem();
        if (item == null || item.getStatus() != LibraryItemStatus.AVAILABLE) return false;

        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem().equals(item)) return false;
        }

        boolean setHold = false;
        if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
            setHold = true;
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
            setHold = true;
        }

        if (setHold) item.setStatus(LibraryItemStatus.HOLD);
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        return true;
    }

    /**
     * Counts total print book items in this completed order.
     * @return Sum of quantities of print books if order is completed, else 0
     */
    public int countPrintBookItemAppears() {
        if (this.status != OrderStatus.COMPLETED) return 0;
        int count = 0;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                count += line.getQuantity();
            }
        }
        return count;
    }

    /**
     * Removes item line from pending order and resets item status if applicable.
     * @param itemLine ItemLine to remove
     * @return New item count if successful, -1 otherwise
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING || !itemLines.contains(itemLine)) return -1;
        itemLines.remove(itemLine);
        itemLine.setOrder(null);

        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() == LibraryItemStatus.HOLD) {
            boolean resetStatus = false;
            if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                resetStatus = true;
            } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                resetStatus = true;
            }
            if (resetStatus) item.setStatus(LibraryItemStatus.AVAILABLE);
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates eligible items from HOLD to LOAN status.
     */
    public void handleOrder() {
        this.setStatus(OrderStatus.COMPLETED);
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                boolean setLoan = false;
                if (item instanceof BookItem && ((BookItem) item).getType() == BookItemType.PRINT_FORMAT) {
                    setLoan = true;
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalItemOption.DISC) {
                    setLoan = true;
                }
                if (setLoan) item.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    // Getters and setters
    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:27:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample9\src\FJC.java:23: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample9\src\FJC.java:24: 错误: 需要 class、interface、enum 或 record
import java.util.Collections;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample9\src\FJC.java:25: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample9\src\FJC.java:139: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample9\src\FJC.java:140: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
5 个错误
=== END COMPILE LOG ===*/
