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

import java.util.ArrayList;
import java.util.List;

 class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines);
    }

    /**
     * Adds a new item line to the order.
     * Preconditions: The order must be in PENDING status; the library item must be AVAILABLE.
     * Ensures no duplicate item line (same library item) exists. For print book or disc digital items,
     * the library item's status is set to HOLD; otherwise, remains AVAILABLE.
     *
     * @param itemLine the item line to add
     * @return true if the item line was added, false if validation fails
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }

        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(libraryItem)) {
                return false;
            }
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);

        if (libraryItem instanceof BookItem) {
            BookItem book = (BookItem) libraryItem;
            if (book.getType() == BookItemType.PRINT_FORMAT) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) libraryItem;
            if (digital.getOption() == DigitalItemOption.DISC) {
                libraryItem.setStatus(LibraryItemStatus.HOLD);
            }
        }

        return true;
    }

    /**
     * Removes an item line from the order if it is in PENDING status.
     * Resets the library item's status to AVAILABLE if it was HOLD and applicable.
     *
     * @param itemLine the item line to remove
     * @return the updated count of item lines if successful; -1 if order is not PENDING
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }

        boolean removed = itemLines.remove(itemLine);
        if (!removed) {
            return itemLines.size();
        }

        itemLine.setOrder(null);
        LibraryItem libraryItem = itemLine.getLibraryItem();

        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
            if (libraryItem instanceof BookItem) {
                BookItem book = (BookItem) libraryItem;
                if (book.getType() == BookItemType.PRINT_FORMAT) {
                    libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digital = (DigitalItem) libraryItem;
                if (digital.getOption() == DigitalItemOption.DISC) {
                    libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }

        return itemLines.size();
    }

    /**
     * Handles the order by updating its status to COMPLETED and modifying the library items' statuses.
     * For applicable items (print books or disc digital items) in HOLD status, updates to LOAN.
     */
    public void handleOrder() {
        setStatus(OrderStatus.COMPLETED);

        for (ItemLine line : itemLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                boolean shouldLoan = false;

                if (libraryItem instanceof BookItem) {
                    BookItem book = (BookItem) libraryItem;
                    if (book.getType() == BookItemType.PRINT_FORMAT) {
                        shouldLoan = true;
                    }
                } else if (libraryItem instanceof DigitalItem) {
                    DigitalItem digital = (DigitalItem) libraryItem;
                    if (digital.getOption() == DigitalItemOption.DISC) {
                        shouldLoan = true;
                    }
                }

                if (shouldLoan) {
                    libraryItem.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts the total instances of print format book items in this completed order.
     *
     * @return the total count of print book items in the order if completed; 0 otherwise
     */
    public int countPrintBookItemAppears() {
        if (status != OrderStatus.COMPLETED) {
            return 0;
        }

        int count = 0;
        for (ItemLine line : itemLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem book = (BookItem) libraryItem;
                if (book.getType() == BookItemType.PRINT_FORMAT) {
                    count += line.getQuantity();
                }
            }
        }
        return count;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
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

public abstract class LibraryItem {
    private LibraryItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }

    public void addItemLine(ItemLine line) {
        itemLines.add(line);
    }

    public void removeItemLine(ItemLine line) {
        itemLines.remove(line);
    }

    public List<ItemLine> getItemLines() {
        return new ArrayList<>(itemLines);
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
     *
     * @return the total download count
     */
    public int calculateTotalDownloads() {
        int total = 0;
        for (ItemLine line : getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
                if (this.getType() == DigitalItemType.AUDIO && this.getOption() == DigitalItemOption.DOWNLOADABLE) {
                    total += line.getQuantity();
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
/*=== COMPILE LOG ===
2025-06-27 12:28:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample6\src\FJC.java:21: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample6\src\FJC.java:22: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample6\src\FJC.java:211: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample6\src\FJC.java:212: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
4 个错误
=== END COMPILE LOG ===*/
