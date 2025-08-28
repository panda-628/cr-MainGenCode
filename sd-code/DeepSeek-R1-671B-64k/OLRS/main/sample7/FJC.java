import java.util.ArrayList;
import java.util.List;

enum OrderStatus {
    PENDING, COMPLETED
}

enum ItemStatus {
    AVAILABLE, HOLD, LOAN
}

enum BookFormat {
    EBOOK, PRINT
}

enum DigitalType {
    AUDIO, VIDEO
}

enum DigitalOption {
    DOWNLOADABLE, DISC
}

class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public Order() {
        this.status = OrderStatus.PENDING;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Add a new item line to this order.
     * Preconditions: 
     *   - Order must be in PENDING status
     *   - Library item must be AVAILABLE
     *   - No existing item line with same library item
     * Action: 
     *   - For PRINT books or DISC digital items, set status to HOLD
     *   - Other items remain AVAILABLE
     * @param item Library item to add
     * @param quantity Quantity of the item
     * @return true if item line added, false if validation fails
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) {
                return false;
            }
        }

        ItemLine newLine = new ItemLine(quantity, item);
        newLine.setOrder(this);
        itemLines.add(newLine);

        if (item instanceof BookItem) {
            BookItem book = (BookItem) item;
            if (book.getFormat() == BookFormat.PRINT) {
                item.setStatus(ItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) item;
            if (digital.getOption() == DigitalOption.DISC) {
                item.setStatus(ItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Remove an item line from this order.
     * Precondition: Order must be in PENDING status
     * Action:
     *   - Remove specified item line
     *   - Reset PRINT/DISC items from HOLD to AVAILABLE
     *   - Other items retain their status
     * @param line Item line to remove
     * @return Updated item line count after removal, or -1 if order is not pending
     */
    public int removeItemLine(ItemLine line) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        if (!itemLines.remove(line)) {
            return itemLines.size();
        }

        LibraryItem item = line.getLibraryItem();
        if (item.getStatus() == ItemStatus.HOLD) {
            if (item instanceof BookItem) {
                BookItem book = (BookItem) item;
                if (book.getFormat() == BookFormat.PRINT) {
                    item.setStatus(ItemStatus.AVAILABLE);
                }
            } else if (item instanceof DigitalItem) {
                DigitalItem digital = (DigitalItem) item;
                if (digital.getOption() == DigitalOption.DISC) {
                    item.setStatus(ItemStatus.AVAILABLE);
                }
            }
        }
        
        line.setItem(null);
        return itemLines.size();
    }

    /**
     * Complete this order and update associated items.
     * Action:
     *   - Update order status to COMPLETED
     *   - Change PRINT/DISC items from HOLD to LOAN
     */
    public void completeOrder() {
        if (status != OrderStatus.PENDING) {
            return;
        }
        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == ItemStatus.HOLD) {
                if (item instanceof BookItem) {
                    BookItem book = (BookItem) item;
                    if (book.getFormat() == BookFormat.PRINT) {
                        item.setStatus(ItemStatus.LOAN);
                    }
                } else if (item instanceof DigitalItem) {
                    DigitalItem digital = (DigitalItem) item;
                    if (digital.getOption() == DigitalOption.DISC) {
                        item.setStatus(ItemStatus.LOAN);
                    }
                }
            }
        }
    }
}

class ItemLine {
    private int quantity;
    private Order order;
    private LibraryItem libraryItem;

    public ItemLine() {}

    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        setLibraryItem(libraryItem);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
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
}

abstract class LibraryItem {
    private ItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void addItemLine(ItemLine line) {
        if (!itemLines.contains(line)) {
            itemLines.add(line);
        }
    }

    public void removeItemLine(ItemLine line) {
        itemLines.remove(line);
    }
}

class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
    }
    public BookItem(BookFormat format) {
        this.format = format;
    }

    public BookFormat getFormat() {
        return format;
    }

    public void setFormat(BookFormat format) {
        this.format = format;
    }
}

class DigitalItem extends LibraryItem {
    private DigitalType type;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(DigitalType type, DigitalOption option) {
        this.type = type;
        this.option = option;
    }

    public DigitalType getType() {
        return type;
    }

    public void setType(DigitalType type) {
        this.type = type;
    }

    public DigitalOption getOption() {
        return option;
    }

    public void setOption(DigitalOption option) {
        this.option = option;
    }

    /**
     * Calculate total downloads for this audio digital item.
     * Only includes:
     *   - Completed orders
     *   - DOWNLOADABLE option items
     * @return Total download quantity, or 0 if not applicable
     */
    public int calculateTotalDownloads() {
        if (type != DigitalType.AUDIO || option != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        
        int total = 0;
        for (ItemLine line : getItemLines()) {
            Order order = line.getOrder();
            if (order != null && order.getStatus() == OrderStatus.COMPLETED) {
                total += line.getQuantity();
            }
        }
        return total;
    }
}

class LibrarySystem {
    private List<Order> orders = new ArrayList<>();

public LibrarySystem() {
    }
    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    /**
     * Count completed orders containing PRINT book items.
     * @return Number of qualifying orders
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem) {
                        BookItem book = (BookItem) line.getLibraryItem();
                        if (book.getFormat() == BookFormat.PRINT) {
                            count++;
                            break;
                        }
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:55:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample7\src\FJC.java:125: 错误: 找不到符号
        line.setItem(null);
            ^
  符号:   方法 setItem(<空值>)
  位置: 类型为ItemLine的变量 line
1 个错误
=== END COMPILE LOG ===*/
