 class LibraryItem {
    private String libraryItemId;
    private String status;
    private boolean available;
    private boolean hold;
    private boolean loan;

public LibraryItem() {
    }
    public String getLibraryItemId() {
        return libraryItemId;
    }

    public void setLibraryItemId(String libraryItemId) {
        this.libraryItemId = libraryItemId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isHold() {
        return hold;
    }

    public void setHold(boolean hold) {
        this.hold = hold;
    }

    public boolean isLoan() {
        return loan;
    }

    public void setLoan(boolean loan) {
        this.loan = loan;
    }
}

 class BookItem extends LibraryItem {
    private boolean eBook;
    private boolean printFormat;

public BookItem() {
    }
    public boolean isEBook() {
        return eBook;
    }

    public void setEBook(boolean eBook) {
        this.eBook = eBook;
    }

    public boolean isPrintFormat() {
        return printFormat;
    }

    public void setPrintFormat(boolean printFormat) {
        this.printFormat = printFormat;
    }
}

 class DigitalItem extends LibraryItem {
    private boolean audioItem;
    private boolean videoItem;
    private boolean downloadable;
    private boolean disc;

public DigitalItem() {
    }
    public boolean isAudioItem() {
        return audioItem;
    }

    public void setAudioItem(boolean audioItem) {
        this.audioItem = audioItem;
    }

    public boolean isVideoItem() {
        return videoItem;
    }

    public void setVideoItem(boolean videoItem) {
        this.videoItem = videoItem;
    }

    public boolean isDownloadable() {
        return downloadable;
    }

    public void setDownloadable(boolean downloadable) {
        this.downloadable = downloadable;
    }

    public boolean isDisc() {
        return disc;
    }

    public void setDisc(boolean disc) {
        this.disc = disc;
    }
}

 class ItemLine {
    private LibraryItem libraryItem;
    private int quantity;

public ItemLine() {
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

 class Order {
    private String orderId;
    private String orderStatus;
    private List<ItemLine> orderLines;

public Order() {
    }
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<ItemLine> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(List<ItemLine> orderLines) {
        this.orderLines = orderLines;
    }

    /**
     * Add a new item line to order.
     * @param itemLine The item line to add.
     * @return true if item line added, false if validation fails.
     */
    public boolean addOrderLine(ItemLine itemLine) {
        if (!"Pending".equals(orderStatus) || itemLine.getLibraryItem().getStatus().equals("Hold") || itemLine.getLibraryItem().getStatus().equals("Loan")) {
            return false;
        }

        for (ItemLine line : orderLines) {
            if (line.getLibraryItem().getLibraryItemId().equals(itemLine.getLibraryItem().getLibraryItemId())) {
                return false;
            }
        }

        orderLines.add(itemLine);
        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat() || libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
            libraryItem.setHold(true);
        } else {
            libraryItem.setHold(false);
        }
        libraryItem.setAvailable(false);
        return true;
    }

    /**
     * Remove an item line from an existing order in Pending status.
     * @param itemLine The item line to remove.
     * @return The updated count of item lines in the order, -1 if failed.
     */
    public int removeOrderLine(ItemLine itemLine) {
        if (!"Pending".equals(orderStatus)) {
            return -1;
        }

        if (!orderLines.remove(itemLine)) {
            return -1;
        }

        LibraryItem libraryItem = itemLine.getLibraryItem();
        if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat() || libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
            libraryItem.setHold(false);
        }
        libraryItem.setAvailable(true);
        return orderLines.size();
    }

    /**
     * Handle an existing order. Update Order Status to "completed" and modify the library item’s status from hold to loan.
     * @throws Exception if the order status is not Pending.
     */
    public void handleOrder() throws Exception {
        if (!"Pending".equals(orderStatus)) {
            throw new Exception("Order is not in Pending status.");
        }

        orderStatus = "Completed";
        for (ItemLine line : orderLines) {
            LibraryItem libraryItem = line.getLibraryItem();
            if (libraryItem instanceof BookItem && ((BookItem) libraryItem).isPrintFormat() || libraryItem instanceof DigitalItem && ((DigitalItem) libraryItem).isDisc()) {
                libraryItem.setLoan(true);
            }
        }
    }

    /**
     * Calculate the total downloads for a specific Audio digital item.
     * @param digitalItem The digital item to calculate downloads for.
     * @return Total download count.
     */
    public int calculateTotalDownloads(DigitalItem digitalItem) {
        if (!digitalItem.isAudioItem() || !digitalItem.isDownloadable()) {
            return 0;
        }

        int totalDownloads = 0;
        for (ItemLine line : orderLines) {
            LibraryItem item = line.getLibraryItem();
            if (item.getLibraryItemId().equals(digitalItem.getLibraryItemId()) && item.getStatus().equals("Completed")) {
                totalDownloads += line.getQuantity();
            }
        }
        return totalDownloads;
    }

    /**
     * Count all completed orders that include print-format book items.
     * @return Total order count (0 if none).
     */
    public int countCompletedOrdersWithPrintFormatBookItems() {
        int count = 0;
        for (ItemLine line : orderLines) {
            LibraryItem item = line.getLibraryItem();
            if (item instanceof BookItem && ((BookItem) item).isPrintFormat() && item.getStatus().equals("Completed")) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:133: 错误: 找不到符号
    private List<ItemLine> orderLines;
            ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:151: 错误: 找不到符号
    public List<ItemLine> getOrderLines() {
           ^
  符号:   类 List
  位置: 类 Order
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample9\src\FJC.java:155: 错误: 找不到符号
    public void setOrderLines(List<ItemLine> orderLines) {
                              ^
  符号:   类 List
  位置: 类 Order
3 个错误
=== END COMPILE LOG ===*/
