import java.util.ArrayList;
import java.util.List;

// Enums
enum OrderStatus {
    PENDING, COMPLETED
}

enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
}

enum BookItemType {
    EBOOK, PRINT_FORMAT
}

enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

enum DigitalItemType {
    AUDIO, VIDEO
}

// Abstract LibraryItem class
abstract class LibraryItem {
    private LibraryItemStatus status;

    public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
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
    private BookItemType type;

    public BookItem(BookItemType type) {
        this.type = type;
    }

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

// DigitalItem class extending LibraryItem
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;
    private DigitalItemType type;

    public DigitalItem(DigitalItemOption option, DigitalItemType type) {
        this.option = option;
        this.type = type;
    }

    public DigitalItemOption getOption() {
        return option;
    }

    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    public DigitalItemType getType() {
        return type;
    }

    public void setType(DigitalItemType type) {
        this.type = type;
    }

    /**
     * Calculate the total downloads for this audio digital item.
     * @return The total number of downloads.
     */
    public int calculateTotalDownloads() {
        int count = 0;
        // Assuming a static list of orders for demonstration
        List<Order> orders = Order.getOrders(); // Hypothetical method to get all orders
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() == this && this.getType() == DigitalItemType.AUDIO && this.getOption() == DigitalItemOption.DOWNLOADABLE) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}

// ItemLine class
class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine(Integer quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

// Order class
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Add a new item line to the order if conditions are met.
     * @param itemLine The item line to add.
     * @return True if added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return false;
        }
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        for (ItemLine il : this.itemLines) {
            if (il.getLibraryItem() == item) {
                return false;
            }
        }
        this.itemLines.add(itemLine);
        if (item instanceof BookItem) {
            BookItem bookItem = (BookItem) item;
            if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (item instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) item;
            if (digitalItem.getOption() == DigitalItemOption.DISC) {
                item.setStatus(LibraryItemStatus.HOLD);
            }
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if order is not pending.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status != OrderStatus.PENDING) {
            return -1;
        }
        this.itemLines.remove(itemLine);
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus() == LibraryItemStatus.HOLD) {
            if (item instanceof BookItem) {
                BookItem bookItem = (BookItem) item;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            } else if (item instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) item;
                if (digitalItem.getOption() == DigitalItemOption.DISC) {
                    item.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
        }
        return this.itemLines.size();
    }

    /**
     * Handle the order by marking it as completed and updating item statuses.
     */
    public void handleOrder() {
        this.status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : this.itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem bookItem = (BookItem) item;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            } else if (item instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) item;
                if (digitalItem.getOption() == DigitalItemOption.DISC) {
                    item.setStatus(LibraryItemStatus.LOAN);
                }
            }
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Count the number of print book items in this order.
     * @return The count of print book items.
     */
    public int countPrintBookItemAppears() {
        int count = 0;
        for (ItemLine itemLine : this.itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem) {
                BookItem bookItem = (BookItem) item;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    count++;
                }
            }
        }
        return count;
    }

    // Hypothetical method to get all orders for demonstration
    private static List<Order> orders = new ArrayList<>();

    public static List<Order> getOrders() {
        return orders;
    }

    public static void addOrder(Order order) {
        orders.add(order);
    }
}

 class LibrarySystem {
    // Example usage and additional functionality
    public static int countPrintBookItemInCompletedOrders(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                if (order.countPrintBookItemAppears() > 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:28:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
