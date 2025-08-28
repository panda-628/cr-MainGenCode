import java.util.ArrayList;
import java.util.List;

 class LibrarySystem {
 enum OrderStatus {
        PENDING,
        COMPLETED
    }

 enum LibraryItemStatus {
        AVAILABLE,
        HOLD,
        LOAN
    }

 enum BookItemType {
        EBOOK,
        PRINT_FORMAT
    }

 enum DigitalItemOption {
        DOWNLOADABLE,
        DISC
    }

 enum DigitalItemType {
        AUDIO,
        VIDEO
    }

 class Order {
        private OrderStatus status = OrderStatus.PENDING;
        private List<ItemLine> itemLines = new ArrayList<>();

        /**
         * Adds a new item line to the order if the order is in Pending status and the library item is available.
         * Modifies the library item's status based on its type.
         * @param itemLine The item line to add.
         * @return true if item line added, false if validation fails.
         */
        public boolean addItemLine(ItemLine itemLine) {
            if (status != OrderStatus.PENDING || itemLine.getLibraryItem().getStatus() != LibraryItemStatus.AVAILABLE) {
                return false;
            }
            for (ItemLine line : itemLines) {
                if (line.getLibraryItem().equals(itemLine.getLibraryItem())) {
                    return false;
                }
            }
            itemLines.add(itemLine);
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem instanceof BookItem) {
                BookItem bookItem = (BookItem) libraryItem;
                if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                    libraryItem.setStatus(LibraryItemStatus.HOLD);
                }
            } else if (libraryItem instanceof DigitalItem) {
                DigitalItem digitalItem = (DigitalItem) libraryItem;
                if (digitalItem.getType() == DigitalItemType.DISC) {
                    libraryItem.setStatus(LibraryItemStatus.HOLD);
                }
            }
            return true;
        }

        /**
         * Removes an item line from the order if the order is in Pending status.
         * Resets the library item's status if it was previously Hold.
         * @param itemLine The item line to remove.
         * @return updated count of item lines in the order, or -1 if validation fails.
         */
        public int removeItemLine(ItemLine itemLine) {
            if (status != OrderStatus.PENDING) {
                return -1;
            }
            if (!itemLines.remove(itemLine)) {
                return itemLines.size();
            }
            LibraryItem libraryItem = itemLine.getLibraryItem();
            if (libraryItem.getStatus() == LibraryItemStatus.HOLD) {
                libraryItem.setStatus(LibraryItemStatus.AVAILABLE);
            }
            return itemLines.size();
        }

        /**
         * Handles the order by updating its status to Completed and modifying the library item's status.
         */
        public void handleOrder() {
            status = OrderStatus.COMPLETED;
            for (ItemLine line : itemLines) {
                LibraryItem libraryItem = line.getLibraryItem();
                if (libraryItem instanceof BookItem) {
                    BookItem bookItem = (BookItem) libraryItem;
                    if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                        libraryItem.setStatus(LibraryItemStatus.LOAN);
                    }
                } else if (libraryItem instanceof DigitalItem) {
                    DigitalItem digitalItem = (DigitalItem) libraryItem;
                    if (digitalItem.getType() == DigitalItemType.DISC) {
                        libraryItem.setStatus(LibraryItemStatus.LOAN);
                    }
                }
            }
        }

        /**
         * Counts the number of print-format book items in the order.
         * @return the count of print-format book items.
         */
        public int countPrintBookItemAppears() {
            int count = 0;
            for (ItemLine line : itemLines) {
                LibraryItem libraryItem = line.getLibraryItem();
                if (libraryItem instanceof BookItem) {
                    BookItem bookItem = (BookItem) libraryItem;
                    if (bookItem.getType() == BookItemType.PRINT_FORMAT) {
                        count++;
                    }
                }
            }
            return count;
        }

        // Getters and Setters
        public OrderStatus getStatus() {
            return status;
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public List<ItemLine> getItemLines() {
            return itemLines;
        }
    }

 class ItemLine {
        private Integer quantity;
        private LibraryItem libraryItem;

        // Getters and Setters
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
        private LibraryItemStatus status;

        // Getters and Setters
        public LibraryItemStatus getStatus() {
            return status;
        }

        public void setStatus(LibraryItemStatus status) {
            this.status = status;
        }
    }

 class BookItem extends LibraryItem {
        private BookItemType type;

        // Getters and Setters
        public BookItemType getType() {
            return type;
        }

        public void setType(BookItemType type) {
            this.type = type;
        }
    }

 class DigitalItem extends LibraryItem {
        private DigitalItemOption option;
        private DigitalItemType type;

        /**
         * Calculates the total downloads for a specific Audio digital item.
         * @return total download count.
         */
        public int calculateTotalDownloads() {
            int count = 0;
            if (status == OrderStatus.COMPLETED && option == DigitalItemOption.DOWNLOADABLE && type == DigitalItemType.AUDIO) {
                // Logic to calculate total downloads
                count = 10; // Example value
            }
            return count;
        }

        // Getters and Setters
        public DigitalItemOption getOption() {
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
}
/*=== COMPILE LOG ===
2025-06-28 21:00:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:59: 错误: 找不到符号
                if (digitalItem.getType() == DigitalItemType.DISC) {
                                                            ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:100: 错误: 找不到符号
                    if (digitalItem.getType() == DigitalItemType.DISC) {
                                                                ^
  符号:   变量 DISC
  位置: 类 DigitalItemType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:197: 错误: status 在 LibrarySystem.LibraryItem 中是 private 访问控制
            if (status == OrderStatus.COMPLETED && option == DigitalItemOption.DOWNLOADABLE && type == DigitalItemType.AUDIO) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OLRS_sample4\src\FJC.java:197: 错误: 不可比较的类型: LibraryItemStatus和OrderStatus
            if (status == OrderStatus.COMPLETED && option == DigitalItemOption.DOWNLOADABLE && type == DigitalItemType.AUDIO) {
                       ^
4 个错误
=== END COMPILE LOG ===*/
