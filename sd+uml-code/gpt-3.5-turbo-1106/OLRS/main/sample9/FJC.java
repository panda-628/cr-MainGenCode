/**
 * Add a new item line to the order.
 * @param itemLine The item line to be added to the order
 * @return true if item line added, false if validation fails
 */
public boolean addItemLine(ItemLine itemLine) {
    if (this.status == OrderStatus.PENDING && itemLine.getLibraryItem().getStatus() == LibraryItemStatus.AVAILABLE) {
        for (ItemLine line : itemLines) {
            if (line.getLibraryItem() == itemLine.getLibraryItem()) {
                return false; // Duplicate item line exists
            }
        }
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.HOLD);
        }
        itemLines.add(itemLine);
        return true;
    }
    return false;
}

/**
 * Remove an item line from an existing order in Pending status.
 * @param itemLine The item line to be removed from the order
 * @return The updated count of item lines in the order, or -1 if order is completed
 */
public int removeItemLine(ItemLine itemLine) {
    if (this.status == OrderStatus.PENDING) {
        itemLines.remove(itemLine);
        if (itemLine.getLibraryItem().getStatus() == LibraryItemStatus.HOLD) {
            if (itemLine.getLibraryItem() instanceof BookItem || (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DISC)) {
                itemLine.getLibraryItem().setStatus(LibraryItemStatus.AVAILABLE);
            }
        }
        return itemLines.size();
    }
    return -1;
}

/**
 * Handle an existing order.
 * Update Order Status to "completed" and modify the library item’s status from hold to loan.
 */
public void handleOrder() {
    this.setStatus(OrderStatus.COMPLETED);
    for (ItemLine itemLine : itemLines) {
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
        } else if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DISC) {
            itemLine.getLibraryItem().setStatus(LibraryItemStatus.LOAN);
        }
    }
}

/**
 * Count all completed orders that include print-format book items.
 * @return The total order count (0 if none)
 */
public int countPrintBookItemAppears() {
    int count = 0;
    for (ItemLine itemLine : itemLines) {
        if (itemLine.getLibraryItem() instanceof BookItem && ((BookItem) itemLine.getLibraryItem()).getType() == BookItemType.PRINT_FORMAT) {
            count++;
        }
    }
    return count;
}

/**
 * Calculate the total downloads for a specific Audio digital item.
 * @return The total download count (0 if none)
 */
public int calculateTotalDownloads() {
    int totalDownloads = 0;
    for (ItemLine itemLine : itemLines) {
        if (itemLine.getLibraryItem() instanceof DigitalItem && ((DigitalItem) itemLine.getLibraryItem()).getType() == DigitalItemType.AUDIO
                && ((DigitalItem) itemLine.getLibraryItem()).getOption() == DigitalItemOption.DOWNLOADABLE) {
            totalDownloads++;
        }
    }
    return totalDownloads;
}
/*=== COMPILE LOG ===
2025-06-29 03:22:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OLRS_sample9\src\FJC.java:6: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public boolean addItemLine(ItemLine itemLine) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
