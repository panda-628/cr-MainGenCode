import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a library item.
 */
 class LibraryItem {
    private String id;
    private String title;
    private String status;
    private LibraryItemType type;

public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
    }
    public LibraryItem(String id, String title, LibraryItemType type) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.status = LibraryItemStatus.AVAILABLE;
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

    public LibraryItemType getType() {
        return type;
    }

    public void setType(LibraryItemType type) {
        this.type = type;
    }
}

/**
 * Represents a library item type.
 */
enum LibraryItemType {
    BOOK, AUDIO, VIDEO
}

/**
 * Represents a library item status.
 */
enum LibraryItemStatus {
    AVAILABLE, HOLD, LOAN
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

    // Getters and Setters
    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

/**
 * Represents an order.
 */
class Order {
    private String id;
    private String status;
    private List<ItemLine> itemLines;

    public Order(String id) {
        this.id = id;
        this.status = OrderStatus.PENDING;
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
     * Add a new item line to the order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!status.equals(OrderStatus.PENDING) || itemLine.getItem().getStatus().equals(LibraryItemStatus.HOLD) || itemLine.getItem().getStatus().equals(LibraryItemStatus.LOAN)) {
            return false;
        }
        if (itemLines.stream().anyMatch(line -> line.getItem().getId().equals(itemLine.getItem().getId()))) {
            return false;
        }
        itemLines.add(itemLine);
        if (itemLine.getItem().getType() == LibraryItemType.BOOK && itemLine.getItem().getStatus().equals(LibraryItemStatus.AVAILABLE)) {
            itemLine.getItem().setStatus(LibraryItemStatus.HOLD);
        }
        return true;
    }

    /**
     * Remove an item line from the order.
     * @param itemLine The item line to remove.
     * @return updated count of item lines if successful, -1 if failed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (!status.equals(OrderStatus.PENDING)) {
            return -1;
        }
        if (itemLines.remove(itemLine)) {
            if (itemLine.getItem().getType() == LibraryItemType.BOOK && itemLine.getItem().getStatus().equals(LibraryItemStatus.HOLD)) {
                itemLine.getItem().setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size();
        }
        return itemLines.size();
    }

    /**
     * Handle the order by completing it.
     */
    public void handleOrder() {
        status = OrderStatus.COMPLETED;
        for (ItemLine itemLine : itemLines) {
            if (itemLine.getItem().getType() == LibraryItemType.BOOK && itemLine.getItem().getStatus().equals(LibraryItemStatus.HOLD)) {
                itemLine.getItem().setStatus(LibraryItemStatus.LOAN);
            }
        }
    }
}

/**
 * Represents the status of an order.
 */
enum OrderStatus {
    PENDING, COMPLETED
}

/**
 * Represents a digital item.
 */
class DigitalItem extends LibraryItem {
    private DigitalItemOption option;

public DigitalItem() {
    }
    public DigitalItem(String id, String title, DigitalItemOption option) {
        super(id, title, LibraryItemType.DIGITAL);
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
 * Represents an option for a digital item.
 */
enum DigitalItemOption {
    DOWNLOADABLE, DISC
}

/**
 * Represents a book item.
 */
class BookItem extends LibraryItem {
    private BookItemType type;

public BookItem() {
    }
    public BookItem(String id, String title, BookItemType type) {
        super(id, title, LibraryItemType.BOOK);
        this.type = type;
    }

    // Getters and Setters
    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

/**
 * Represents a type of book item.
 */
enum BookItemType {
    PRINT, ELECTRONIC
}

/**
 * Represents an audio digital item.
 */
class AudioDigitalItem extends DigitalItem {
public AudioDigitalItem() {
    }
    public AudioDigitalItem(String id, String title, DigitalItemOption option) {
        super(id, title, option);
    }
}

/**
 * Represents a video digital item.
 */
class VideoDigitalItem extends DigitalItem {
public VideoDigitalItem() {
    }
    public VideoDigitalItem(String id, String title, DigitalItemOption option) {
        super(id, title, option);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:18: 错误: 不兼容的类型: LibraryItemStatus无法转换为String
        this.status = LibraryItemStatus.AVAILABLE;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:109: 错误: 不兼容的类型: OrderStatus无法转换为String
        this.status = OrderStatus.PENDING;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:152: 错误: 不兼容的类型: LibraryItemStatus无法转换为String
            itemLine.getItem().setStatus(LibraryItemStatus.HOLD);
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:168: 错误: 不兼容的类型: LibraryItemStatus无法转换为String
                itemLine.getItem().setStatus(LibraryItemStatus.AVAILABLE);
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:179: 错误: 不兼容的类型: OrderStatus无法转换为String
        status = OrderStatus.COMPLETED;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:182: 错误: 不兼容的类型: LibraryItemStatus无法转换为String
                itemLine.getItem().setStatus(LibraryItemStatus.LOAN);
                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:202: 错误: 找不到符号
        super(id, title, LibraryItemType.DIGITAL);
                                        ^
  符号:   变量 DIGITAL
  位置: 类 LibraryItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample3\src\FJC.java:235: 错误: BookItem中的getType()无法覆盖LibraryItem中的getType()
    public BookItemType getType() {
                        ^
  返回类型BookItemType与LibraryItemType不兼容
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
8 个错误
=== END COMPILE LOG ===*/
