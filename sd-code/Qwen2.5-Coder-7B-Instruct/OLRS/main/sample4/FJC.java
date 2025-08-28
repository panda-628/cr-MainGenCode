/**
 * Represents an Online Library System (OLS) where customers can order different library items.
 */
 class OnlineLibrarySystem {
    private List<Order> orders;

    /**
     * Constructor to initialize the Online Library System.
     */
    public OnlineLibrarySystem() {
        this.orders = new ArrayList<>();
    }

    /**
     * Adds a new item line to an order.
     * @param order The order to add the item line to.
     * @param itemLine The item line to add.
     * @return true if the item line was added, false if validation fails.
     */
    public boolean addItemLineToOrder(Order order, ItemLine itemLine) {
        if (order.getStatus() != OrderStatus.PENDING) {
            return false;
        }
        if (itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }
        if (order.getItemLines().contains(itemLine)) {
            return false;
        }
        order.addItemLine(itemLine);
        LibraryItemStatus newStatus = itemLine.getLibraryItem() instanceof BookItem || itemLine.getLibraryItem() instanceof DiscDigitalItem ? LibraryItemStatus.HOLD : LibraryItemStatus.AVAILABLE;
        itemLine.getLibraryItem().setStatus(newStatus);
        return true;
    }

    /**
     * Removes an item line from an existing order.
     * @param order The order to remove the item line from.
     * @param itemLine The item line to remove.
     * @return the updated count of item lines in the order, or -1 if the order is completed.
     */
    public int removeItemLineFromOrder(Order order, ItemLine itemLine) {
        if (order.getStatus() == OrderStatus.COMPLETED) {
            return -1;
        }
        if (!order.getItemLines().contains(itemLine)) {
            return order.getItemLines().size();
        }
        order.removeItemLine(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
            libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
        }
        return order.getItemLines().size();
    }

    /**
     * Handles an existing order.
     * @param order The order to handle.
     */
    public void handleOrder(Order order) {
        order.setStatus(OrderStatus.COMPLETED);
        for (ItemLine itemLine : order.getItemLines()) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem || libraryItem instanceof DiscDigitalItem) {
                libraryItem.setStatus(LibraryItemStatus.LOAN);
            }
        }
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param audioItem The Audio digital item to calculate downloads for.
     * @return the total download count.
     */
    public int calculateTotalDownloads(AudioDigitalItem audioItem) {
        int totalDownloads = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() == audioItem && itemLine.getLibraryItem() instanceof AudioDigitalItem && ((AudioDigitalItem) itemLine.getLibraryItem()).getDownloadOption() == DownloadOption.DOWNLOADABLE) {
                        totalDownloads += itemLine.getQuantity();
                    }
                }
            }
        }
        return totalDownloads;
    }

    /**
     * Counts all completed orders that include print-format book items.
     * @return the total order count.
     */
    public int countCompletedOrdersWithPrintFormatBookItems() {
        int orderCount = 0;
        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                for (ItemLine itemLine : order.getItemLines()) {
                    if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getFormat() == BookFormat.PRINT) {
                        orderCount++;
                        break;
                    }
                }
            }
        }
        return orderCount;
    }
}

/**
 * Represents an order in the Online Library System.
 */
class Order {
    private OrderStatus status;
    private List<ItemLine> itemLines;

    /**
     * Constructor to initialize an order.
     */
    public Order() {
        this.status = OrderStatus.PENDING;
        this.itemLines = new ArrayList<>();
    }

    /**
     * Adds an item line to the order.
     * @param itemLine The item line to add.
     */
    public void addItemLine(ItemLine itemLine) {
        itemLines.add(itemLine);
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     */
    public void removeItemLine(ItemLine itemLine) {
        itemLines.remove(itemLine);
    }

    /**
     * Getter for the order status.
     * @return the order status.
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Setter for the order status.
     * @param status The order status to set.
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Getter for the item lines.
     * @return the item lines.
     */
    public List<ItemLine> getItemLines() {
        return itemLines;
    }
}

/**
 * Represents an item line in an order.
 */
class ItemLine {
    private LibraryItem libraryItem;
    private int quantity;

    /**
     * Constructor to initialize an item line.
     * @param libraryItem The library item in the item line.
     * @param quantity The quantity of the library item.
     */
public ItemLine() {
    }
    public ItemLine(LibraryItem libraryItem, int quantity) {
        this.libraryItem = libraryItem;
        this.quantity = quantity;
    }

    /**
     * Getter for the library item.
     * @return the library item.
     */
    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    /**
     * Setter for the library item.
     * @param libraryItem The library item to set.
     */
    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }

    /**
     * Getter for the quantity.
     * @return the quantity.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Setter for the quantity.
     * @param quantity The quantity to set.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents a library item in the Online Library System.
 */
class LibraryItem {
    private LibraryItemStatus status;

    /**
     * Constructor to initialize a library item.
     * @param status The status of the library item.
     */
public LibraryItem() {
    }
    public LibraryItem(LibraryItemStatus status) {
        this.status = status;
    }

    /**
     * Getter for the status.
     * @return the status.
     */
    public LibraryItemStatus getStatus() {
        return status;
    }

    /**
     * Setter for the status.
     * @param status The status to set.
     */
    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents a book item in the Online Library System.
 */
class BookItem extends LibraryItem {
    private BookFormat format;

    /**
     * Constructor to initialize a book item.
     * @param format The format of the book item.
     * @param status The status of the book item.
     */
public BookItem() {
    }
    public BookItem(BookFormat format, LibraryItemStatus status) {
        super(status);
        this.format = format;
    }

    /**
     * Getter for the format.
     * @return the format.
     */
    public BookFormat getFormat() {
        return format;
    }

    /**
     * Setter for the format.
     * @param format The format to set.
     */
    public void setFormat(BookFormat format) {
        this.format = format;
    }
}

/**
 * Represents a digital item in the Online Library System.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption downloadOption;

    /**
     * Constructor to initialize a digital item.
     * @param downloadOption The download option of the digital item.
     * @param status The status of the digital item.
     */
public DigitalItem() {
    }
    public DigitalItem(DigitalItemOption downloadOption, LibraryItemStatus status) {
        super(status);
        this.downloadOption = downloadOption;
    }

    /**
     * Getter for the download option.
     * @return the download option.
     */
    public DigitalItemOption getDownloadOption() {
        return downloadOption;
    }

    /**
     * Setter for the download option.
     * @param downloadOption The download option to set.
     */
    public void setDownloadOption(DigitalItemOption downloadOption) {
        this.downloadOption = downloadOption;
    }
}

/**
 * Represents an audio digital item in the Online Library System.
 */
class AudioDigitalItem extends DigitalItem {
    /**
     * Constructor to initialize an audio digital item.
     * @param downloadOption The download option of the audio digital item.
     * @param status The status of the audio digital item.
     */
public AudioDigitalItem() {
    }
    public AudioDigitalItem(DigitalItemOption downloadOption, LibraryItemStatus status) {
        super(downloadOption, status);
    }
}

/**
 * Represents a video digital item in the Online Library System.
 */
class VideoDigitalItem extends DigitalItem {
    /**
     * Constructor to initialize a video digital item.
     * @param downloadOption The download option of the video digital item.
     * @param status The status of the video digital item.
     */
public VideoDigitalItem() {
    }
    public VideoDigitalItem(DigitalItemOption downloadOption, LibraryItemStatus status) {
        super(downloadOption, status);
    }
}

/**
 * Represents a disc digital item in the Online Library System.
 */
class DiscDigitalItem extends DigitalItem {
    /**
     * Constructor to initialize a disc digital item.
     * @param downloadOption The download option of the disc digital item.
     * @param status The status of the disc digital item.
     */
public DiscDigitalItem() {
    }
    public DiscDigitalItem(DigitalItemOption downloadOption, LibraryItemStatus status) {
        super(downloadOption, status);
    }
}

/**
 * Represents the status of an order in the Online Library System.
 */
enum OrderStatus {
    PENDING,
    COMPLETED
}

/**
 * Represents the format of a book item in the Online Library System.
 */
enum BookFormat {
    PRINT,
    EBOOK
}

/**
 * Represents the download option of a digital item in the Online Library System.
 */
enum DigitalItemOption {
    DOWNLOADABLE,
    DISC
}

/**
 * Represents the status of a library item in the Online Library System.
 */
enum LibraryItemStatus {
    AVAILABLE,
    HOLD,
    LOAN
}
/*=== COMPILE LOG ===
2025-06-29 22:33:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Order> orders;
            ^
  符号:   类 List
  位置: 类 OnlineLibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:115: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:161: 错误: 找不到符号
    public List<ItemLine> getItemLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:11: 错误: 找不到符号
        this.orders = new ArrayList<>();
                          ^
  符号:   类 ArrayList
  位置: 类 OnlineLibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:81: 错误: 找不到符号
                    if (itemLine.getLibraryItem() == audioItem && itemLine.getLibraryItem() instanceof AudioDigitalItem && ((AudioDigitalItem) itemLine.getLibraryItem()).getDownloadOption() == DownloadOption.DOWNLOADABLE) {
                                                                                                                                                                                                 ^
  符号:   变量 DownloadOption
  位置: 类 OnlineLibrarySystem
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:122: 错误: 找不到符号
        this.itemLines = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Order
6 个错误
=== END COMPILE LOG ===*/
