import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the Online Library System.
 */
 class Customer {
    private String name;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an order placed by a customer.
 */
 class Order {
    private String orderId;
    private String status; // "Pending" or "Completed"
    private List<ItemLine> itemLines;

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = "Pending";
        this.itemLines = new ArrayList<>();
    }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return false;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!"Available".equals(libraryItem.getStatus())) {
            return false;
        }
        for (ItemLine existingItemLine : itemLines) {
            if (existingItemLine.getLibraryItem().equals(libraryItem)) {
                return false; // Duplicate item line
            }
        }
        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
            libraryItem.setStatus("Hold");
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
            libraryItem.setStatus("Hold");
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, or -1 if the order is not pending.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(this.status)) {
            return -1;
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (itemLines.remove(itemLine)) {
            if ("Hold".equals(libraryItem.getStatus())) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                    libraryItem.setStatus("Available");
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
                    libraryItem.setStatus("Available");
                }
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Handle the order by marking it as completed and updating library item statuses.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                libraryItem.setStatus("Loan");
            } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDiscOption()) {
                libraryItem.setStatus("Loan");
            }
        }
    }

    public String getStatus() {
        return status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public String getOrderId() {
        return orderId;
    }
}

/**
 * Represents a line item in an order.
 */
 class ItemLine {
    private LibraryItem libraryItem;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(LibraryItem libraryItem, int quantity) {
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
 * Abstract base class for all library items.
 */
public abstract class LibraryItem {
    private String itemId;
    private String status; // "Available", "Hold", or "Loan"

public LibraryItem() {
        this.status = "Available";
    }
    public LibraryItem(String itemId) {
        this.itemId = itemId;
        this.status = "Available";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
}

/**
 * Represents a book item.
 */
 class BookItem extends LibraryItem {
    private String format; // "eBook" or "Print"

public BookItem() {
    }
    public BookItem(String itemId, String format) {
        super(itemId);
        this.format = format;
    }

    public boolean isPrintFormat() {
        return "Print".equals(format);
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}

/**
 * Represents a digital item.
 */
 class DigitalItem extends LibraryItem {
    private String type; // "Audio" or "Video"
    private String option; // "Downloadable" or "Disc"

public DigitalItem() {
    }
    public DigitalItem(String itemId, String type, String option) {
        super(itemId);
        this.type = type;
        this.option = option;
    }

    public boolean isDiscOption() {
        return "Disc".equals(option);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}

/**
 * Utility class for computational requirements.
 */
 class LibrarySystemUtils {
    /**
     * Calculate the total downloads for a specific audio digital item.
     * @param digitalItem The audio digital item.
     * @param orders List of all orders in the system.
     * @return Total download count.
     */
public LibrarySystemUtils() {
    }
    public static int calculateTotalDownloads(DigitalItem digitalItem, List<Order> orders) {
        if (!"Audio".equals(digitalItem.getType()) || !"Downloadable".equals(digitalItem.getOption())) {
            return 0;
        }
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem().equals(digitalItem)) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Count all completed orders that include print-format book items.
     * @param orders List of all orders in the system.
     * @return Total count of such orders.
     */
    public static int countCompletedOrdersWithPrintBooks(List<Order> orders) {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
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
2025-06-29 08:17:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OLRS_sample10\src\FJC.java:157: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
