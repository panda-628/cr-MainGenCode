import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class OnlineLibrarySystem {

 enum OrderStatus {
        PENDING, COMPLETED
    }

 enum ItemStatus {
        AVAILABLE, HOLD, LOAN
    }

 enum BookFormat {
        EBOOK, PRINT
    }

 enum DigitalType {
        AUDIO, VIDEO
    }

 enum DigitalOption {
        DOWNLOADABLE, DISC
    }

    public static class Order {
        private OrderStatus status;
        private List<ItemLine> itemLines = new ArrayList<>();

public OnlineLibrarySystem() {
        }
        public OrderStatus getStatus() {
            return status;
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public List<ItemLine> getItemLines() {
            return new ArrayList<>(itemLines);
        }

        public void setItemLines(List<ItemLine> itemLines) {
            // Clear old references
            for (ItemLine line : this.itemLines) {
                line.setOrder(null);
            }
            this.itemLines.clear();
            
            // Add new lines and set back references
            for (ItemLine line : itemLines) {
                addItemLineInternal(line);
            }
        }

        /**
         * Add a new item line to the order.
         * Preconditions: 
         *   - Order must be in Pending status
         *   - Library item must be available (not Hold or Loan)
         *   - No duplicate item line (same library item) exists in the order
         * 
         * Additionally, modifies the library item's status:
         *   - Set to HOLD if it's a print book or disc digital item
         *   - Keep as AVAILABLE otherwise
         *
         * @param itemLine The item line to be added
         * @return true if item line was added successfully, false if validation fails
         */
        public boolean addItemLine(ItemLine itemLine) {
            // Precondition: Order must be PENDING
            if (status != OrderStatus.PENDING) {
                return false;
            }

            LibraryItem item = itemLine.getLibraryItem();
            
            // Precondition: Item must be AVAILABLE
            if (item.getStatus() != ItemStatus.AVAILABLE) {
                return false;
            }

            // Check for duplicate library item in existing lines
            for (ItemLine existing : itemLines) {
                if (existing.getLibraryItem().equals(item)) {
                    return false;
                }
            }

            // Update item status if required
            if (item.requiresHoldOnReserve()) {
                item.setStatus(ItemStatus.HOLD);
            }

            // Add item line and set back reference
            addItemLineInternal(itemLine);
            return true;
        }

        private void addItemLineInternal(ItemLine itemLine) {
            itemLines.add(itemLine);
            itemLine.setOrder(this);
        }

        /**
         * Remove an item line from the order.
         * Precondition: Order must be in Pending status
         * 
         * On successful removal:
         *   - Resets library item status to AVAILABLE only if it was HOLD (for print/disc items)
         *   - Retains original status otherwise
         *
         * @param itemLine The item line to remove
         * @return Updated count of item lines in the order if successful, -1 if order isn't pending
         */
        public int removeItemLine(ItemLine itemLine) {
            if (status != OrderStatus.PENDING) {
                return -1;
            }

            boolean removed = itemLines.remove(itemLine);
            if (removed) {
                itemLine.setOrder(null);
                LibraryItem item = itemLine.getLibraryItem();
                
                // Reset status only if it was HOLD and requires hold
                if (item.getStatus() == ItemStatus.HOLD && item.requiresHoldOnReserve()) {
                    item.setStatus(ItemStatus.AVAILABLE);
                }
            }
            return itemLines.size();
        }

        /**
         * Handle order completion:
         *   - Update order status to COMPLETED
         *   - For each item line in the order:
         *        - If the item is a print book or disc digital item, change status from HOLD to LOAN
         */
        public void handleOrder() {
            if (status != OrderStatus.PENDING) return;
            
            status = OrderStatus.COMPLETED;
            
            for (ItemLine line : itemLines) {
                LibraryItem item = line.getLibraryItem();
                if (item.requiresHoldOnReserve() && item.getStatus() == ItemStatus.HOLD) {
                    item.setStatus(ItemStatus.LOAN);
                }
            }
        }
    }

    public static class ItemLine {
        private int quantity;
        private LibraryItem libraryItem;
        private Order order;

        public ItemLine() {}

        public ItemLine(int quantity, LibraryItem libraryItem) {
            this.quantity = quantity;
            this.libraryItem = libraryItem;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public LibraryItem getLibraryItem() {
            return libraryItem;
        }

        public void setLibraryItem(LibraryItem libraryItem) {
            this.libraryItem = libraryItem;
        }

        public Order getOrder() {
            return order;
        }

        public void setOrder(Order order) {
            this.order = order;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ItemLine itemLine = (ItemLine) o;
            return Objects.equals(libraryItem, itemLine.libraryItem);
        }

        @Override
        public int hashCode() {
            return Objects.hash(libraryItem);
        }
    }

    public abstract static class LibraryItem {
        private ItemStatus status;

        public ItemStatus getStatus() {
            return status;
        }

        public void setStatus(ItemStatus status) {
            this.status = status;
        }

        /**
         * Determines if this item requires HOLD status when reserved.
         * 
         * @return true for physical items (print books/discs), false otherwise
         */
        public abstract boolean requiresHoldOnReserve();
    }

    public static class BookItem extends LibraryItem {
        private BookFormat format;

        public BookFormat getFormat() {
            return format;
        }

        public void setFormat(BookFormat format) {
            this.format = format;
        }

        @Override
        public boolean requiresHoldOnReserve() {
            return format == BookFormat.PRINT;
        }
    }

    public static class DigitalItem extends LibraryItem {
        private DigitalType type;
        private DigitalOption option;

        public DigitalType getType() {
            return type;
        }

        public void setType(DigitalType type) {
            this.type = type;
        }

        public DigitalOption getOption() {
            return option;
        }

        public void setOption(DigitalOption option) {
            this.option = option;
        }

        @Override
        public boolean requiresHoldOnReserve() {
            return option == DigitalOption.DISC;
        }
    }

    public static class LibrarySystem {
        private List<Order> orders = new ArrayList<>();

        public List<Order> getOrders() {
            return new ArrayList<>(orders);
        }

        public void setOrders(List<Order> orders) {
            this.orders = orders;
        }

        /**
         * Calculate total downloads for a specific audio digital item.
         * Counts only:
         *   - Orders with COMPLETED status
         *   - Item lines containing the specified audio item
         *   - Digital items with DOWNLOADABLE option
         *
         * @param audioItem The audio digital item to count downloads for
         * @return Total download count (sum of quantities), 0 if no matches found
         */
        public int calculateTotalDownloads(DigitalItem audioItem) {
            // Short-circuit if not downloadable
            if (audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
                return 0;
            }

            int total = 0;
            for (Order order : orders) {
                if (order.getStatus() == OrderStatus.COMPLETED) {
                    for (ItemLine line : order.getItemLines()) {
                        LibraryItem item = line.getLibraryItem();
                        if (item.equals(audioItem) && item instanceof DigitalItem) {
                            DigitalItem digitalItem = (DigitalItem) item;
                            if (digitalItem.getType() == DigitalType.AUDIO && 
                                digitalItem.getOption() == DigitalOption.DOWNLOADABLE) {
                                total += line.getQuantity();
                            }
                        }
                    }
                }
            }
            return total;
        }

        /**
         * Count completed orders containing at least one print-format book item.
         * 
         * @return Number of completed orders with print books, 0 if none
         */
        public int countCompletedOrdersWithPrintBooks() {
            int count = 0;
            for (Order order : orders) {
                if (order.getStatus() == OrderStatus.COMPLETED) {
                    for (ItemLine line : order.getItemLines()) {
                        LibraryItem item = line.getLibraryItem();
                        if (item instanceof BookItem) {
                            BookItem book = (BookItem) item;
                            if (book.getFormat() == BookFormat.PRINT) {
                                count++;
                                break; // Count order only once
                            }
                        }
                    }
                }
            }
            return count;
        }
    }
}      }
                        }
                    }
                }
            }
            return count;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:05:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
