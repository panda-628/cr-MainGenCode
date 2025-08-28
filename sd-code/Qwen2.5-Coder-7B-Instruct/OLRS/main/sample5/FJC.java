import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the Online Library System.
 */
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

    /**
     * Adds an order to the customer.
     * @param order The order to add.
     */
    public void addOrder(Order order) {
        orders.add(order);
    }
}

/**
 * Represents an order in the Online Library System.
 */
 class Order {
    private List<ItemLine> itemLines;
    private String status;

    public Order() {
        this.itemLines = new ArrayList<>();
        this.status = "Pending";
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Adds a new item line to the order.
     * @param order The order to add the item line to.
     * @param item The library item for the item line.
     * @param quantity The quantity of the item line.
     * @return true if the item line is added, false otherwise.
     */
    public boolean addItemLine(Order order, LibraryItem item, int quantity) {
        if (order.getStatus().equals("Completed") || item.getStatus().equals("Hold") || item.getStatus().equals("Loan")) {
            return false;
        }

        for (ItemLine existingLine : order.getItemLines()) {
            if (existingLine.getLibraryItem().equals(item)) {
                return false;
            }
        }

        ItemLine newItemLine = new ItemLine(item, quantity);
        order.getItemLines().add(newItemLine);

        if (item instanceof BookItem && ((BookItem) item).isPrintFormat() || item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
            item.setStatus("Hold");
        }

        return true;
    }

    /**
     * Removes an item line from the order.
     * @param order The order to remove the item line from.
     * @param item The library item for the item line.
     * @return the updated count of item lines in the order, or -1 if the order is completed.
     */
    public int removeItemLine(Order order, LibraryItem item) {
        if (order.getStatus().equals("Completed")) {
            return -1;
        }

        for (ItemLine line : order.getItemLines()) {
            if (line.getLibraryItem().equals(item)) {
                order.getItemLines().remove(line);

                if (item instanceof BookItem && ((BookItem) item).isPrintFormat() || item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
                    item.setStatus("Available");
                }

                return order.getItemLines().size();
            }
        }

        return order.getItemLines().size();
    }

    /**
     * Handles the order by marking it as completed and modifying the item's status if applicable.
     * @param order The order to handle.
     */
    public void handleOrder(Order order) {
        order.setStatus("Completed");

        for (ItemLine line : order.getItemLines()) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).isPrintFormat() || item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
                item.setStatus("Loan");
            }
        }
    }
}

/**
 * Represents an item line in an order.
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
 * Represents a library item in the Online Library System.
 */
public abstract class LibraryItem {
    private String status;

    public LibraryItem() {
        this.status = "Available";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable() {
        return status.equals("Available");
    }

    public boolean isHold() {
        return status.equals("Hold");
    }

    public boolean isLoan() {
        return status.equals("Loan");
    }
}

/**
 * Represents a book item in the Online Library System.
 */
 class BookItem extends LibraryItem {
    private boolean printFormat;

    public BookItem() {
        super();
    }

    public boolean isPrintFormat() {
        return printFormat;
    }

    public void setPrintFormat(boolean printFormat) {
        this.printFormat = printFormat;
    }
}

/**
 * Represents a digital item in the Online Library System.
 */
 class DigitalItem extends LibraryItem {
    private boolean downloadable;
    private boolean disc;

    public DigitalItem() {
        super();
    }

    public boolean isDownloadable() {
        return downloadable;
    }

    public void setDownloadable(boolean downloadable) {
        this.downloadable = downloadable;
    }

    public boolean isDisc() {
        return disc;
    }

    public void setDisc(boolean disc) {
        this.disc = disc;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample5\src\FJC.java:161: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
