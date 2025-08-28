import java.util.ArrayList;
import java.util.List;

// Enum for OrderStatus
enum OrderStatus {
    PENDING,
    COMPLETED
}

// Enum for LibraryItemStatus
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

// Enum for BookFormat
enum BookFormat {
    PRINT,
    EBOOK
}

// Enum for DigitalType
enum DigitalType {
    AUDIO,
    VIDEO
}

// Enum for DigitalOption
enum DigitalOption {
    DOWNLOADABLE,
    DISC
}

// Abstract class LibraryItem
abstract class LibraryItem {
    private String id;
    private LibraryItemStatus status;

public LibraryItem() {
    }
    public LibraryItem(String id, LibraryItemStatus status) {
        this.id = id;
        this.status = status;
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

// BookItem class extending LibraryItem
class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
    }
    public BookItem(String id, BookFormat format, LibraryItemStatus status) {
        super(id, status);
        this.format = format;
    }

    public BookFormat getFormat() {
        return format;
    }

    public void setFormat(BookFormat format) {
        this.format = format;
    }
}

// DigitalItem class extending LibraryItem
class DigitalItem extends LibraryItem {
    private DigitalType type;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(String id, DigitalType type, DigitalOption option, LibraryItemStatus status) {
        super(id, status);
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

// OrderItemLine class
class OrderItemLine {
    private int quantity;
    private LibraryItem item;

public OrderItemLine() {
    }
    public OrderItemLine(int quantity, LibraryItem item) {
        this.quantity = quantity;
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }
}

// Order class
class Order {
    private OrderStatus status;
    private Customer customer;
    private List<OrderItemLine> itemLines;

    public Order(Customer customer) {
        this.customer = customer;
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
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
        this.customer = customer;
    }

    public List<OrderItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<OrderItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Adds a new item line to the order if conditions are met.
     * @param itemLine the item line to add
     * @return true if added, false otherwise
     */
    public boolean addOrderItem(OrderItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }

        LibraryItem item = itemLine.getItem();
        if (item.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        for (OrderItemLine existing : this.itemLines) {
            if (existing.getItem().getId().equals(item.getId())) {
                return false;
            }
        }

        this.itemLines.add(itemLine);

        if (item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) {
            item.setStatus(LibraryItemStatus.HOLD);
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
            item.setStatus(LibraryItemStatus.HOLD);
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine the item line to remove
     * @return updated count of item lines, or -1 if order is completed
     */
    public int removeOrderItem(OrderItemLine itemLine) {
        if (this.status == OrderStatus.COMPLETED) {
            return -1;
        }

        boolean removed = this.itemLines.remove(itemLine);
        if (removed) {
            LibraryItem item = itemLine.getItem();
            if (item.getStatus() == LibraryItemStatus.HOLD) {
                item.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return this.itemLines.size();
        }
        return -1;
    }

    /**
     * Handles the order by updating its status and item statuses.
     */
    public void handleOrder() {
        if (this.status == OrderStatus.PENDING) {
            this.status = OrderStatus.COMPLETED;
            for (OrderItemLine itemLine : this.itemLines) {
                LibraryItem item = itemLine.getItem();
                if (item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) {
                    item.setStatus(LibraryItemStatus.LOAN);
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts the total downloads for a specific audio digital item.
     * @param audioItem the audio item to count downloads for
     * @return total download count
     */
    public static int calculateTotalDownloads(DigitalItem audioItem) {
        if (audioItem.getType() != DigitalType.AUDIO || audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }

        int count = 0;
        // Assume we have access to all orders in the system
        // For each completed order, check if it contains the audioItem
        // This is a simplified example; actual implementation would require iterating through all relevant orders
        return count;
    }

    /**
     * Counts the number of completed orders containing print-format book items.
     * @return total count of such orders
     */
    public static int countPrintBookOrders() {
        int count = 0;
        // Assume we have access to all orders in the system
        // For each completed order, check if it contains any print book items
        // This is a simplified example; actual implementation would require iterating through all relevant orders
        return count;
    }
}

// Customer class
class Customer {
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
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

    public void removeOrder(Order order) {
        this.orders.remove(order);
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:19:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
