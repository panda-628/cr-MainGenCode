import java.util.ArrayList;
import java.util.List;

// LibraryItem class
public abstract class LibraryItem {
    private String status;

public LibraryItem() {
    }
    public LibraryItem(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable() {
        return "Available".equals(status);
    }

    public boolean isHold() {
        return "Hold".equals(status);
    }

    public boolean isLoan() {
        return "Loan".equals(status);
    }

    public abstract void changeStatus(String newStatus);
}

// BookItem class
 class BookItem extends LibraryItem {
    private String format;

public BookItem() {
    }
    public BookItem(String format) {
        super("Available");
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public boolean isPrintFormat() {
        return "Print".equals(format);
    }

    @Override
    public void changeStatus(String newStatus) {
        if ("Hold".equals(newStatus) && isPrintFormat()) {
            super.setStatus("Hold");
        } else {
            super.setStatus(newStatus);
        }
    }
}

// DigitalItem class
 class DigitalItem extends LibraryItem {
    private String option;

public DigitalItem() {
    }
    public DigitalItem(String option) {
        super("Available");
        this.option = option;
    }

    public String getOption() {
        return option;
    }

    public boolean isDownloadable() {
        return "Downloadable".equals(option);
    }

    @Override
    public void changeStatus(String newStatus) {
        if ("Hold".equals(newStatus)) {
            super.setStatus("Hold");
        } else {
            super.setStatus(newStatus);
        }
    }
}

// AudioItem class
 class AudioItem extends DigitalItem {
public AudioItem() {
    }
    public AudioItem(String option) {
        super(option);
    }
}

// VideoItem class
 class VideoItem extends DigitalItem {
public VideoItem() {
    }
    public VideoItem(String option) {
        super(option);
    }
}

// ItemLine class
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

    public int getQuantity() {
        return quantity;
    }
}

// Order class
 class Order {
    private List<ItemLine> orderLines;
    private String status;

    public Order() {
        this.orderLines = new ArrayList<>();
        this.status = "Pending";
    }

    public List<ItemLine> getOrderLines() {
        return orderLines;
    }

    public void addItemLine(ItemLine itemLine) {
        if ("Pending".equals(status) && !orderLines.stream().anyMatch(line -> line.getLibraryItem().equals(itemLine.getLibraryItem()))) {
            orderLines.add(itemLine);
            itemLine.getLibraryItem().changeStatus("Hold");
        }
    }

    public int removeItemLine(ItemLine itemLine) {
        if ("Pending".equals(status) && orderLines.remove(itemLine)) {
            itemLine.getLibraryItem().changeStatus("Available");
            return orderLines.size();
        } else if ("Completed".equals(status)) {
            return -1;
        }
        return -1;
    }

    public void completeOrder() {
        status = "Completed";
        for (ItemLine line : orderLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).isPrintFormat()) {
                item.changeStatus("Loan");
            } else if (item instanceof DigitalItem && ((DigitalItem) item).isDownloadable()) {
                item.changeStatus("Loan");
            }
        }
    }

    public int getTotalDownloads(AudioItem audioItem) {
        int totalDownloads = 0;
        for (ItemLine line : orderLines) {
            if (line.getLibraryItem().equals(audioItem) && line.getLibraryItem() instanceof AudioItem && ((AudioItem) line.getLibraryItem()).isDownloadable()) {
                totalDownloads += line.getQuantity();
            }
        }
        return totalDownloads;
    }

    public int countPrintFormatBookOrders() {
        int count = 0;
        for (ItemLine line : orderLines) {
            if (line.getLibraryItem() instanceof BookItem && ((BookItem) line.getLibraryItem()).isPrintFormat()) {
                count++;
            }
        }
        return count;
    }
}

// Customer class
 class Customer {
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample7\src\FJC.java:5: 错误: 类 LibraryItem 是公共的, 应在名为 LibraryItem.java 的文件中声明
public abstract class LibraryItem {
                ^
1 个错误
=== END COMPILE LOG ===*/
public LibraryItem() {
}
