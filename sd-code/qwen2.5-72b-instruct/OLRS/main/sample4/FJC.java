import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the Online Library System.
 */
 class Customer {
    private String id;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.orders = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void removeOrder(Order order) {
        orders.remove(order);
    }
}

/**
 * Represents an order placed by a customer.
 */
 class Order {
    private String id;
    private String status; // "Pending" or "Completed"
    private List<ItemLine> itemLines;

    public Order(String id) {
        this.id = id;
        this.status = "Pending";
        this.itemLines = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if the item line was added, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return false; // Order must be in Pending status
        }
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (!"Available".equals(libraryItem.getStatus())) {
            return false; // Library item must be available
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().equals(libraryItem)) {
                return false; // No duplicate item lines
            }
        }
        itemLines.add(itemLine);
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
            libraryItem.setStatus("Hold");
        } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
            libraryItem.setStatus("Hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return -1; // Order must be in Pending status
        }
        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ("Hold".equals(libraryItem.getStatus())) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                    libraryItem.setStatus("Available");
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                    libraryItem.setStatus("Available");
                }
            }
            return itemLines.size();
        }
        return -1;
    }

    /**
     * Handles the order by updating its status and related library items.
     */
    public void handleOrder() {
        setStatus("Completed");
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ("Hold".equals(libraryItem.getStatus())) {
                if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat()) {
                    libraryItem.setStatus("Loan");
                } else if (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                    libraryItem.setStatus("Loan");
                }
            }
        }
    }
}

/**
 * Represents an item line in an order.
 */
 class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;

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
}

/**
 * Base class for all library items.
 */
public abstract class LibraryItem {
    private String id;
    private String status; // "Available", "Hold", "Loan"

public LibraryItem() {
        this.status = "Available";
    }
    public LibraryItem(String id) {
        this.id = id;
        this.status = "Available";
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LibraryItem that = (LibraryItem) obj;
        return id.equals(that.id);
    }
}

/**
 * Represents a book item.
 */
 class BookItem extends LibraryItem {
    private boolean isPrintFormat;

public BookItem() {
    }
    public BookItem(String id, boolean isPrintFormat) {
        super(id);
        this.isPrintFormat = isPrintFormat;
    }

    public boolean isPrintFormat() {
        return isPrintFormat;
    }
}

/**
 * Represents a digital item.
 */
 class DigitalItem extends LibraryItem {
    private String type; // "Audio" or "Video"
    private boolean isDownloadable;

public DigitalItem() {
    }
    public DigitalItem(String id, String type, boolean isDownloadable) {
        super(id);
        this.type = type;
        this.isDownloadable = isDownloadable;
    }

    public String getType() {
        return type;
    }

    public boolean isDownloadable() {
        return isDownloadable;
    }

    public boolean isDisc() {
        return !isDownloadable;
    }
}

/**
 * Utility class for computational requirements.
 */
 class LibrarySystem {

    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param orders List of all orders.
     * @param audioItem The audio digital item to calculate downloads for.
     * @return Total download count.
     */
public LibrarySystem() {
    }
    public static int calculateTotalDownloads(List<Order> orders, DigitalItem audioItem) {
        int totalDownloads = 0;
        if (!"Audio".equals(audioItem.getType()) || !audioItem.isDownloadable()) {
            return 0;
        }
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem.equals(audioItem)) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @param orders List of all orders.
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
2025-06-29 08:18:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OLRS_sample4\src\FJC.java:163: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
