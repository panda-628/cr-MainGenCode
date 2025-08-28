import java.util.*;

/**
 * Represents a customer who can place orders.
 */
 class Customer {
    private String id;
    private List<Order> orders;

    /**
     * Constructor.
     * @param id Customer ID
     */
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

    public void setId(String id) {
        this.id = id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

/**
 * Represents an order placed by a customer.
 */
 class Order {
    private String id;
    private Customer customer;
    private List<ItemLine> itemLines;
    private String status;

    /**
     * Constructor.
     * @param id Order ID
     * @param customer Customer who placed the order
     */
    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.itemLines = new ArrayList<>();
        this.status = "Pending";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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
     * @param itemLine Item line to add
     * @return true if item line added, false if validation fails
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals("Pending") || itemLines.stream().anyMatch(il -> il.getLibraryItem() == itemLine.getLibraryItem())) {
            return false;
        }
        itemLines.add(itemLine);
        LibraryItem item = itemLine.getLibraryItem();
        if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
            item.setStatus("Hold");
        } else if (item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
            item.setStatus("Hold");
        }
        return true;
    }

    /**
     * Removes an item line from an existing order in Pending status.
     * @param itemLine Item line to remove
     * @return updated count of item lines in the order or -1 if failed
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!status.equals("Pending")) {
            return -1;
        }
        itemLines.remove(itemLine);
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus().equals("Hold")) {
            item.setStatus("Available");
        }
        return itemLines.size();
    }

    /**
     * Completes the order and updates the library item status.
     */
    public void completeOrder() {
        status = "Completed";
        for (ItemLine itemLine : itemLines) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
                item.setStatus("Loan");
            } else if (item instanceof DigitalItem && ((DigitalItem) item).isDisc()) {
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

    /**
     * Constructor.
     * @param libraryItem Library item in the item line
     * @param quantity Quantity of the library item
     */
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
 * Represents a library item.
 */
public abstract class LibraryItem {
    private String id;
    private String title;
    private String status;

    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     */
public LibraryItem() {
        this.status = "Available";
    }
    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.status = "Available";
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract boolean isAvailable();
}

/**
 * Represents a book item.
 */
public abstract class BookItem extends LibraryItem {
    private boolean isPrintFormat;

    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     * @param isPrintFormat true if the book is in print format
     */
public BookItem() {
    }
    public BookItem(String id, String title, boolean isPrintFormat) {
        super(id, title);
        this.isPrintFormat = isPrintFormat;
    }

    public boolean isPrintFormat() {
        return isPrintFormat;
    }

    public void setPrintFormat(boolean printFormat) {
        isPrintFormat = printFormat;
    }
}

/**
 * Represents an eBook item.
 */
 class eBook extends BookItem {
    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     */
public eBook() {
    }
    public eBook(String id, String title) {
        super(id, title, false);
    }
}

/**
 * Represents a print book item.
 */
 class PrintBook extends BookItem {
    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     */
public PrintBook() {
    }
    public PrintBook(String id, String title) {
        super(id, title, true);
    }
}

/**
 * Represents a digital item.
 */
public abstract class DigitalItem extends LibraryItem {
    private boolean isDownloadable;

    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     * @param isDownloadable true if the digital item is downloadable
     */
public DigitalItem() {
    }
    public DigitalItem(String id, String title, boolean isDownloadable) {
        super(id, title);
        this.isDownloadable = isDownloadable;
    }

    public boolean isDownloadable() {
        return isDownloadable;
    }

    public void setDownloadable(boolean downloadable) {
        isDownloadable = downloadable;
    }

    public boolean isDisc() {
        return false;
    }
}

/**
 * Represents an audio digital item.
 */
 class AudioItem extends DigitalItem {
    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     * @param isDownloadable true if the audio item is downloadable
     */
public AudioItem() {
    }
    public AudioItem(String id, String title, boolean isDownloadable) {
        super(id, title, isDownloadable);
    }

    @Override
    public boolean isDisc() {
        return false;
    }
}

/**
 * Represents a video digital item.
 */
 class VideoItem extends DigitalItem {
    /**
     * Constructor.
     * @param id Item ID
     * @param title Item title
     * @param isDownloadable true if the video item is downloadable
     */
public VideoItem() {
    }
    public VideoItem(String id, String title, boolean isDownloadable) {
        super(id, title, isDownloadable);
    }

    @Override
    public boolean isDisc() {
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:178: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:224: 错误: 类 BookItem 是公共的, 应在名为 BookItem.java 的文件中声明
public abstract class BookItem extends LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:278: 错误: 类 DigitalItem 是公共的, 应在名为 DigitalItem.java 的文件中声明
public abstract class DigitalItem extends LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:250: 错误: eBook不是抽象的, 并且未覆盖LibraryItem中的抽象方法isAvailable()
 class eBook extends BookItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:264: 错误: PrintBook不是抽象的, 并且未覆盖LibraryItem中的抽象方法isAvailable()
 class PrintBook extends BookItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:308: 错误: AudioItem不是抽象的, 并且未覆盖LibraryItem中的抽象方法isAvailable()
 class AudioItem extends DigitalItem {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample1\src\FJC.java:328: 错误: VideoItem不是抽象的, 并且未覆盖LibraryItem中的抽象方法isAvailable()
 class VideoItem extends DigitalItem {
 ^
7 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
public BookItem() {
}
public DigitalItem() {
}
public eBook() {
}
public PrintBook() {
}
public AudioItem() {
}
public VideoItem() {
}
