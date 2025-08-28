import java.util.*;

// Enumerations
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

// LibraryItem hierarchy
abstract class LibraryItem {
    private String id;
    private ItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }

    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
            if (itemLine.getLibraryItem() != this) {
                itemLine.setLibraryItem(this);
            }
        }
    }

    public void removeItemLine(ItemLine itemLine) {
        if (itemLines.remove(itemLine)) {
            if (itemLine.getLibraryItem() == this) {
                itemLine.setLibraryItem(null);
            }
        }
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return Collections.unmodifiableList(itemLines);
    }
}

class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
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
     * Only considers completed orders where item is downloadable.
     * 
     * @return Total download count (0 if not audio/downloadable)
     */
    public int calculateTotalDownloads() {
        if (this.type != DigitalType.AUDIO || this.option != DigitalOption.DOWNLOADABLE) {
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
}

// ItemLine class
class ItemLine {
    private String id;
    private Order order;
    private LibraryItem libraryItem;
    private int quantity;

    // Maintain bidirectional relationships
public ItemLine() {
    }
    public void setOrder(Order order) {
        if (this.order == order) {
            return;
        }
        Order oldOrder = this.order;
        this.order = order;
        if (oldOrder != null) {
            oldOrder.removeItemLine(this);
        }
        if (order != null && !order.getItemLines().contains(this)) {
            order.addItemLine(this);
        }
    }

    public void setLibraryItem(LibraryItem item) {
        if (this.libraryItem == item) {
            return;
        }
        LibraryItem oldItem = this.libraryItem;
        this.libraryItem = item;
        if (oldItem != null) {
            oldItem.removeItemLine(this);
        }
        if (item != null && !item.getItemLines().contains(this)) {
            item.addItemLine(this);
        }
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

// Order class
class Order {
    private String id;
    private Customer customer;
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public Order() {
        this.status = OrderStatus.PENDING;
    }

    // Maintain bidirectional relationships
    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer oldCustomer = this.customer;
        this.customer = customer;
        if (oldCustomer != null) {
            oldCustomer.removeOrder(this);
        }
        if (customer != null && !customer.getOrders().contains(this)) {
            customer.addOrder(this);
        }
    }

    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
            if (itemLine.getOrder() != this) {
                itemLine.setOrder(this);
            }
        }
    }

    public void removeItemLine(ItemLine itemLine) {
        if (itemLines.remove(itemLine)) {
            if (itemLine.getOrder() == this) {
                itemLine.setOrder(null);
            }
        }
    }

    /**
     * Add new item line to order.
     * Preconditions: 
     *   - Order must be PENDING
     *   - Library item must be AVAILABLE
     *   - No duplicate item lines (same library item)
     * Actions:
     *   - For PRINT books/DISC items: change status to HOLD
     *   - Others keep AVAILABLE status
     * 
     * @param itemLine Item line to add
     * @return true if added, false if validation fails
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }

        LibraryItem item = itemLine.getLibraryItem();
        if (item == null || item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == item) {
                return false; // Duplicate item
            }
        }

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

        this.addItemLine(itemLine);
        return true;
    }

    /**
     * Remove item line from order.
     * Precondition: Order must be PENDING
     * Actions:
     *   - For PRINT books/DISC items in HOLD status: reset to AVAILABLE
     *   - Others retain original status
     * 
     * @param itemLine Item line to remove
     * @return Updated item line count, or -1 if order is completed
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }

        if (!itemLines.contains(itemLine)) {
            return itemLines.size();
        }

        LibraryItem item = itemLine.getLibraryItem();
        this.removeItemLine(itemLine);

        if (item != null && item.getStatus() == ItemStatus.HOLD) {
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

        return itemLines.size();
    }

    /**
     * Complete order processing.
     * Actions:
     *   - Update status to COMPLETED
     *   - For PRINT books/DISC items: change status from HOLD to LOAN
     */
    public void completeOrder() {
        if (this.status != OrderStatus.PENDING) {
            return;
        }

        this.status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item != null && item.getStatus() == ItemStatus.HOLD) {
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

    /**
     * Count completed orders containing print-format books.
     * 
     * @param orders Collection of orders to search
     * @return Count of matching orders
     */
    public static int countCompletedOrdersWithPrintBooks(Collection<Order> orders) {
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

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<ItemLine> getItemLines() {
        return Collections.unmodifiableList(itemLines);
    }
}

// Customer class
class Customer {
    private String id;
    private String name;
    private List<Order> orders = new ArrayList<>();

public Customer() {
    }
    public void addOrder(Order order) {
        if (!orders.contains(order)) {
            orders.add(order);
            if (order.getCustomer() != this) {
                order.setCustomer(this);
            }
        }
    }

    public void removeOrder(Order order) {
        if (orders.remove(order)) {
            if (order.getCustomer() == this) {
                order.setCustomer(null);
            }
        }
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:56:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample3\src\FJC.java:245: 错误: 已在类 Order中定义了方法 addItemLine(ItemLine)
    public boolean addItemLine(ItemLine itemLine) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OLRS_sample3\src\FJC.java:287: 错误: 已在类 Order中定义了方法 removeItemLine(ItemLine)
    public int removeItemLine(ItemLine itemLine) {
               ^
2 个错误
=== END COMPILE LOG ===*/
