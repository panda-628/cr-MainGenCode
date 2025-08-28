import java.util.ArrayList;
import java.util.List;

/**
 * Represents the status of an order.
 */
enum OrderStatus {
    PENDING, COMPLETED
}

/**
 * Represents the status of a library item.
 */
enum ItemStatus {
    AVAILABLE, HOLD, LOAN
}

/**
 * Represents the format of a book item.
 */
enum BookFormat {
    EBOOK, PRINT
}

/**
 * Represents the type of a digital item.
 */
enum DigitalType {
    AUDIO, VIDEO
}

/**
 * Represents the distribution option for digital items.
 */
enum DigitalOption {
    DOWNLOADABLE, DISC
}

/**
 * Represents a customer in the Online Library System.
 */
class Customer {
    private String id;
    private String name;
    private List<Order> orders = new ArrayList<>();

public Customer() {
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }

    /**
     * Adds an order to the customer's list of orders.
     * @param order The order to add
     */
    public void addOrder(Order order) {
        if (order != null && !orders.contains(order)) {
            orders.add(order);
            order.setCustomer(this);
        }
    }

    /**
     * Removes an order from the customer's list of orders.
     * @param order The order to remove
     */
    public void removeOrder(Order order) {
        if (order != null && orders.contains(order)) {
            orders.remove(order);
            order.setCustomer(null);
        }
    }
}

/**
 * Represents an order placed by a customer.
 */
class Order {
    private String id;
    private OrderStatus status;
    private Customer customer;
    private List<ItemLine> itemLines = new ArrayList<>();
    private static List<Order> allOrders = new ArrayList<>();

    public Order(String id) {
        this.id = id;
        this.status = OrderStatus.PENDING;
        allOrders.add(this);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { 
        if (this.customer != null) {
            this.customer.removeOrder(this);
        }
        this.customer = customer;
        if (customer != null && !customer.getOrders().contains(this)) {
            customer.addOrder(this);
        }
    }
    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }

    /**
     * Adds a new item line to the order.
     * Preconditions: 
     *   - Order must be in PENDING status
     *   - Library item must be AVAILABLE
     *   - No duplicate item line exists for the same library item
     * 
     * @param itemLine The item line to add
     * @return true if item line added successfully, false otherwise
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }

        LibraryItem item = itemLine.getItem();
        if (item == null || item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getItem().equals(item)) {
                return false;
            }
        }

        itemLines.add(itemLine);
        itemLine.setOrder(this);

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
     * Removes an item line from the order.
     * Precondition: Order must be in PENDING status
     * 
     * @param itemLine The item line to remove
     * @return Updated count of item lines if successful, -1 if order is not pending
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }

        if (itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getItem();
            if (item != null) {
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
            }
            itemLine.setOrder(null);
        }

        return itemLines.size();
    }

    /**
     * Completes the order and updates item statuses.
     * Updates order status to COMPLETED and changes HOLD items to LOAN.
     */
    public void completeOrder() {
        if (this.status == OrderStatus.COMPLETED) {
            return;
        }

        this.status = OrderStatus.COMPLETED;

        for (ItemLine line : itemLines) {
            LibraryItem item = line.getItem();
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
     * Counts all completed orders that include print-format book items.
     * 
     * @return Total count of completed orders with print books
     */
    public static int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : allOrders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    LibraryItem item = line.getItem();
                    if (item instanceof BookItem) {
                        BookItem book = (BookItem) item;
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

/**
 * Represents a line item in an order.
 */
class ItemLine {
    private String id;
    private int quantity;
    private Order order;
    private LibraryItem item;

public ItemLine() {
    }
    public ItemLine(String id, int quantity, LibraryItem item) {
        this.id = id;
        this.quantity = quantity;
        setItem(item);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { 
        if (this.order == order) {
            return;
        }
        Order previousOrder = this.order;
        this.order = order;
        if (previousOrder != null) {
            previousOrder.getItemLines().remove(this);
        }
        if (order != null && !order.getItemLines().contains(this)) {
            order.getItemLines().add(this);
        }
    }
    public LibraryItem getItem() { return item; }
    public void setItem(LibraryItem item) {
        if (this.item == item) {
            return;
        }
        LibraryItem previousItem = this.item;
        this.item = item;
        if (previousItem != null) {
            previousItem.removeItemLine(this);
        }
        if (item != null) {
            item.addItemLine(this);
        }
    }
}

/**
 * Abstract base class for library items.
 */
abstract class LibraryItem {
    private String id;
    private ItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }
    public LibraryItem(String id) {
        this.id = id;
        this.status = ItemStatus.AVAILABLE;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }
    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }

    /**
     * Adds an item line to the library item.
     * @param itemLine The item line to add
     */
    public void addItemLine(ItemLine itemLine) {
        if (itemLine != null && !itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
            if (itemLine.getItem() != this) {
                itemLine.setItem(this);
            }
        }
    }

    /**
     * Removes an item line from the library item.
     * @param itemLine The item line to remove
     */
    public void removeItemLine(ItemLine itemLine) {
        if (itemLine != null && itemLines.contains(itemLine)) {
            itemLines.remove(itemLine);
            if (itemLine.getItem() == this) {
                itemLine.setItem(null);
            }
        }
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

    // Getters and setters
    public BookFormat getFormat() { return format; }
    public void setFormat(BookFormat format) { this.format = format; }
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

    // Getters and setters
    public DigitalType getType() { return type; }
    public void setType(DigitalType type) { this.type = type; }
    public DigitalOption getOption() { return option; }
    public void setOption(DigitalOption option) { this.option = option; }

    /**
     * Calculates the total downloads for this audio digital item.
     * Only counts downloads from completed orders with downloadable option.
     * 
     * @return Total download count
     */
    public int getTotalDownloads() {
        if (this.type != DigitalType.AUDIO || this.option != DigitalOption.DOWNLOADABLE) {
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
/*=== COMPILE LOG ===
2025-06-30 20:07:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
