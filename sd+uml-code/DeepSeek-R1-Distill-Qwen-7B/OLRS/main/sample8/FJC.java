package olsys;

// Online Library System
import java.util.ArrayList;
import java.util.List;

 class Order {
    private static final enum OrderStatus {
        PENDING,
        COMPLETED
    }

    private OrderStatus status;
    private List<ItemLine> itemLines;

    public Order() {
        this.status = OrderStatus.PENDING;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Order getStatus() {
        return status;
    }

    public void addItemLine(ItemLine itemLine) {
        if (getStatus().equals(PENDING) && 
            getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE &&
            !getItemLines().contains(itemLine)) {

            add(itemLine);
            if (getItemLines().get(0).getLibraryItem() instanceof BookItem &&
                ((BookItem) getItemLines().get(0).getLibraryItem()).getType() == BookItemType.PRINT) ||
                (getItemLines().get(0).getLibraryItem() instanceof DigitalItem &&
                ((DigitalItem) getItemLines().get(0).getLibraryItem()).getType() == DigitalItemType.DISC)) {
                setLibraryItem(LibraryItemStatus.HOLD);
            }
        }
        return true;
    }

    public boolean addItemLine(ItemLine itemLine) {
        // Implementation details
    }

    public int removeItemLine(ItemLine itemLine) {
        if (getStatus().equals(PENDING) && 
            getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE) {
            
            for (int i = 0; i < itemLines.size(); i++) {
                if (getItemLines().get(i).equals(itemLine)) {
                    remove(itemLines, i);
                    if (getItemLines().get(0).getLibraryItem() instanceof BookItem &&
                        ((BookItem) getItemLines().get(0).getLibraryItem()).getType() == BookItemType.PRINT) ||
                        (getItemLines().get(0).getLibraryItem() instanceof DigitalItem &&
                        ((DigitalItem) getItemLines().get(0).getLibraryItem()).getType() == DigitalItemType.DISC)) {
                        setLibraryItem(LibraryItemStatus.AVAILABLE);
                    }
                    return true;
                }
            }
        }
        return -1;
    }

    public void handleOrder() {
        if (getStatus() != PENDING) {
            return;
        }
        setStatus(COMPLETED);
        for (ItemLine itemLine : itemLines) {
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem.getType() == BookItemType.PRINT) {
                    setLibraryItem(LOAN);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem.getType() == DigitalItemType.DISC) {
                    setLibraryItem(LOAN);
                }
            }
        }
    }

    public void handleOrder() {
        // Implementation details
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }
}

 class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;

    public ItemLine() {
        this.quantity = null;
        this.libraryItem = null;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LibraryItem getLibraryItem() {
        return libraryItem;
    }

    public void setLibraryItem(LibraryItem libraryItem) {
        this.libraryItem = libraryItem;
    }
}

public abstract class LibraryItem {
    private enum LibraryItemStatus {
        AVAILABLE,
        HOLD,
        LOAN
    }

    private LibraryItemStatus status;
    private final Object libraryItem;

    public LibraryItem() {
        this.status = LibraryItemStatus.AVAILABLE;
    }

    public LibraryItemStatus getStatus() {
        return status;
    }

    public void setStatus(LibraryItemStatus status) {
        this.status = status;
    }
}

 class BookItem extends LibraryItem {
    private final BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;
    private BookItemType type;

    public BookItem() {
        super();
        this.type = BookItemType.PRINT;
    }

    public BookItemType getType() {
        return type;
    }

    public void setType(BookItemType type) {
        this.type = type;
    }
}

 class DigitalItem extends LibraryItem {
    private enum DigitalItemOption {
        DOWNLOABLE,
        DISC
    }

    private enum DigitalItemType {
        AUDIO,
        VIDEO
    }

    private DigitalItemOption option;
    private DigitalItemType type;

    public DigitalItem() {
        this.option = DigitalItemOption.DOWNLOABLE;
        this.type = DigitalItemType.AUDIO;
    }

    public DigitalItemDigitalItemOption getOption() {
        return option;
    }

    public void setOption(DigitalItemOption option) {
        this.option = option;
    }

    public DigitalItemType getType() {
        return type;
    }

    public void setType(DigitalItemType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:35: 错误: 非法的表达式开始
                ((BookItem) getItemLines().get(0).getLibraryItem()).getType() == BookItemType.PRINT) ||
                                                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:37: 错误: 需要';'
                ((DigitalItem) getItemLines().get(0).getLibraryItem()).getType() == DigitalItemType.DISC)) {
                                                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:56: 错误: 非法的表达式开始
                        ((BookItem) getItemLines().get(0).getLibraryItem()).getType() == BookItemType.PRINT) ||
                                                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample8\src\FJC.java:58: 错误: 需要';'
                        ((DigitalItem) getItemLines().get(0).getLibraryItem()).getType() == DigitalItemType.DISC)) {
                                                                                                                 ^
4 个错误
=== END COMPILE LOG ===*/
