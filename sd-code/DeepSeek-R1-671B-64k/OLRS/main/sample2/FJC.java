import java.util.ArrayList;
import java.util.List;

 class OnlineLibrarySystem {

    // Enums
 enum OrderStatus { PENDING, COMPLETED }
 enum ItemStatus { AVAILABLE, HOLD, LOAN }
 enum BookFormat { EBOOK, PRINT }
 enum DigitalType { AUDIO, VIDEO }
 enum DigitalOption { DOWNLOADABLE, DISC }

    // LibraryItem class
    public static abstract class LibraryItem {
        private String id;
        private String title;
        private ItemStatus status;

public OnlineLibrarySystem() {
        }
        public LibraryItem(String id, String title) {
            this.id = id;
            this.title = title;
            this.status = ItemStatus.AVAILABLE;
        }

        // Getters and setters
        public String getId() { return id; }
        public String getTitle() { return title; }
        public ItemStatus getStatus() { return status; }
        public void setStatus(ItemStatus status) { this.status = status; }
    }

    // BookItem class
    public static class BookItem extends LibraryItem {
        private BookFormat format;

        public BookItem(String id, String title, BookFormat format) {
            super(id, title);
            this.format = format;
        }

        public BookFormat getFormat() { return format; }
        public void setFormat(BookFormat format) { this.format = format; }
    }

    // DigitalItem class
    public static class DigitalItem extends LibraryItem {
        private DigitalType digitalType;
        private DigitalOption option;

        public DigitalItem(String id, String title, DigitalType digitalType, DigitalOption option) {
            super(id, title);
            this.digitalType = digitalType;
            this.option = option;
        }

        public DigitalType getDigitalType() { return digitalType; }
        public DigitalOption getOption() { return option; }
        public void setDigitalType(DigitalType digitalType) { this.digitalType = digitalType; }
        public void setOption(DigitalOption option) { this.option = option; }
    }

    // ItemLine class
    public static class ItemLine {
        private int quantity;
        private LibraryItem libraryItem;
        private Order order;

        public ItemLine(int quantity, LibraryItem libraryItem) {
            this.quantity = quantity;
            this.libraryItem = libraryItem;
        }

        // Getters and setters
        public int getQuantity() { return quantity; }
        public LibraryItem getLibraryItem() { return libraryItem; }
        public Order getOrder() { return order; }
        public void setOrder(Order order) { this.order = order; }
    }

    // Order class
    public static class Order {
        private String orderId;
        private OrderStatus status;
        private List<ItemLine> itemLines = new ArrayList<>();

        public Order(String orderId) {
            this.orderId = orderId;
            this.status = OrderStatus.PENDING;
        }

        // Getters and setters
        public String getOrderId() { return orderId; }
        public OrderStatus getStatus() { return status; }
        public List<ItemLine> getItemLines() { return itemLines; }
        public void setStatus(OrderStatus status) { this.status = status; }

        /**
         * Add a new item line to this order.
         * Preconditions: 
         *   - Order must be in PENDING status
         *   - Library item must be AVAILABLE
         *   - No existing item line with same library item
         * 
         * For print books or disc digital items, updates status to HOLD.
         * 
         * @param itemLine The item line to add
         * @return true if added successfully, false if validation fails
         */
        public boolean addItemLine(ItemLine itemLine) {
            if (this.status != OrderStatus.PENDING) {
                return false;
            }
            
            LibraryItem item = itemLine.getLibraryItem();
            if (item.getStatus() != ItemStatus.AVAILABLE) {
                return false;
            }
            
            for (ItemLine existing : itemLines) {
                if (existing.getLibraryItem().equals(item)) {
                    return false;
                }
            }
            
            if (item instanceof BookItem) {
                BookItem book = (BookItem) item;
                if (book.getFormat() == BookFormat.PRINT) {
                    book.setStatus(ItemStatus.HOLD);
                }
            } else if (item instanceof DigitalItem) {
                DigitalItem digital = (DigitalItem) item;
                if (digital.getOption() == DigitalOption.DISC) {
                    digital.setStatus(ItemStatus.HOLD);
                }
            }
            
            itemLine.setOrder(this);
            itemLines.add(itemLine);
            return true;
        }

        /**
         * Remove an item line associated with the given library item.
         * Precondition: Order must be in PENDING status
         * 
         * Resets status to AVAILABLE for print/disc items that were on HOLD.
         * 
         * @param item Library item whose line should be removed
         * @return Updated item line count if successful, -1 if order not pending
         */
        public int removeItemLine(LibraryItem item) {
            if (this.status != OrderStatus.PENDING) {
                return -1;
            }
            
            ItemLine toRemove = null;
            for (ItemLine line : itemLines) {
                if (line.getLibraryItem().equals(item)) {
                    toRemove = line;
                    break;
                }
            }
            
            if (toRemove != null) {
                itemLines.remove(toRemove);
                toRemove.setOrder(null);
                
                if (item.getStatus() == ItemStatus.HOLD) {
                    if ((item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) ||
                        (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC)) {
                        item.setStatus(ItemStatus.AVAILABLE);
                    }
                }
            }
            
            return itemLines.size();
        }

        /**
         * Complete order processing:
         *   - Updates status to COMPLETED
         *   - For print books/disc digital items, updates status from HOLD to LOAN
         */
        public void handleOrder() {
            if (this.status != OrderStatus.PENDING) return;
            
            this.status = OrderStatus.COMPLETED;
            for (ItemLine line : itemLines) {
                LibraryItem item = line.getLibraryItem();
                if (item.getStatus() == ItemStatus.HOLD) {
                    if ((item instanceof BookItem && ((BookItem) item).getFormat() == BookFormat.PRINT) ||
                        (item instanceof DigitalItem && ((DigitalItem) item).getOption() == DigitalOption.DISC)) {
                        item.setStatus(ItemStatus.LOAN);
                    }
                }
            }
        }
    }

    // LibraryService class for system-level operations
    public static class LibraryService {
        private List<Order> orders;

        public LibraryService(List<Order> orders) {
            this.orders = orders;
        }

        /**
         * Calculate total downloads for a downloadable Audio item.
         * Only counts:
         *   - Completed orders
         *   - Downloadable items (not Disc)
         *   - Specified audio item
         * 
         * @param audioItem Target audio digital item
         * @return Total download quantity (0 if no matches)
         */
        public int calculateTotalDownloads(DigitalItem audioItem) {
            if (audioItem.getDigitalType() != DigitalType.AUDIO || 
                audioItem.getOption() != DigitalOption.DOWNLOADABLE) {
                return 0;
            }

            int total = 0;
            for (Order order : orders) {
                if (order.getStatus() == OrderStatus.COMPLETED) {
                    for (ItemLine line : order.getItemLines()) {
                        if (line.getLibraryItem().equals(audioItem)) {
                            total += line.getQuantity();
                        }
                    }
                }
            }
            return total;
        }

        /**
         * Count completed orders containing print-format book items
         * 
         * @return Number of qualifying orders (0 if none)
         */
        public int countCompletedOrdersWithPrintBooks() {
            int count = 0;
            for (Order order : orders) {
                if (order.getStatus() == OrderStatus.COMPLETED) {
                    for (ItemLine line : order.getItemLines()) {
                        if (line.getLibraryItem() instanceof BookItem) {
                            BookItem book = (BookItem) line.getLibraryItem();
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
}                         break; // Count order only once
                            }
                        }
                    }
                }
            }
            return count;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:05:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
