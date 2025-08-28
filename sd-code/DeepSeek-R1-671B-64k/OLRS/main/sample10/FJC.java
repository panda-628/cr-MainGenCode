import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// ====================== Enums ======================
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

// ====================== Classes ======================
class Customer {
    private int id;
    private String name;
    private List<Order> orders = new ArrayList<>();

public Customer() {
    }
    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }
}

class Order {
    private int id;
    private OrderStatus status;
    private Customer customer;
    private List<ItemLine> itemLines = new ArrayList<>();

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.status = OrderStatus.PENDING;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }

    /**
     * Add a new item line to the order.
     * Preconditions: Order must be PENDING; library item must be AVAILABLE; 
     * no duplicate item line (same library item) exists in the order.
     * Updates library item status to HOLD for PRINT books or DISC digital items.
     * 
     * @param itemLine The item line to be added
     * @return true if item line added successfully, false if validation fails
     */
    public boolean addItemLine(ItemLine itemLine) {
        // Validate order status
        if (status != OrderStatus.PENDING) {
            return false;
        }
        
        LibraryItem item = itemLine.getLibraryItem();
        
        // Validate item availability
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        
        // Check for duplicate item (same library item)
        for (ItemLine existing : itemLines) {
            if (existing.getLibraryItem().equals(item)) {
                return false;
            }
        }
        
        // Add item line to order
        itemLines.add(itemLine);
        itemLine.setOrder(this);
        
        // Update item status for physical media
        if (item instanceof BookItem) {
            BookItem book = (BookItem) item;
            if (book.getFormat() == BookFormat.PRINT) {
                book.setStatus(ItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digital = (DigitalItem) item;
            if (digital.getOption() == DigitalOption.DISC) {
                digital.setStatus(ItemStatus.HOLD);
            }
        }
        
        return true;
    }

    /**
     * Remove an item line from the order.
     * Precondition: Order must be PENDING.
     * Resets library item status to AVAILABLE if it was HOLD (for PRINT/DISC items).
     * 
     * @param itemLine The item line to be removed
     * @return Updated count of item lines if successful, -1 if order is completed
     */
    public int removeItemLine(ItemLine itemLine) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        
        if (!itemLines.contains(itemLine)) {
            return itemLines.size();
        }
        
        // Remove item line
        itemLines.remove(itemLine);
        itemLine.setOrder(null);
        
        // Reset item status if applicable
        LibraryItem item = itemLine.getLibraryItem();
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
        
        return itemLines.size();
    }

    /**
     * Complete the order by updating status to COMPLETED.
     * Updates library item status from HOLD to LOAN for PRINT books and DISC digital items.
     */
    public void completeOrder() {
        if (status == OrderStatus.PENDING) {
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
}

class ItemLine {
    private int id;
    private int quantity;
    private Order order;
    private LibraryItem libraryItem;

public ItemLine() {
    }
    public ItemLine(int id, int quantity, LibraryItem libraryItem) {
        this.id = id;
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public LibraryItem getLibraryItem() { return libraryItem; }
    public void setLibraryItem(LibraryItem libraryItem) { this.libraryItem = libraryItem; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemLine itemLine = (ItemLine) o;
        return Objects.equals(libraryItem, itemLine.libraryItem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(libraryItem);
    }
}

abstract class LibraryItem {
    private int id;
    private ItemStatus status;

public LibraryItem() {
        this.status = ItemStatus.AVAILABLE;
    }
    public LibraryItem(int id) {
        this.id = id;
        this.status = ItemStatus.AVAILABLE;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LibraryItem that = (LibraryItem) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class BookItem extends LibraryItem {
    private BookFormat format;

public BookItem() {
    }
    public BookItem(int id, BookFormat format) {
        super(id);
        this.format = format;
    }

    // Getters and setters
    public BookFormat getFormat() { return format; }
    public void setFormat(BookFormat format) { this.format = format; }
}

class DigitalItem extends LibraryItem {
    private DigitalType digitalType;
    private DigitalOption option;

public DigitalItem() {
    }
    public DigitalItem(int id, DigitalType digitalType, DigitalOption option) {
        super(id);
        this.digitalType = digitalType;
        this.option = option;
    }

    // Getters and setters
    public DigitalType getDigitalType() { return digitalType; }
    public void setDigitalType(DigitalType digitalType) { this.digitalType = digitalType; }
    public DigitalOption getOption() { return option; }
    public void setOption(DigitalOption option) { this.option = option; }
}

class LibrarySystem {
    private List<Order> orders = new ArrayList<>();

    // Getters and setters
public LibrarySystem() {
    }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }

    /**
     * Calculate total downloads for a specific Audio digital item.
     * Only counts completed orders with downloadable option.
     * 
     * @param audioItem The audio digital item to calculate downloads for
     * @return Total download count (sum of quantities), 0 if no downloads
     */
    public int calculateTotalDownloadsForAudioItem(DigitalItem audioItem) {
        if (audioItem.getDigitalType() != DigitalType.AUDIO || 
            audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        
        int total = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem().equals(audioItem)) {
                        total += line.getQuantity();
                    }
                }
            }
        }
        return total;
    }

    /**
     * Count completed orders containing PRINT-format book items.
     * 
     * @return Total count of qualifying orders (0 if none)
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                boolean hasPrintBook = false;
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem) {
                        BookItem book = (BookItem) line.getLibraryItem();
                        if (book.getFormat() == BookFormat.PRINT) {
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
2025-06-30 20:08:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
