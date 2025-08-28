/**
 * Represents an order in the Online Library System.
 */
 class Order {
    private String orderId;
    private List<ItemLine> itemLines;
    private String status;

    public Order(String orderId) {
        this.orderId = orderId;
        this.itemLines = new ArrayList<>();
        this.status = "Pending";
    }

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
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
     * Add a new item line to the order.
     * @param libraryItem The library item to add.
     * @param quantity The quantity of the item.
     * @return True if the item line was added successfully, false otherwise.
     */
    public boolean addItemLine(LibraryItem libraryItem, int quantity) {
        if (!"Pending".equals(status)) {
            return false;
        }

        if (libraryItem.getStatus() != LibraryItemStatus.AVAILABLE) {
            return false;
        }

        for (ItemLine line : itemLines) {
            if (line.getLibraryItem().equals(libraryItem)) {
                return false;
            }
        }

        if (libraryItem instanceof BookItem) {
            BookItem bookItem = (BookItem) libraryItem;
            if (bookItem instanceof PrintBookItem) {
                bookItem.setStatus(LibraryItemStatus.HOLD);
            }
        } else if (libraryItem instanceof DigitalItem) {
            DigitalItem digitalItem = (DigitalItem) libraryItem;
            if (digitalItem instanceof DiscDigitalItem) {
                digitalItem.setStatus(LibraryItemStatus.HOLD);
            }
        }

        itemLines.add(new ItemLine(libraryItem, quantity));
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines if successful, -1 otherwise.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!"Pending".equals(status)) {
            return -1;
        }

        if (itemLines.remove(itemLine)) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem instanceof PrintBookItem) {
                    bookItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem instanceof DiscDigitalItem) {
                    digitalItem.setStatus(LibraryItemStatus.AVAILABLE);
                }
            }
            return itemLines.size();
        }

        return -1;
    }

    /**
     * Handle an existing order by completing it and updating library item status.
     */
    public void handleOrder() {
        this.status = "Completed";
        for (ItemLine line : itemLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem instanceof PrintBookItem) {
                    bookItem.setStatus(LibraryItemStatus.LOAN);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem instanceof DiscDigitalItem) {
                    digitalItem.setStatus(LibraryItemStatus.LOAN);
                }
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

    // Getters and Setters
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
    private String itemId;
    private LibraryItemStatus status;

public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
    }
    public LibraryItem(String itemId) {
        this.itemId = itemId;
        this.status = LibraryItemStatus.AVAILABLE;
    }

    // Getters and Setters
    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

/**
 * Represents the status of a library item.
 */
enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
}

/**
 * Represents a book item.
 */
public abstract class BookItem extends LibraryItem {
public BookItem() {
    }
    public BookItem(String itemId) {
        super(itemId);
    }
}

/**
 * Represents a print book item.
 */
 class PrintBookItem extends BookItem {
public PrintBookItem() {
    }
    public PrintBookItem(String itemId) {
        super(itemId);
    }
}

/**
 * Represents a digital item.
 */
public abstract class DigitalItem extends LibraryItem {
    private DigitalItemOption option;

public DigitalItem() {
    }
    public DigitalItem(String itemId, DigitalItemOption option) {
        super(itemId);
        this.option = option;
    }

    // Getters and Setters
    public DigitalItemOption getOption() {
        return option;
    }

    public void setOption(DigitalItemOption option) {
        this.option = option;
    }
}

/**
 * Represents the option of a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

/**
 * Represents an audio digital item.
 */
 class AudioDigitalItem extends DigitalItem {
public AudioDigitalItem() {
    }
    public AudioDigitalItem(String itemId, DigitalItemOption option) {
        super(itemId, option);
    }
}

/**
 * Represents a video digital item.
 */
 class VideoDigitalItem extends DigitalItem {
public VideoDigitalItem() {
    }
    public VideoDigitalItem(String itemId, DigitalItemOption option) {
        super(itemId, option);
    }
}

/**
 * Represents a disc digital item.
 */
 class DiscDigitalItem extends DigitalItem {
public DiscDigitalItem() {
    }
    public DiscDigitalItem(String itemId, DigitalItemOption option) {
        super(itemId, option);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:161: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:198: 错误: 类 BookItem 是公共的, 应在名为 BookItem.java 的文件中声明
public abstract class BookItem extends LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:216: 错误: 类 DigitalItem 是公共的, 应在名为 DigitalItem.java 的文件中声明
public abstract class DigitalItem extends LibraryItem {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:6: 错误: 找不到符号
    private List<ItemLine> itemLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:24: 错误: 找不到符号
public LibraryItem() {
    }
    public List<ItemLine> getItemLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:28: 错误: 找不到符号
    public void setItemLines(List<ItemLine> itemLines) {
                             ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample8\src\FJC.java:11: 错误: 找不到符号
        this.itemLines = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Order
7 个错误
=== END COMPILE LOG ===*/
=== END COMPILE LOG ===*/
错误
=== END COMPILE LOG ===*/
