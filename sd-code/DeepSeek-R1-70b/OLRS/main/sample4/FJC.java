import java.util.ArrayList;
import java.util.List;

// Enumerations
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
    PRINT,
    eBook
}

enum DigitalType {
    AUDIO,
    VIDEO
}

enum DigitalOption {
    DOWNLOADABLE,
    DISC
}

// Customer class
class Customer {
    private String name;
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

// Order class
class Order {
    private int id;
    private OrderStatus status;
    private Customer customer;
    private List<OrderItem> orderItems;

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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
        this.customer = customer;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    /**
     * Adds a new item line to the order if the order is pending and the item is available.
     * Ensures no duplicate items and updates the item's status if necessary.
     *
     * @param itemLine The item line to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addItemLine(OrderItem itemLine) {
        if (status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem item = itemLine.getItem();
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        for (OrderItem existing : orderItems) {
            if (existing.getItem().getId() == item.getId()) {
                return false;
            }
        }
        orderItems.add(itemLine);
        if (item instanceof BookItem) {
            if (((BookItem) item).getType() == BookType.PRINT) {
                item.setStatus(ItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            if (((DigitalItem) item).getOption() == DigitalOption.DISC) {
                item.setStatus(ItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * Resets the item's status if it was on hold.
     *
     * @param itemLine The item line to remove.
     * @return The updated number of item lines, or -1 if the order is not pending.
     */
    public int removeItem(OrderItem itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        boolean removed = orderItems.remove(itemLine);
        if (removed) {
            LibraryItem item = itemLine.getItem();
            if (item.getStatus() == ItemStatus.HOLD) {
                item.setStatus(ItemStatus.AVAILABLE);
            }
            return orderItems.size();
        }
        return -1;
    }

    /**
     * Handles the order by marking it as completed and updating the status of its items.
     */
    public void handleOrder() {
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.COMPLETED;
            for (OrderItem itemLine : orderItems) {
                LibraryItem item = itemLine.getItem();
                if (item instanceof BookItem && ((BookItem) item).getType() == BookType.PRINT) {
                    item.setStatus(ItemStatus.LOAN);
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
                    item.setStatus(ItemStatus.LOAN);
                }
            }
        }
    }

    /**
     * Counts the number of completed orders that include print-format book items.
     *
     * @param orders List of orders to check.
     * @return The total count of such orders.
     */
    public static int countPrintBookOrders(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderItem itemLine : order.getOrderItems()) {
                    LibraryItem item = itemLine.getItem();
                    if (item instanceof BookItem && ((BookItem) item).getType() == BookType.PRINT) {
                        count++;
                        break;
                    }
                }
            }
        }
        return count;
    }
}

// OrderItem class
class OrderItem {
    private int quantity;
    private LibraryItem item;

public OrderItem() {
    }
    public OrderItem(int quantity, LibraryItem item) {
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

// LibraryItem class
class LibraryItem {
    private int id;
    private String title;
    private ItemStatus status;

public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }
    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = ItemStatus.AVAILABLE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }
}

// BookItem class extending LibraryItem
class BookItem extends LibraryItem {
    private BookType type;

public BookItem() {
    }
    public BookItem(int id, String title, BookType type) {
        super(id, title);
        this.type = type;
    }

    public BookType getType() {
        return type;
    }

    public void setType(BookType type) {
        this.type = type;
    }
}

// DigitalItem class extending LibraryItem
class DigitalItem extends LibraryItem {
    private DigitalType type;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(int id, String title, DigitalType type, DigitalOption option) {
        super(id, title);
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
     * Calculates the total downloads for this audio digital item.
     * Only considers completed orders where the item is downloadable.
     *
     * @param allOrders List of all orders in the system.
     * @return The total number of downloads.
     */
    public int calculateTotalDownloads(List<Order> allOrders) {
        if (type != DigitalType.AUDIO || option != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        int count = 0;
        for (Order order : allOrders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (OrderItem orderItem : order.getOrderItems()) {
                    if (orderItem.getItem().getId() == this.getId()) {
                        count += orderItem.getQuantity();
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:20:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
