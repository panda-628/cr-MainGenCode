import java.util.ArrayList;
import java.util.List;

/**
 * Represents the status of a library item.
 */
enum ItemStatus {
    AVAILABLE, HOLD, LOAN
}

/**
 * Represents the status of an order.
 */
enum OrderStatus {
    PENDING, COMPLETED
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
 * Represents the distribution option for a digital item.
 */
enum DigitalOption {
    DOWNLOADABLE, DISC
}

/**
 * Abstract class representing a library item.
 */
abstract class LibraryItem {
    private String id;
    private ItemStatus status;

public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }
    public LibraryItem(String id) {
        this.id = id;
        this.status = ItemStatus.AVAILABLE;
    }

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

    /**
     * Determines if the item is physical (print book or disc).
     * @return true if physical, false otherwise
     */
    public abstract boolean isPhysical();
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

    @Override
    public boolean isPhysical() {
        return format == BookFormat.PRINT;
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

    @Override
    public boolean isPhysical() {
        return option == DigitalOption.DISC;
    }
}

/**
 * Represents a customer of the library.
 */
class Customer {
    private String id;
    private List<Order> orders = new ArrayList<>();

public Customer() {
    }
    public Customer(String id) {
        this.id = id;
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

    public void addOrder(Order order) {
        if (!orders.contains(order)) {
            orders.add(order);
            order.setCustomer(this);
        }
    }

    public void removeOrder(Order order) {
        if (orders.remove(order)) {
            order.setCustomer(null);
        }
    }
}

/**
 * Represents an order line within an order.
 */
class OrderLine {
    private LibraryItem item;
    private int quantity;
    private Order order;

public OrderLine() {
    }
    public OrderLine(LibraryItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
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

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

/**
 * Represents a customer order.
 */
class Order {
    private String id;
    private OrderStatus status;
    private Customer customer;
    private List<OrderLine> orderLines = new ArrayList<>();

    public Order(String id) {
        this.id = id;
        this.status = OrderStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer previousCustomer = this.customer;
        this.customer = customer;
        
        if (previousCustomer != null) {
            previousCustomer.removeOrder(this);
        }
        if (customer != null) {
            customer.addOrder(this);
        }
    }

    public List<OrderLine> getOrderLines() {
        return orderLines;
    }

    public void addOrderLine(OrderLine orderLine) {
        if (!orderLines.contains(orderLine)) {
            orderLines.add(orderLine);
            orderLine.setOrder(this);
        }
    }

    public void removeOrderLine(OrderLine orderLine) {
        if (orderLines.remove(orderLine)) {
            orderLine.setOrder(null);
        }
    }

    /**
     * Add a new item line to this order.
     * Preconditions: Order must be PENDING, item must be AVAILABLE, 
     * and no duplicate item line exists.
     * If successful, physical items (print/disc) are set to HOLD status.
     * 
     * @param item Library item to add
     * @param quantity Quantity of the item
     * @return true if added successfully, false if validation fails
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        // Validate order status
        if (status != OrderStatus.PENDING) {
            return false;
        }
        
        // Validate item status
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        
        // Check for duplicate item
        for (OrderLine line : orderLines) {
            if (line.getItem().equals(item)) {
                return false;
            }
        }
        
        // Create and add the order line
        OrderLine newLine = new OrderLine(item, quantity);
        addOrderLine(newLine);
        
        // Update physical items to HOLD status
        if (item.isPhysical()) {
            item.setStatus(ItemStatus.HOLD);
        }
        
        return true;
    }

    /**
     * Remove an item line from this order.
     * Only allowed for PENDING orders. Resets HOLD status for physical items.
     * 
     * @param orderLine Item line to remove
     * @return Updated count of item lines if successful, -1 if order is completed
     */
    public int removeItemLine(OrderLine orderLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        
        // Remove the item line
        removeOrderLine(orderLine);
        LibraryItem item = orderLine.getItem();
        
        // Reset physical items to AVAILABLE if currently HOLD
        if (item.isPhysical() && item.getStatus() == ItemStatus.HOLD) {
            item.setStatus(ItemStatus.AVAILABLE);
        }
        
        return orderLines.size();
    }

    /**
     * Complete this order and update item statuses.
     * Changes status to COMPLETED and updates physical items to LOAN status.
     */
    public void completeOrder() {
        status = OrderStatus.COMPLETED;
        
        for (OrderLine line : orderLines) {
            LibraryItem item = line.getItem();
            if (item.isPhysical() && item.getStatus() == ItemStatus.HOLD) {
                item.setStatus(ItemStatus.LOAN);
            }
        }
    }
}

/**
 * Manages library operations and order processing.
 */
class LibrarySystem {
    private List<Order> allOrders = new ArrayList<>();
    
public LibrarySystem() {
    }
    public void addOrder(Order order) {
        if (!allOrders.contains(order)) {
            allOrders.add(order);
        }
    }
    
    public void removeOrder(Order order) {
        allOrders.remove(order);
    }

    /**
     * Calculate total downloads for a specific audio digital item.
     * Only counts downloadable items in COMPLETED orders.
     * 
     * @param audioItem The audio item to calculate downloads for
     * @return Total download count, 0 if no downloads found
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        // Validate item type and option
        if (audioItem.getType() != DigitalType.AUDIO || 
            audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        
        int totalDownloads = 0;
        for (Order order : allOrders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderLine line : order.getOrderLines()) {
                    if (line.getItem().equals(audioItem)) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Count completed orders containing print-format book items.
     * 
     * @return Number of orders containing print books
     */
    public int countCompletedPrintOrders() {
        int count = 0;
        for (Order order : allOrders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderLine line : order.getOrderLines()) {
                    LibraryItem item = line.getItem();
                    if (item instanceof BookItem) {
                        BookItem book = (BookItem) item;
                        if (book.getFormat() == BookFormat.PRINT) {
                            count++;
                            break; // Count order only once
                        }
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:07:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
