import java.util.ArrayList;
import java.util.List;

// Enums for system states
enum OrderStatus { PENDING, COMPLETED }
enum ItemStatus { AVAILABLE, HOLD, LOAN }
enum BookFormat { EBOOK, PRINT }
enum DigitalType { AUDIO, VIDEO }
enum DigitalOption { DOWNLOADABLE, DISC }

// Abstract library item class
abstract class LibraryItem {
    private String id;
    private String title;
    private ItemStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

public LibraryItem() {
    }
    public LibraryItem(String id, String title, ItemStatus status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }
    public List<ItemLine> getItemLines() { return itemLines; }
    
    /**
     * Adds an item line reference to this library item
     * @param itemLine The item line to add
     */
    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
        }
    }

    /**
     * Removes an item line reference from this library item
     * @param itemLine The item line to remove
     */
    public void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
    }
}

// Book item specialization
class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
    }
    public BookItem(String id, String title, ItemStatus status, BookFormat format) {
        super(id, title, status);
        this.format = format;
    }

    // Getters and setters
    public BookFormat getFormat() { return format; }
    public void setFormat(BookFormat format) { this.format = format; }
}

// Digital item specialization
class DigitalItem extends LibraryItem {
    private DigitalType type;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(String id, String title, ItemStatus status, DigitalType type, DigitalOption option) {
        super(id, title, status);
        this.type = type;
        this.option = option;
    }

    // Getters and setters
    public DigitalType getType() { return type; }
    public void setType(DigitalType type) { this.type = type; }
    public DigitalOption getOption() { return option; }
    public void setOption(DigitalOption option) { this.option = option; }
}

// Order-item relationship
class ItemLine {
    private Order order;
    private LibraryItem libraryItem;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(Order order, LibraryItem libraryItem, int quantity) {
        this.order = order;
        this.libraryItem = libraryItem;
        this.quantity = quantity;
        libraryItem.addItemLine(this);
    }

    // Getters and setters
    public Order getOrder() { return order; }
    public void setOrder(Order order) {
        if (this.order != null) {
            this.order.removeItemLine(this);
        }
        this.order = order;
        if (order != null) {
            order.addItemLine(this);
        }
    }
    public LibraryItem getLibraryItem() { return libraryItem; }
    public void setLibraryItem(LibraryItem libraryItem) {
        if (this.libraryItem != null) {
            this.libraryItem.removeItemLine(this);
        }
        this.libraryItem = libraryItem;
        if (libraryItem != null) {
            libraryItem.addItemLine(this);
        }
    }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

// Customer order entity
class Order {
    private String id;
    private Customer customer;
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public Order(String id, Customer customer, OrderStatus status) {
        this.id = id;
        this.customer = customer;
        this.status = status;
        customer.addOrder(this);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.removeOrder(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.addOrder(this);
        }
    }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public List<ItemLine> getItemLines() { return new ArrayList<>(itemLines); }
    
    /**
     * Adds an item line to the order
     * @param itemLine The item line to add
     */
    public void addItemLine(ItemLine itemLine) {
        if (!itemLines.contains(itemLine)) {
            itemLines.add(itemLine);
        }
    }

    /**
     * Removes an item line from the order
     * @param itemLine The item line to remove
     */
    public void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
    }

    /**
     * Adds a new item line to the order after validating preconditions
     * @param item The library item to add
     * @param quantity The quantity of the item
     * @return true if added successfully, false if validation fails
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        // Validate order status
        if (status != OrderStatus.PENDING) {
            return false;
        }
        
        // Validate item availability
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        
        // Check for duplicate items
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) {
                return false;
            }
        }
        
        // Create new item line
        ItemLine newLine = new ItemLine(this, item, quantity);
        itemLines.add(newLine);
        
        // Update item status for physical items
        if ((item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) ||
            (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC)) {
            item.setStatus(ItemStatus.HOLD);
        }
        
        return true;
    }

    /**
     * Removes an item line from the order
     * @param item The library item to remove
     * @return Updated count of item lines if successful, -1 if order is completed
     */
    public int removeItemLine(LibraryItem item) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        
        ItemLine toRemove = null;
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) {
                toRemove = line;
                break;
            }
        }
        
        if (toRemove != null) {
            itemLines.remove(toRemove);
            toRemove.setOrder(null);
            toRemove.setLibraryItem(null);
            
            // Reset status for physical items
            if (item.getStatus() == ItemStatus.HOLD) {
                item.setStatus(ItemStatus.AVAILABLE);
            }
        }
        
        return itemLines.size();
    }

    /**
     * Completes the order and updates item statuses
     */
    public void completeOrder() {
        if (status != OrderStatus.PENDING) return;
        
        status = OrderStatus.COMPLETED;
        
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == ItemStatus.HOLD) {
                item.setStatus(ItemStatus.LOAN);
            }
        }
    }
}

// Customer entity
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
    public List<Order> getOrders() { return new ArrayList<>(orders); }
    
    /**
     * Adds an order to the customer
     * @param order The order to add
     */
    public void addOrder(Order order) {
        if (!orders.contains(order)) {
            orders.add(order);
        }
    }

    /**
     * Removes an order from the customer
     * @param order The order to remove
     */
    public void removeOrder(Order order) {
        orders.remove(order);
    }
}

// Main system class
 class OnlineLibrarySystem {
    private List<Order> orders = new ArrayList<>();
    private List<LibraryItem> items = new ArrayList<>();

    // Getters for collections
public OnlineLibrarySystem() {
    }
    public List<Order> getOrders() { return new ArrayList<>(orders); }
    public List<LibraryItem> getItems() { return new ArrayList<>(items); }
    
    /**
     * Calculates total downloads for a specific audio item
     * @param audioItem The audio item to count downloads for
     * @return Total download count (only completed orders + downloadable items)
     */
    public int calculateTotalDownloadsForAudioItem(DigitalItem audioItem) {
        int total = 0;
        
        for (Order order : orders) {
            if (order.getStatus() != OrderStatus.COMPLETED) continue;
            
            for (ItemLine line : order.getItemLines()) {
                LibraryItem item = line.getLibraryItem();
                if (item.equals(audioItem) && 
                    item instanceof DigitalItem &&
                    ((DigitalItem) item).getOption() == DigitalOption.DOWNLOADABLE &&
                    ((DigitalItem) item).getType() == DigitalType.AUDIO) {
                    total += line.getQuantity();
                }
            }
        }
        
        return total;
    }

    /**
     * Counts completed orders containing print-format books
     * @return Number of completed orders with physical books
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        
        for (Order order : orders) {
            if (order.getStatus() != OrderStatus.COMPLETED) continue;
            
            for (ItemLine line : order.getItemLines()) {
                LibraryItem item = line.getLibraryItem();
                if (item instanceof BookItem && 
                    ((BookItem) item).getFormat() == BookFormat.PRINT) {
                    count++;
                    break; // Count order only once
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
