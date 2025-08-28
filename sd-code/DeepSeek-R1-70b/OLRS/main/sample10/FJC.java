/**
 * Represents a customer in the Online Library System.
 */
class Customer {
    private String id;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.orders = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }
}

/**
 * Represents an order in the Online Library System.
 */
class Order {
    private String id;
    private Customer customer;
    private List<OrderItem> orderItems;
    private OrderStatus status;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Adds a new item line to the order if all preconditions are met.
     *
     * @param itemLine The item line to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addOrderItem(OrderItem itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        if (orderItems.stream().anyMatch(oi -> oi.getLibraryItem().getId().equals(item.getId()))) {
            return false;
        }

        this.orderItems.add(itemLine);
        if (item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) {
            item.setStatus(LibraryItemStatus.HOLD);
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
            item.setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     *
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeOrderItem(OrderItem itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        boolean removed = this.orderItems.remove(itemLine);
        if (removed) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                item.setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
        return this.orderItems.size();
    }

    /**
     * Handles the order by marking it as completed and updating library items.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (OrderItem itemLine : this.orderItems) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) {
                item.setStatus(LibraryItemStatus.LOAN);
            } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
                item.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }
}

/**
 * Represents an item line in an order.
 */
class OrderItem {
    private LibraryItem libraryItem;
    private int quantity;

public OrderItem() {
    }
    public OrderItem(LibraryItem libraryItem, int quantity) {
        this.libraryItem = libraryItem;
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    protected String id;
    protected LibraryItemStatus status;

public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
    }
    public LibraryItem(String id) {
        this.id = id;
        this.status = LibraryItemStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
    }
    public BookItem(String id, BookFormat format) {
        super(id);
        this.format = format;
    }

    public BookFormat getFormat() {
        return format;
    }

    public void setFormat(BookFormat format) {
        this.format = format;
    }
}

/**
 * Represents a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalType type;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(String id, DigitalType type, DigitalOption option) {
        super(id);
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
}

enum OrderStatus {
    PENDING, COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
}

enum BookFormat {
    eBook, PRINT
}

enum DigitalType {
    AUDIO, VIDEO
}

enum DigitalOption {
    DOWNLOADABLE, DISC
}

/**
 * Helper class to calculate total downloads for audio items.
 */
class DownloadCounter {
    /**
     * Calculates the total downloads for a specific audio digital item.
     *
     * @param audioItem The audio item to count downloads for.
     * @param orders   The list of orders to check.
     * @return The total number of downloads.
     */
public DownloadCounter() {
    }
    public static int calculateTotalDownloads(DigitalItem audioItem, List<Order> orders) {
        if (audioItem.getType() != DigitalType.AUDIO || audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderItem itemLine : order.getOrderItems()) {
                    if (itemLine.getLibraryItem().getId().equals(audioItem.getId())) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}

/**
 * Helper class to count completed orders with print books.
 */
class PrintBookCounter {
    /**
     * Counts all completed orders that include print-format book items.
     *
     * @param orders The list of orders to check.
     * @return The total number of completed orders with print books.
     */
public PrintBookCounter() {
    }
    public static int countPrintBookOrders(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderItem itemLine : order.getOrderItems()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) {
                        count++;
                        break;
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:03:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:6: 错误: 找不到符号
    private List<Order> orders;
            ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:21: 错误: 找不到符号
    public List<Order> getOrders() {
           ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:25: 错误: 找不到符号
    public void setOrders(List<Order> orders) {
                          ^
  符号:   类 List
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:40: 错误: 找不到符号
    private List<OrderItem> orderItems;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:66: 错误: 找不到符号
    public List<OrderItem> getOrderItems() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:70: 错误: 找不到符号
    public void setOrderItems(List<OrderItem> orderItems) {
                              ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:284: 错误: 找不到符号
    public static int calculateTotalDownloads(DigitalItem audioItem, List<Order> orders) {
                                                                     ^
  符号:   类 List
  位置: 类 DownloadCounter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:312: 错误: 找不到符号
    public static int countPrintBookOrders(List<Order> orders) {
                                           ^
  符号:   类 List
  位置: 类 PrintBookCounter
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:10: 错误: 找不到符号
        this.orders = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OLRS_sample10\src\FJC.java:46: 错误: 找不到符号
        this.orderItems = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 Order
10 个错误
=== END COMPILE LOG ===*/
