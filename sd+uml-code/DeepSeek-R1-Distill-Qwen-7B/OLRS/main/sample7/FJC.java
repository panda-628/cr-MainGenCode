import java.util.ArrayList;
import java.util.List;

 enum OrderStatus {
    PENDING,
    COMPLETED
}

class Order {
    private List<ItemLine> itemLines;
    private OrderStatus status;

    public Order() {
        this.status = OrderStatus.PENDING;
    }

    public void addItemLine(ItemLine itemLine) {
        if (getStatus() != PENDING) {
            return false;
        }
        if (getItemLines().contains(itemLine)) {
            return false;
        }
        List<ItemLine> newLines = new ArrayList<>();
        newLines.add(itemLine);
        newLines.addAll(getItemLines());
        setItemLines(newLines);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (isAvailable(libraryItem)) {
            setLibraryItemStatus(libraryItem, HOLD);
        }
        return true;
    }

    public List<ItemLine> getItemLines() {
        return itemLines;
    }

    public void setItemLines(List<ItemLine> itemLines) {
        this.itemLines = itemLines;
    }

    public boolean removeItemLine(ItemLine itemLine) {
        if (getStatus() != PENDING) {
            return false;
        }
        List<ItemLine> lines = new ArrayList<>(getItemLines());
        int index = lines.indexOf(itemLine);
        if (index == -1) {
            return false;
        }
        lines.remove(index);
        setItemLines(lines);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (isAvailable(libraryItem)) {
            setLibraryItemStatus(libraryItem, available);
        } else {
            setLibraryItemStatus(libraryItem, HOLD);
        }
        return true;
    }

    public void handleOrder() {
        setStatus(COMPLETED);
        LibraryItem libraryItem = getItemLines().get(0).getLibraryItem();
        if (isBookFormat(libraryItem) || isDigitalFormat(libraryItem)) {
            setLibraryItemStatus(libraryItem, LOAN);
        }
    }

    private boolean isBookFormat(LibraryItem item) {
        return item instanceof BookItem;
    }

    private boolean isDigitalFormat(LibraryItem item) {
        return item instanceof DigitalItem;
    }

    private void setLibraryItem(LibraryItem item, String status) {
        setLibraryItemStatus(item, status);
    }

    private void setLibraryItemStatus(LibraryItem item, String status) {
        if (status.equals(Available)) {
            item.setAvailable(true);
        } else if (status.equals(Hold)) {
            item.setHold(true);
        } else if (status.equals(Loan)) {
            item.setLoan(true);
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    private static enum LibraryItemStatus {
        HOLD,
        AVAILABILITY,
        LOAN
    }

    private LibraryItemStatus[] statusArray;

 enum BookItemType {
        EBOOK,
        PRINT_FORMAT,
        VIDEO
    }

 enum DigitalItemOption {
        DISC
    }

 enum BookItemType {
        EBOOK,
        PRINT_FORMAT
    }
}

class ItemLine {
    private Integer quantity;
    private LibraryItem libraryItem;
    private String option;

    public ItemLine(Integer quantity, LibraryItem libraryItem, String option) {
        this.quantity = quantity;
        this.libraryItem = libraryItem;
        this.option = option;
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

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}

enum LibraryItem extends Object {
    private final BookItemType type;
    private final BookItem libraryItem;

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }

 enum CalculateTotalDownloads extends Object {
        // Not implemented as per model, but assuming it's a method
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:161: 错误: 需要'{'
enum LibraryItem extends Object {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:161: 错误: 此处需要枚举常量
enum LibraryItem extends Object {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:165: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:165: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:167: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:169: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:169: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:171: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:173: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:173: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:175: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:177: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:177: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:179: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:181: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:181: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:183: 错误: 需要',', '}'或';'
    }
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:185: 错误: 需要'{'
 enum CalculateTotalDownloads extends Object {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:185: 错误: 此处需要枚举常量
 enum CalculateTotalDownloads extends Object {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OLRS_sample7\src\FJC.java:188: 错误: 进行语法分析时已到达文件结尾
}
 ^
20 个错误
=== END COMPILE LOG ===*/
