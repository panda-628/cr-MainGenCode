/**
 * Represents an order in the Online Library System.
 */
 class Order {
    private String status;
    private ItemLine itemLines;

    public Order() {
        this.status = "Pending";
        this.itemLines = new ItemLine();
    }

    /**
     * Adds a new item line to the order.
     * @param itemLine The item line to add.
     * @return True if item line added, false if validation fails.
     * @throws IllegalArgumentException If the order is not in Pending status or the library item is not available.
     */
    public boolean addItemLine(ItemLine itemLine) {
        if (!this.status.equals("Pending")) {
            throw new IllegalArgumentException("Order must be in Pending status.");
        }
        LibraryItem item = itemLine.getLibraryItem();
        if (item.getStatus().equals("Hold") || item.getStatus().equals("Loan")) {
            throw new IllegalArgumentException("Library item must be available.");
        }
        if (itemLines.contains(item)) {
            return false;
        }
        itemLines.add(itemLine);
        if (item instanceof BookItem && ((BookItem) item).getType().equals("print") || item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("disc")) {
            item.setStatus("Hold");
        }
        return true;
    }

    /**
     * Removes an item line from the order.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order or -1 if order is completed.
     * @throws IllegalArgumentException If the order is completed.
     */
    public int removeItemLine(ItemLine itemLine) {
        if (this.status.equals("Completed")) {
            return -1;
        }
        LibraryItem item = itemLine.getLibraryItem();
        if (!itemLines.contains(item)) {
            return itemLines.getCount();
        }
        itemLines.remove(itemLine);
        if (item instanceof BookItem && ((BookItem) item).getType().equals("print") || item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("disc")) {
            item.setStatus("Available");
        }
        return itemLines.getCount();
    }

    /**
     * Handles an existing order.
     * @throws IllegalArgumentException If the order is already completed.
     */
    public void handleOrder() {
        if (this.status.equals("Completed")) {
            throw new IllegalArgumentException("Order is already completed.");
        }
        this.status = "Completed";
        for (ItemLine itemLine : itemLines.getItems()) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).getType().equals("print") || item instanceof DigitalItem && ((DigitalItem) item).getOption().equals("disc")) {
                item.setStatus("Loan");
            }
        }
    }

    /**
     * Calculates the total downloads for a specific Audio digital item.
     * @param audioItem The audio item to calculate downloads for.
     * @return Total download count.
     */
    public int getTotalDownloads(AudioItem audioItem) {
        int totalDownloads = 0;
        for (ItemLine itemLine : itemLines.getItems()) {
            LibraryItem item = itemLine.getLibraryItem();
            if (item instanceof AudioItem && item.equals(audioItem) && ((AudioItem) item).getOption().equals("downloadable")) {
                totalDownloads += itemLine.getQuantity();
            }
        }
        return totalDownloads;
    }

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ItemLine getItemLines() {
        return itemLines;
    }

    public void setItemLines(ItemLine itemLines) {
        this.itemLines = itemLines;
    }
}

/**
 * Represents a line item in an order.
 */
 class ItemLine {
    private LibraryItem libraryItem;
    private int quantity;

    public ItemLine() {
        this.quantity = 0;
    }

    /**
     * Adds a new item line.
     * @param itemLine The item line to add.
     */
    public void add(ItemLine itemLine) {
        this.libraryItem = itemLine.getLibraryItem();
        this.quantity = itemLine.getQuantity();
    }

    /**
     * Removes an item line.
     * @param itemLine The item line to remove.
     */
    public void remove(ItemLine itemLine) {
        this.libraryItem = null;
        this.quantity = 0;
    }

    /**
     * Returns the count of item lines.
     * @return The count of item lines.
     */
    public int getItemCount() {
        return quantity;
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
 class LibraryItem {
    private String status;

    public LibraryItem() {
        this.status = "Available";
    }

    /**
     * Sets the status of the library item.
     * @param status The status to set.
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns the status of the library item.
     * @return The status of the library item.
     */
    public String getStatus() {
        return status;
    }
}

/**
 * Represents a book item.
 */
 class BookItem extends LibraryItem {
    private String type;

    public BookItem() {
        this.type = "print";
    }

    /**
     * Sets the type of the book item.
     * @param type The type to set.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Returns the type of the book item.
     * @return The type of the book item.
     */
    public String getType() {
        return type;
    }
}

/**
 * Represents a digital item.
 */
 class DigitalItem extends LibraryItem {
    private String option;

    public DigitalItem() {
        this.option = "downloadable";
    }

    /**
     * Sets the option of the digital item.
     * @param option The option to set.
     */
    public void setOption(String option) {
        this.option = option;
    }

    /**
     * Returns the option of the digital item.
     * @return The option of the digital item.
     */
    public String getOption() {
        return option;
    }
}

/**
 * Represents an audio item.
 */
 class AudioItem extends DigitalItem {
    private String type;

    public AudioItem() {
        this.type = "audio";
    }

    /**
     * Sets the type of the audio item.
     * @param type The type to set.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Returns the type of the audio item.
     * @return The type of the audio item.
     */
    public String getType() {
        return type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:27: 错误: 找不到符号
        if (itemLines.contains(item)) {
                     ^
  符号:   方法 contains(LibraryItem)
  位置: 类型为ItemLine的变量 itemLines
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:48: 错误: 找不到符号
        if (!itemLines.contains(item)) {
                      ^
  符号:   方法 contains(LibraryItem)
  位置: 类型为ItemLine的变量 itemLines
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:49: 错误: 找不到符号
            return itemLines.getCount();
                            ^
  符号:   方法 getCount()
  位置: 类型为ItemLine的变量 itemLines
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:55: 错误: 找不到符号
        return itemLines.getCount();
                        ^
  符号:   方法 getCount()
  位置: 类型为ItemLine的变量 itemLines
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:67: 错误: 找不到符号
        for (ItemLine itemLine : itemLines.getItems()) {
                                          ^
  符号:   方法 getItems()
  位置: 类型为ItemLine的变量 itemLines
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample2\src\FJC.java:82: 错误: 找不到符号
        for (ItemLine itemLine : itemLines.getItems()) {
                                          ^
  符号:   方法 getItems()
  位置: 类型为ItemLine的变量 itemLines
6 个错误
=== END COMPILE LOG ===*/
