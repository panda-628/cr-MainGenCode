import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class VideoRentalTest {

    private static final double DELTA = 0.01;

    @Test
    public void tc1_Returned1DayLate() {
        Customer customer = new Customer();
        Tape tape = new Tape();
        VideoRental rental = new VideoRental(customer, tape, new Date(2025 - 1900, 0, 1));
        rental.setReturnDate(new Date(2025 - 1900, 0, 2));

        double amount = rental.calculateOwnedPastDueAmount(new Date(2025 - 1900, 0, 2));

        assertEquals("Incorrect past due amount for returned 1 day late", 0.50, amount, DELTA);
    }

    @Test
    public void tc2_Unreturned3DaysOverdue() {
        Customer customer = new Customer();
        Tape tape = new Tape();
        VideoRental rental = new VideoRental(customer, tape, new Date(2025 - 1900, 0, 1));
        rental.setReturnDate(null);

        double amount = rental.calculateOwnedPastDueAmount(new Date(2025 - 1900, 0, 4));

        assertEquals("Incorrect past due amount for unreturned and 3 days overdue", 1.50, amount, DELTA);
    }

    @Test
    public void tc3_ReturnedOnDueDate() {
        Customer customer = new Customer();
        Tape tape = new Tape();
        VideoRental rental = new VideoRental(customer, tape, new Date(2025 - 1900, 0, 1));
        rental.setReturnDate(new Date(2025 - 1900, 0, 1));

        double amount = rental.calculateOwnedPastDueAmount(new Date(2025 - 1900, 0, 10));

        assertEquals("Incorrect past due amount for returned on due date", 0.00, amount, DELTA);
    }

    @Test
    public void tc4_UnreturnedButNotOverdue() {
        Customer customer = new Customer();
        Tape tape = new Tape();
        VideoRental rental = new VideoRental(customer, tape, new Date(2025 - 1900, 0, 10));
        rental.setReturnDate(null);

        double amount = rental.calculateOwnedPastDueAmount(new Date(2025 - 1900, 0, 5));

        assertEquals("Incorrect past due amount for unreturned but not overdue", 0.00, amount, DELTA);
    }

    @Test
    public void tc5_Returned5_5DaysLateRoundsTo6() {
        Customer customer = new Customer();
        Tape tape = new Tape();
        VideoRental rental = new VideoRental(customer, tape, new Date(2025 - 1900, 0, 1));
        rental.setReturnDate(new Date(2025 - 1900, 0, 7, 12, 0));

        double amount = rental.calculateOwnedPastDueAmount(new Date(2025 - 1900, 0, 10));

        assertEquals("Incorrect past due amount for returned 5.5 days late", 3.00, amount, DELTA);
    }
}

/*
compile_result:
注: D:\eclipse-workshop\testCase\src\test\java\VideoRentalTest.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。



run_result:
JUnit version 4.13.2
.....
Time: 0.014

OK (5 tests)


*/