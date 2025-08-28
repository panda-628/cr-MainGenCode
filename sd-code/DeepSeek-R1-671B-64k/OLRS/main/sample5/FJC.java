import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Enums for Order Status
enum OrderStatus {
    PENDING, COMPLETED
}

// Enums for Item Status
enum ItemStatus {
    AVAILABLE, HOLD, LOAN
}

// Enums for Book Format
enum BookFormat {
    EBOOK, PRINT
}

// Enums for Digital Type
enum DigitalType {
    AUDIO, VIDEO
}

// Enums for Digital Option
enum DigitalOption {
    DOWNLOADABLE, DISC
}

// LibraryItem class (abstract base)
abstract class LibraryItem {
    private ItemStatus status;

public LibraryItem() {
    }
    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }
}

// BookItem class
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

// DigitalItem class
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
}

// ItemLine class
class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;
    private Order order;

public ItemLine() {
    }
    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

// Order class
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines = new ArrayList<>();

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Add a new item line to the order.
     * Preconditions: Order must be PENDING; LibraryItem must be AVAILABLE; 
     * no duplicate item lines for same LibraryItem.
     * For PRINT books or DISC digital items, status changes to HOLD; others remain AVAILABLE.
     * 
     * @param item The library item to add
     * @param quantity Quantity of the item
     * @return true if item line added, false if validation fails
     */
    public boolean addItemLine(LibraryItem item, int quantity) {
        // Check order status
        if (status != OrderStatus.PENDING) {
            return false;
        }
        
        // Check item availability
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            return false;
        }
        
        // Check for duplicate item
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(item)) {
                return false;
            }
        }
        
        // Update item status for specific types
        if (item instanceof BookItem) {
            BookItem bookItem = (BookItem) item;
            if (bookItem.getFormat() == BookFormat.PRINT) {
                item.setStatus(ItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) item;
            if (digitalItem.getOption() == DigitalOption.DISC) {
                item.setStatus(ItemStatus.HOLD);
            }
        }
        
        // Create and add new item line
        ItemLine newLine = new ItemLine(quantity, item);
        newLine.setOrder(this);
        itemLines.add(newLine);
        return true;
    }

    /**
     * Remove an item line from the order.
     * Precondition: Order must be PENDING.
     * Resets item status to AVAILABLE only for PRINT/DISC items in HOLD status.
     * 
     * @param item The library item to remove
     * @return Updated count of item lines after removal; -1 if order is COMPLETED
     */
    public int removeItemLine(LibraryItem item) {
        if (status != OrderStatus.PENDING) {
            return -1;
        }
        
        Iterator<ItemLine> iterator = itemLines.iterator();
        while (iterator.hasNext()) {
            ItemLine line = iterator.next();
            if (line.getLibraryItem().equals(item)) {
                iterator.remove();
                // Reset status for PRINT books or DISC digital items
                if (item.getStatus() == ItemStatus.HOLD) {
                    if (item instanceof BookItem) {
                        BookItem bookItem = (BookItem) item;
                        if (bookItem.getFormat() == BookFormat.PRINT) {
                            item.setStatus(ItemStatus.AVAILABLE);
                        }
                    } else if (item instanceof DigitalItem) {
                        DigitalItem digitalItem = (DigitalItem) item;
                        if (digitalItem.getOption() == DigitalOption.DISC) {
                            item.setStatus(ItemStatus.AVAILABLE);
                        }
                    }
                }
                break;
            }
        }
        return itemLines.size();
    }

    /**
     * Complete the order and update item statuses.
     * Changes order status to COMPLETED and updates PRINT/DISC items from HOLD to LOAN.
     */
    public void handleOrder() {
        if (status != OrderStatus.PENDING) return;
        
        status = OrderStatus.COMPLETED;
        for (ItemLine line : itemLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getStatus() == ItemStatus.HOLD) {
                if (item instanceof BookItem) {
                    BookItem bookItem = (BookItem) item;
                    if (bookItem.getFormat() == BookFormat.PRINT) {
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

    /**
     * Count completed orders containing PRINT format book items.
     * 
     * @param orders List of orders to process
     * @return Total count of completed orders with PRINT books
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem() instanceof BookItem) {
                        BookItem book = (BookItem) line.getLibraryItem();
                        if (book.getFormat() == BookFormat.PRINT) {
                            count++;
                            break; // Count order once if multiple print items
                        }
                    }
                }
            }
        }
        return count;
    }
}

// DigitalItem helper method implementation
class DigitalItemExtended extends DigitalItem {
    /**
     * Calculate total downloads for this audio digital item.
     * Only counts downloadable items in COMPLETED orders.
     * 
     * @param orders List of orders to search
     * @return Total download count; 0 if item isn't downloadable audio
     */
public DigitalItemExtended() {
    }
    public int calculateTotalDownloads(List<Order> orders) {
        // Skip non-audio or non-downloadable items
        if (getType() != DigitalType.AUDIO || getOption() != DigitalOption.DOWNLOADABLE) {
            return 0;
        }
        
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getLibraryItem().equals(this)) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:08:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
