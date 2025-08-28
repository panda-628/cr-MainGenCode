import java.util.ArrayList;
import java.util.List;

 enum OrderStatus {
    PENDING,
    COMPLETED
}

 enum ItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

 enum BookType {
    EBOOK,
    PRINT
}

 enum DigitalFormat {
    AUDIO,
    VIDEO
}

 enum DigitalOption {
    DOWNLOADABLE,
    DISC
}

 class Customer {
    private List<Order> orders = new ArrayList<>();

public Customer() {
    }
    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void addOrder(Order order) {
        if (!orders.contains(order)) {
            orders.add(order);
            order.setCustomer(this);
        }
    }

    public void removeOrder(Order order) {
        orders.remove(order);
        order.setCustomer(null);
    }
}

 class Order {
    private Customer customer;
    private List<ItemLine> itemLines = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDING;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Add a new item line to this order.
     * Preconditions: Order must be in PENDING status; library item must be AVAILABLE; 
     * no existing item line for same library item. For PRINT books or DISC digital items, 
     * updates item status to HOLD. Other items remain AVAILABLE.
     * 
     * @param item LibraryItem to add to order
     * @param quantity Quantity of the item
     * @return true if item line added, false if validation fails
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine line : itemLines) {
            if (line.getItem().equals(item)) {
                return false;
            }
        }
        
        ItemLine newLine = new ItemLine();
        newLine.setItem(item);
        newLine.setQuantity(quantity);
        newLine.setOrder(this);
        itemLines.add(newLine);
        
        if (item instanceof BookItem) {
            BookItem bookItem = (BookItem) item;
            if (bookItem.getType() == BookType.PRINT) {
                item.setStatus(ItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) item;
            if (digitalItem.getOption() == DigitalOption.DISC) {
                item.setStatus(ItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Remove an item line associated with specified library item from this order.
     * Resets PRINT/DISC items from HOLD to AVAILABLE. Returns updated line count.
     * 
     * @param item LibraryItem to remove from order
     * @return Updated count of item lines; -1 if order is COMPLETED
     */
    public int removeItemLine(LibraryItem item) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        
        ItemLine toRemove = null;
        for (ItemLine line : itemLines) {
            if (line.getItem().equals(item)) {
                toRemove = line;
                break;
            }
        }
        
        if (toRemove != null) {
            itemLines.remove(toRemove);
            toRemove.setOrder(null);
            
            if (item.getStatus() == ItemStatus.HOLD) {
                if (item instanceof BookItem) {
                    BookItem bookItem = (BookItem) item;
                    if (bookItem.getType() == BookType.PRINT) {
                        item.setStatus(ItemStatus.AVAILABLE);
                    }
                } else if (item instanceof DigitalItem) {
                    DigitalItem digitalItem = (DigitalItem) item;
                    if (digitalItem.getOption() == DigitalOption.DISC) {
                        item.setStatus(ItemStatus.AVAILABLE);
                    }
                }
            }
        }
        return itemLines.size();
    }

    /**
     * Mark order as COMPLETED and update PRINT/DISC items from HOLD to LOAN.
     */
    public void completeOrder() {
        if (this.status != OrderStatus.PENDING) {
            return;
        }
        this.status = OrderStatus.COMPLETED;
        
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getItem();
            if (item.getStatus() == ItemStatus.HOLD) {
                if (item instanceof BookItem) {
                    BookItem bookItem = (BookItem) item;
                    if (bookItem.getType() == BookType.PRINT) {
                        item.setStatus(ItemStatus.LOAN);
                    }
                } else if (item instanceof DigitalItem) {
                    DigitalItem digitalItem = (DigitalItem) item;
                    if (digitalItem.getOption() == DigitalOption.DISC) {
                        item.setStatus(ItemStatus.LOAN);
                    }
                }
            }
        }
    }
}

 class ItemLine {
    private Order order;
    private LibraryItem item;
    private int quantity;

public ItemLine() {
    }
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

public abstract class LibraryItem {
    private ItemStatus status = ItemStatus.AVAILABLE;

public LibraryItem() {
    }
    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }
}

 class BookItem extends LibraryItem {
    private BookType type;

public BookItem() {
    }
    public BookType getType() {
        return type;
    }

    public void setType(BookType type) {
        this.type = type;
    }
}

 class DigitalItem extends LibraryItem {
    private DigitalFormat format;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalFormat getFormat() {
        return format;
    }

    public void setFormat(DigitalFormat format) {
        this.format = format;
    }

    public DigitalOption getOption() {
        return option;
    }

    public void setOption(DigitalOption option) {
        this.option = option;
    }
}

 class OnlineLibrarySystem {
    private List<Order> orders = new ArrayList<>();

public OnlineLibrarySystem() {
    }
    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    /**
     * Calculate total downloads for a specific AUDIO digital item.
     * Only counts DOWNLOADABLE items from COMPLETED orders.
     * 
     * @param audioItem Audio digital item to calculate downloads for
     * @return Total download count (sum of quantities)
     */
    public int calculateTotalDownloadsForAudioItem(DigitalItem audioItem) {
        int total = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    LibraryItem item = line.getItem();
                    if (item.equals(audioItem) && 
                        audioItem.getOption() == DigitalOption.DOWNLOADABLE) {
                        total += line.getQuantity();
                    }
                }
            }
        }
        return total;
    }

    /**
     * Count COMPLETED orders containing at least one PRINT-format book item.
     * 
     * @return Total count of qualifying orders
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                boolean hasPrintBook = false;
                for (ItemLine line : order.getItemLines()) {
                    LibraryItem item = line.getItem();
                    if (item instanceof BookItem) {
                        BookItem bookItem = (BookItem) item;
                        if (bookItem.getType() == BookType.PRINT) {
                            hasPrintBook = true;
                            break;
                        }
                    }
                }
                if (hasPrintBook) {
                    count++;
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:55:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample4\src\FJC.java:225: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
