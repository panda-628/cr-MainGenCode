import java.util.ArrayList;
import java.util.List;

// Define enums for the statuses and types
enum OrderStatus {
    PENDING,
    COMPLETED
}

enum BookType {
    eBook,
    PRINT
}

enum DigitalType {
    AUDIO,
    VIDEO
}

enum DigitalOption {
    DOWNLOADABLE,
    DISC
}

// LibraryItemStatus enum
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}

// Abstract LibraryItem class
abstract class LibraryItem {
    private String status;

public LibraryItem() {
    }
    public LibraryItem(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isHoldOrLoan() {
        if (this instanceof BookItem && ((BookItem) this).getType() == BookType.PRINT) {
            return true;
        } else if (this instanceof DigitalItem && ((DigitalItem) this).getOption() == DigitalOption.DISC) {
            return true;
        }
        return false;
    }
}

// BookItem class extending LibraryItem
class BookItem extends LibraryItem {
    private BookType type;

public BookItem() {
    }
    public BookItem(String status, BookType type) {
        super(status);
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
    public DigitalItem(String status, DigitalType type, DigitalOption option) {
        super(status);
        this.type = type;
        this.option = option;
    }

    public DigitalType getDigitalType() {
        return type;
    }

    public void setDigitalType(DigitalType type) {
        this.type = type;
    }

    public DigitalOption getOption() {
        return option;
    }

    public void setOption(DigitalOption option) {
        this.option = option;
    }
}

// ItemLine class
class ItemLine {
    private Order order;
    private LibraryItem item;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(LibraryItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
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

// Order class with computational methods
class Order {
    private Customer customer;
    private List<ItemLine> itemLines;
    private OrderStatus status;

    public Order(Customer customer, OrderStatus status) {
        this.customer = customer;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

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
     * Adds a new item line to the order if certain conditions are met.
     * @param itemLine The item line to add.
     * @return True if the item line was added successfully, false otherwise.
     * @throws IllegalArgumentException If the itemLine is null.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (itemLine == null) {
            throw new IllegalArgumentException("ItemLine cannot be null.");
        }
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem item = itemLine.getItem();
        if (!item.getStatus().equals(LibraryItemStatus.AVAILABLE.toString())) {
            return false;
        }
        for (ItemLine existing : this.itemLines) {
            if (existing.getItem().equals(item)) {
                return false;
            }
        }
        this.itemLines.add(itemLine);
        itemLine.setOrder(this);
        if (item instanceof BookItem && ((BookItem) item).getType() == BookType.PRINT) {
            item.setStatus(LibraryItemStatus.HOLD.toString());
        } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
            item.setStatus(LibraryItemStatus.HOLD.toString());
        }
        return true;
    }

    /**
     * Removes an item line from the order if the order is pending.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        if (this.itemLines.remove(itemLine)) {
            LibraryItem item = itemLine.getItem();
            if (item.getStatus().equals(LibraryItemStatus.HOLD.toString())) {
                item.setStatus(LibraryItemStatus.AVAILABLE.toString());
            }
            return this.itemLines.size();
        } else {
            return -1;
        }
    }

    /**
     * Handles the order by marking it as completed and updating the status of associated items.
     */
    public void handleOrder() {
        if (this.status == OrderStatus.PENDING) {
            this.status = OrderStatus.COMPLETED;
            for (ItemLine itemLine : this.itemLines) {
                LibraryItem item = itemLine.getItem();
                if (item instanceof BookItem && ((BookItem) item).getType() == BookType.PRINT) {
                    item.setStatus(LibraryItemStatus.LOAN.toString());
                } else if (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC) {
                    item.setStatus(LibraryItemStatus.LOAN.toString());
                }
            }
        }
    }

    /**
     * Calculates the total downloads for a specific audio digital item that is downloadable.
     * @param item The digital item to count downloads for.
     * @param orders The list of orders to check.
     * @return The total number of downloads.
     */
    public static int calculateTotalDownloads(DigitalItem item, List<Order> orders) {
        if (item.getDigitalType() != DigitalType.AUDIO || item.getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getItem().equals(item)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Counts all completed orders that include at least one print-format book item.
     * @param orders The list of orders to check.
     * @return The total number of such orders.
     */
    public static int countPrintBookOrders(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                boolean hasPrintBook = false;
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libItem = itemLine.getItem();
                    if (libItem instanceof BookItem && ((BookItem) libItem).getType() == BookType.PRINT) {
                        hasPrintBook = true;
                        break;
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
        order.setCustomer(this);
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:23:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
