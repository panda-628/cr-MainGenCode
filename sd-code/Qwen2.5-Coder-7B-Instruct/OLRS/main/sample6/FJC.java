import java.util.*;

/**
 * Represents a library item with a status.
 */
 class LibraryItem {
    private String id;
    private String title;
    private String status;

    /**
     * Constructor to initialize a library item.
     * @param id The unique identifier of the library item.
     * @param title The title of the library item.
     * @param status The current status of the library item.
     */
public LibraryItem() {
    }
    public LibraryItem(String id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    // Getters and Setters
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

/**
 * Represents a book item with additional properties for book format.
 */
 class BookItem extends LibraryItem {
    private String format;

    /**
     * Constructor to initialize a book item.
     * @param id The unique identifier of the book item.
     * @param title The title of the book item.
     * @param status The current status of the book item.
     * @param format The format of the book item (eBook or print).
     */
public BookItem() {
    }
    public BookItem(String id, String title, String status, String format) {
        super(id, title, status);
        this.format = format;
    }

    // Getters and Setters
    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}

/**
 * Represents a digital item with additional properties for digital type and download option.
 */
 class DigitalItem extends LibraryItem {
    private String type;
    private String downloadOption;

    /**
     * Constructor to initialize a digital item.
     * @param id The unique identifier of the digital item.
     * @param title The title of the digital item.
     * @param status The current status of the digital item.
     * @param type The type of the digital item (audio or video).
     * @param downloadOption The download option of the digital item (disc or downloadable).
     */
public DigitalItem() {
    }
    public DigitalItem(String id, String title, String status, String type, String downloadOption) {
        super(id, title, status);
        this.type = type;
        this.downloadOption = downloadOption;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDownloadOption() {
        return downloadOption;
    }

    public void setDownloadOption(String downloadOption) {
        this.downloadOption = downloadOption;
    }
}

/**
 * Represents an item line with a quantity and a reference to a LibraryItem.
 */
 class ItemLine {
    private int quantity;
    private LibraryItem libraryItem;

    /**
     * Constructor to initialize an item line.
     * @param quantity The quantity of the item line.
     * @param libraryItem The library item associated with the item line.
     */
public ItemLine() {
    }
    public ItemLine(int quantity, LibraryItem libraryItem) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
    }

    // Getters and Setters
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
 * Represents an order with a status and a list of ItemLines.
 */
 class Order {
    private String id;
    private String status;
    private List<ItemLine> itemLines;

    /**
     * Constructor to initialize an order.
     * @param id The unique identifier of the order.
     * @param status The current status of the order.
     */
    public Order(String id, String status) {
        this.id = id;
        this.status = status;
        this.itemLines = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
     * @param itemLine The item line to be added.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return false;
        }

        if (itemLines.stream().anyMatch(il -> il.getLibraryItem().getId().equals(itemLine.getLibraryItem().getId()))) {
            return false;
        }

        LibraryItem item = itemLine.getLibraryItem();
        if ((item instanceof BookItem && "print".equals(((BookItem) item).getFormat())) ||
            (item instanceof DigitalItem && "disc".equals(((DigitalItem) item).getDownloadOption()))) {
            item.setStatus("Hold");
        }

        itemLines.add(itemLine);
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to be removed.
     * @return the updated count of item lines in the order, or -1 if order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if ("Completed".equals(status)) {
            return -1;
        }

        LibraryItem item = itemLine.getLibraryItem();
        if ((item instanceof BookItem && "print".equals(((BookItem) item).getFormat())) ||
            (item instanceof DigitalItem && "disc".equals(((DigitalItem) item).getDownloadOption()))) {
            item.setStatus("Available");
        }

        itemLines.remove(itemLine);
        return itemLines.size();
    }

    /**
     * Handles an existing order.
     * @return A message indicating the result of the order handling.
     */
    public String handleOrder() {
        setStatus("Completed");
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if ((item instanceof BookItem && "print".equals(((BookItem) item).getFormat())) ||
                (item instanceof DigitalItem && "disc".equals(((DigitalItem) item).getDownloadOption()))) {
                item.setStatus("Loan");
            }
        }
        return "Order handled successfully";
    }
}

/**
 * Represents an online library system with orders and items.
 */
 class OnlineLibrarySystem {
    private List<Order> orders;
    private List<LibraryItem> items;

    /**
     * Constructor to initialize the online library system.
     */
    public OnlineLibrarySystem() {
        this.orders = new ArrayList<>();
        this.items = new ArrayList<>();
    }

    // Getters and Setters
    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public void setItems(List<LibraryItem> items) {
        this.items = items;
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param audioItem The Audio digital item to calculate downloads for.
     * @return The total download count.
     */
    public int calculateTotalDownloads(DigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item.equals(audioItem) && item instanceof DigitalItem && "downloadable".equals(((DigitalItem) item).getDownloadOption())) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return The total order count.
     */
    public int countCompletedOrdersWithPrintBookItems() {
        int count = 0;
        for (Order order : orders) {
            if ("Completed".equals(order.getStatus())) {
                for (ItemLine itemLine : order.getItemLines()) {
                    LibraryItem item = itemLine.getLibraryItem();
                    if (item instanceof BookItem && "print".equals(((BookItem) item).getFormat())) {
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
2025-06-29 22:50:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
