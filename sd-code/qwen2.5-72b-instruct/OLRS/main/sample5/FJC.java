import java.util.ArrayList;
import java.util.List;

// Abstract base class for library items
abstract class LibraryItem {
    private String id;
    private String title;
    private String status; // Available, Hold, Loan

public LibraryItem() {
    }
    public LibraryItem(String id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

// BookItem class extends LibraryItem
class BookItem extends LibraryItem {
    private String format; // eBook or Print

public BookItem() {
    }
    public BookItem(String id, String title, String status, String format) {
        super(id, title, status);
        this.format = format;
    }

    // Getters and Setters
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
}

// DigitalItem class extends LibraryItem
class DigitalItem extends LibraryItem {
    private String type; // Audio or Video
    private String option; // Downloadable or Disc

public DigitalItem() {
    }
    public DigitalItem(String id, String title, String status, String type, String option) {
        super(id, title, status);
        this.type = type;
        this.option = option;
    }

    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getOption() { return option; }
    public void setOption(String option) { this.option = option; }
}

// ItemLine class represents an item in an order
class ItemLine {
    private String id;
    private int quantity;
    private LibraryItem libraryItem;

public ItemLine() {
    }
    public ItemLine(String id, int quantity, LibraryItem libraryItem) {
        this.id = id;
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LibraryItem getLibraryItem() { return libraryItem; }
    public void setLibraryItem(LibraryItem libraryItem) { this.libraryItem = libraryItem; }
}

// Order class represents an order placed by a customer
class Order {
    private String id;
    private String status; // Pending or Completed
    private List<ItemLine> itemLines;

    public Order(String id, String status) {
        this.id = id;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<ItemLine> getItemLines() { return itemLines; }
    public void setItemLines(List<ItemLine> itemLines) { this.itemLines = itemLines; }

    /**
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if the item line is added successfully, false otherwise.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!this.status.equals("Pending")) {
            return false; // Order must be in Pending status
        }
        if (!itemLine.getLibraryItem().getStatus().equals("Available")) {
            return false; // Library item must be available
        }
        for (ItemLine existingLine : itemLines) {
            if (existingLine.getLibraryItem().getId().equals(itemLine.getLibraryItem().getId())) {
                return false; // No duplicate item lines
            }
        }
        itemLines.add(itemLine);

        // Update library item status if applicable
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc"))) {
            libraryItem.setStatus("Hold");
        }

        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines, or -1 if the operation fails.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!this.status.equals("Pending")) {
            return -1; // Order must be in Pending status
        }
        boolean removed = itemLines.removeIf(line -> line.getId().equals(itemLine.getId()));
        if (!removed) {
            return -1; // Item line not found
        }

        // Reset library item status if applicable
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
            (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc"))) {
            if (libraryItem.getStatus().equals("Hold")) {
                libraryItem.setStatus("Available");
            }
        }

        return itemLines.size();
    }

    /**
     * Handle the order by updating its status and associated library items.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if ((libraryItem instanceof BookItem && ((BookItem) libraryItem).getFormat().equals("Print")) ||
                (libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).getOption().equals("Disc"))) {
                libraryItem.setStatus("Loan");
            }
        }
    }
}

// Customer class represents a customer who places orders
class Customer {
    private String id;
    private String name;
    private List<Order> orders;

public Customer() {
        this.orders = new ArrayList<>();
    }
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.orders = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }

    /**
     * Calculate the total downloads for a specific Audio digital item.
     * @param audioItem The Audio digital item to calculate downloads for.
     * @return The total download count, or 0 if no downloads.
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("Completed")) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem instanceof DigitalItem &&
                        ((DigitalItem) libraryItem).getType().equals("Audio") &&
                        ((DigitalItem) libraryItem).getOption().equals("Downloadable") &&
                        libraryItem.getId().equals(audioItem.getId())) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Count all completed orders that include print-format book items.
     * @return The total count of such orders, or 0 if none.
     */
    public int countCompletedOrdersWithPrintBooks() {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("Completed")) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem libraryItem = itemLine.getLibraryItem();
                    if (libraryItem instanceof BookItem &&
                        ((BookItem) libraryItem).getFormat().equals("Print")) {
                        count++;
                        break; // Count each order only once
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:36:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
