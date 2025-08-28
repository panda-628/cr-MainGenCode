package online.library.system;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order in the library system, containing multiple item lines.
 */
 class Order {
    private String orderId;
    private String status;
    private List<ItemLine> itemLines;

public Order() {
        this.status = "pending";
        this.itemLines = new ArrayList<>();
    }
    public Order(String orderId) {
        this.orderId = orderId;
        this.status = "pending";
        this.itemLines = new ArrayList<>();
    }

    public Order(String orderId, String status) {
        this.orderId = orderId;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    public Order(String orderId, String status, List<ItemLine> itemLines) {
        this.orderId = orderId;
        this.status = status;
        this.itemLines = itemLines;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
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

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    /**
     * Adds a new item line to the order.
     * @param order The order to add the item line to
     * @param libraryItem The library item associated with the item line
     * @param quantity The quantity of the item line
     * @return true if added successfully, false otherwise
     */
    public boolean addNewItem(Order order, LibraryItem libraryItem, int quantity) {
        // Precondition: order must be in Pending status
        if (!order.getStatus().equals("pending")) {
            return false;
        }

        // Precondition: library item must be available (status is available)
        if (!libraryItem.getStatus().equals("available")) {
            return false;
        }

        // Check for duplicate item line
        for (ItemLine itemLine : order(itemLines)) {
            if (itemLine.getLibraryItem().equals(libraryItem)) {
                return false;
            }
        }

        // Add the new item line
        ItemLine newItemLine = new ItemLine(orderId, libraryItem, quantity, "available");
        order(itemLines.add(newItemLine));

        // Update the library item's status if it's a print format or disc digital item
        if (libraryItem.getFormat().equals("print") || libraryItem.getOption().equals("disc")) {
            libraryItem.setStatus("hold");
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * @param order The order to remove the item line from
     * @return true if removed successfully, false otherwise
     */
    public boolean removeItemLine(Order order) {
        // Search for the item line
        for (ItemLine itemLine : order(itemLines)) {
            if (itemLine.getQuantity() > 0) {
                order(itemLines.remove(itemLine));
                if (itemLine.getStatus().equals("hold")) {
                    itemLine.setStatus("available");
                }
                return true;
            }
        }

        // Item line not found or quantity is zero
        return false;
    }

    /**
     * Handles an existing order by updating its status to completed and modifying the library item's status.
     * @param order The order to handle
     */
    public void handleOrder(Order order) {
        // Update order status to completed
        order.setStatus("completed");

        // Iterate through each item line and update library item status if necessary
        for (ItemLine itemLine : order(itemLines)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus().equals("hold") && 
                (libraryItem.getFormat().equals("print") || libraryItem.getOption().equals("disc"))) {
                libraryItem.setStatus("loan");
            }
        }
    }

    /**
     * Calculates the total downloads for a specific audio digital item.
     * @param audioItem The audio digital item to calculate downloads for
     * @return Total download count
     */
    public int calculateTotalDownloads(AudioDigitalItem audioItem) {
        int total = 0;
        // Iterate through all completed orders
        for (Order order : orders) {
            if (!order.getStatus().equals("completed")) {
                continue;
            }
            // Iterate through each item line in the order
            for (ItemLine itemLine : order(itemLines)) {
                LibraryItem libraryItem = itemLine.getLibraryItem();
                if (libraryItem.getFormat().equals("audio") && 
                    itemLine.getLibraryItem().getOption().equals("downloadable")) {
                    total += itemLine.getQuantity();
                }
            }
        }
        return total;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return Total order count
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        // Iterate through all completed orders
        for (Order order : orders) {
            if (!order.getStatus().equals("completed")) {
                continue;
            }
            // Iterate through each item line in the order
            for (ItemLine itemLine : order(itemLines)) {
                LibraryItem libraryItem = itemLine.getLibraryItem();
                if (libraryItem.getFormat().equals("print")) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}

/**
 * Represents an item line in an order, containing the library item details and quantity.
 */
 class ItemLine {
    private String orderId;
    private LibraryItem libraryItem;
    private int quantity;
    private String status;

public ItemLine() {
    }
    public ItemLine(String orderId, LibraryItem libraryItem, int quantity, String status) {
        this.orderId = orderId;
        this.libraryItem = libraryItem;
        this.quantity = quantity;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a library item, which can be a book or digital item.
 */
 class LibraryItem {
    private String id;
    private String title;
    private String author;
    private String format;
    private String option;
    private String status;

public LibraryItem() {
    }
    public LibraryItem(String id, String title, String author, String format, String option, String status) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.format = format;
        this.option = option;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a digital audio item.
 */
 class AudioDigitalItem extends LibraryItem {
public AudioDigitalItem() {
    }
    public AudioDigitalItem(String id, String title, String author, String option) {
        super(id, title, author, "audio", option, "available");
    }

    // Constructor for default status
    public AudioDigitalItem(String id, String title, String author, String option, String status) {
        super(id, title, author, "audio", option, status);
    }
}

/**
 * Holds a collection of orders.
 */
 class Orders {
    private List<Order> orders;

    public Orders() {
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getAllOrders() {
        return orders;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:49:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:75: 错误: 找不到符号
        for (ItemLine itemLine : order(itemLines)) {
                                 ^
  符号:   方法 order(List<ItemLine>)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:83: 错误: 找不到符号
        order(itemLines.add(newItemLine));
        ^
  符号:   方法 order(boolean)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:100: 错误: 找不到符号
        for (ItemLine itemLine : order(itemLines)) {
                                 ^
  符号:   方法 order(List<ItemLine>)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:102: 错误: 找不到符号
                order(itemLines.remove(itemLine));
                ^
  符号:   方法 order(boolean)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:123: 错误: 找不到符号
        for (ItemLine itemLine : order(itemLines)) {
                                 ^
  符号:   方法 order(List<ItemLine>)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:140: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:145: 错误: 找不到符号
            for (ItemLine itemLine : order(itemLines)) {
                                     ^
  符号:   方法 order(List<ItemLine>)
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:163: 错误: 找不到符号
        for (Order order : orders) {
                           ^
  符号:   变量 orders
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_184837_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample1\src\FJC.java:168: 错误: 找不到符号
            for (ItemLine itemLine : order(itemLines)) {
                                     ^
  符号:   方法 order(List<ItemLine>)
  位置: 类 Order
9 个错误
=== END COMPILE LOG ===*/
