import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library item.
 */
abstract class LibraryItem {
    private String title;
    private String status; // available, hold, loan

public LibraryItem() {
        this.status = "available";
    }
    public LibraryItem(String title) {
        this.title = title;
        this.status = "available";
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a book item, which can be a print or eBook.
 */
class BookItem extends LibraryItem {
    private String format; // eBook or Print

public BookItem() {
    }
    public BookItem(String title, String format) {
        super(title);
        this.format = format;
    }

    public String getFormat() {
        return format;
    }
}

/**
 * Represents a digital item, which can be audio or video.
 */
class DigitalItem extends LibraryItem {
    private String type; // Audio or Video
    private String option; // Downloadable or Disc

public DigitalItem() {
    }
    public DigitalItem(String title, String type, String option) {
        super(title);
        this.type = type;
        this.option = option;
    }

    public String getType() {
        return type;
    }

    public String getOption() {
        return option;
    }
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private LibraryItem item;
    private int quantity;

public ItemLine() {
    }
    public ItemLine(LibraryItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public LibraryItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
}

/**
 * Represents an order placed by a customer.
 */
class Order {
    private List<ItemLine> itemLines;
    private String status; // pending or completed

    public Order() {
        this.itemLines = new ArrayList<>();
        this.status = "pending";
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

    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("pending") || !itemLine.getItem().getStatus().equals("available")) {
            return false; // validation fails
        }
        for (ItemLine line : itemLines) {
            if (line.getItem().equals(itemLine.getItem())) {
                return false; // duplicate item line
            }
        }
        
        itemLines.add(itemLine);
        // Update status of the item if it is a print format or disc digital item
        if ((itemLine.getItem() instanceof BookItem && ((BookItem) itemLine.getItem()).getFormat().equals("Print")) ||
            (itemLine.getItem() instanceof DigitalItem && ((DigitalItem) itemLine.getItem()).getOption().equals("Disc"))) {
            itemLine.getItem().setStatus("hold");
        }
        return true;
    }

    public int removeItemLine(LibraryItem item) {
        if (!status.equals("pending")) {
            return -1; // order not in pending status
        }
        for (int i = 0; i < itemLines.size(); i++) {
            if (itemLines.get(i).getItem().equals(item)) {
                // Reset status of the item if it was on hold
                if (item.getStatus().equals("hold")) {
                    item.setStatus("available");
                }
                itemLines.remove(i);
                return itemLines.size(); // return updated count
            }
        }
        return 0; // item line not found
    }
}

/**
 * Represents a customer who can place orders.
 */
class Customer {
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getItem() instanceof BookItem && ((BookItem) line.getItem()).getFormat().equals("Print")) {
                        count++;
                        break; // only count the order once
                    }
                }
            }
        }
        return count;
    }

    public int calculateTotalDownloadsForAudioItem(DigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("completed")) {
                for (ItemLine line : order.getItemLines()) {
                    if (line.getItem().equals(audioItem) && 
                        audioItem.getOption().equals("Downloadable")) {
                        totalDownloads += line.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:35:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
