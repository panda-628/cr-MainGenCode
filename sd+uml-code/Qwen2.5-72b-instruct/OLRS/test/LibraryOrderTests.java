import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;
public class LibraryOrderTests {
    private BookItem bookItem;
    private Order order;

    @Test
    public void testCountSinglePrintBookLoan() {
        // Setup
        bookItem = new BookItem();
        bookItem.setType(BookItemType.PRINT_FORMAT);

        ItemLine itemLine = new ItemLine();
        itemLine.setLibraryItem(bookItem);
        itemLine.setQuantity(1);

        order = new Order();
        order.setStatus(OrderStatus.COMPLETED);
        order.getItemLines().add(itemLine);

        // Testing: countPrintBookItemAppears
        int count = order.countPrintBookItemAppears();

        // Assertions
        assertEquals("Expected count of 1 for single print book loan", 1, count);
    }

    @Test
    public void testIgnoreEBooks() {
        // Setup
        bookItem = new BookItem();
        bookItem.setType(BookItemType.EBOOK);

        ItemLine itemLine = new ItemLine();
        itemLine.setLibraryItem(bookItem);
        itemLine.setQuantity(1);

        order = new Order();
        order.setStatus(OrderStatus.COMPLETED);
        order.getItemLines().add(itemLine);

        // Testing: countPrintBookItemAppears
        int count = order.countPrintBookItemAppears();

        // Assertions
        assertEquals("Expected count of 0 for eBook", 0, count);
    }

    @Test
    public void testCountMultipleLoans() {
        // Setup
        bookItem = new BookItem();
        bookItem.setType(BookItemType.PRINT_FORMAT);

        List<Order> orders = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            ItemLine itemLine = new ItemLine();
            itemLine.setLibraryItem(bookItem);
            itemLine.setQuantity(1);

            Order completedOrder = new Order();
            completedOrder.setStatus(OrderStatus.COMPLETED);
            completedOrder.getItemLines().add(itemLine);

            orders.add(completedOrder);
        }

        int totalCount = 0;
        for (Order o : orders) {
            totalCount += o.countPrintBookItemAppears();
        }

        // Assertions
        assertEquals("Expected total count of 5 for multiple print book loans", 5, totalCount);
    }

    @Test
    public void testIgnorePendingOrders() {
        // Setup
        bookItem = new BookItem();
        bookItem.setType(BookItemType.PRINT_FORMAT);

        ItemLine itemLine = new ItemLine();
        itemLine.setLibraryItem(bookItem);
        itemLine.setQuantity(1);

        order = new Order();
        order.setStatus(OrderStatus.PENDING);
        order.getItemLines().add(itemLine);

        // Testing: countPrintBookItemAppears
        int count = order.countPrintBookItemAppears();

        // Assertions
        assertEquals("Expected count of 0 for pending order", 0, count);
    }

    @Test
    public void testNoLoansCase() {
        // Setup for an order with no print book items
        order = new Order();
        order.setStatus(OrderStatus.COMPLETED);

        // Testing: countPrintBookItemAppears
        int count = order.countPrintBookItemAppears();

        // Assertions
        assertEquals("Expected count of 0 when no print book item exists", 0, count);
    }
}
