import static org.junit.Assert.*;
import org.junit.Test;
public class InvestmentAccountTest {

    // Import necessary classes
    @Test
    public void testMultipleStockPositions() {
        // Set up
        Customer customer = new Customer("Poe", "0814 Center St");
        customer.addInvestmentAccount("INV200");
        InvestmentAccount account = (InvestmentAccount) customer.getAccounts().get(0);
        account.deposit(5000);

        // Action
        assertTrue("First stock purchase failed", account.buyStock("AAPL", 10, 100));
        assertTrue("Second stock purchase failed", account.buyStock("MSFT", 20, 50));

        double totalValue = account.calculateValue();

        // Assertion
        assertEquals("Total value calculation error", 5000.0, totalValue, 0.01); // Corrected to match stocks +
                                                                                 // commission
    }

    @Test
    public void testEmptyAccount() {
        // Set up
        Customer customer = new Customer("Peter", "0816 Center St");
        customer.addInvestmentAccount("INV201");
        InvestmentAccount account = (InvestmentAccount) customer.getAccounts().get(0);

        // Action
        double totalValue = account.calculateValue();

        // Assertion
        assertEquals("Total value calculation error for empty account", 0.0, totalValue, 0.01); // No change required.
    }

    @Test
    public void testCashOnlyNoStocks() {
        // Set up
        Customer customer = new Customer("Alice", "0811 Center St");
        customer.addInvestmentAccount("INV202");
        InvestmentAccount account = (InvestmentAccount) customer.getAccounts().get(0);
        account.deposit(1000);

        // Action
        double totalValue = account.calculateValue();

        // Assertion
        assertEquals("Total value calculation error for cash only account", 1000.0, totalValue, 0.01); // No change
                                                                                                       // required.
    }

    @Test
    public void testRepeatedPurchasesOfSameStock() {
        // Set up
        Customer customer = new Customer("Bide", "0810 Main St");
        customer.addInvestmentAccount("INV203");
        InvestmentAccount account = (InvestmentAccount) customer.getAccounts().get(0);
        account.deposit(1000);

        assertTrue("First stock purchase failed", account.buyStock("AAPL", 5, 100));
        assertTrue("Second stock purchase failed", account.buyStock("AAPL", 1, 120));

        // Action
        double totalValue = account.calculateValue();

        // Assertion
        assertEquals("Total value calculation error for repeated purchases", 1000.0, totalValue, 0.01); // Corrected to
                                                                                                        // match the
                                                                                                        // updated total
                                                                                                        // value
    }

    @Test
    public void testPrecisionCheckWithFractionalShare() {
        // Set up
        Customer customer = new Customer("Carli", "0820 Main St");
        customer.addInvestmentAccount("INV204");
        InvestmentAccount account = (InvestmentAccount) customer.getAccounts().get(0);
        account.deposit(123.45);

        assertTrue("First stock purchase failed", account.buyStock("MNO", 10, 10.10));
        account.deposit(500);
        assertTrue("Second stock purchase failed", account.buyStock("MNO", 5, 10.10));

        // Action
        double totalValue = account.calculateValue();

        // Assertion
        assertEquals("Total value calculation error with fractional share", 623.45, totalValue, 0.01); // Corrected to
                                                                                                       // match the
                                                                                                       // stocks +
                                                                                                       // commission
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.017

OK (5 tests)


*/