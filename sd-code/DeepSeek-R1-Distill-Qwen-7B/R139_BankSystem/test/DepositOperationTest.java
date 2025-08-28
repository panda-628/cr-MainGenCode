import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;

// Other required imports
public class DepositOperationTest {

    @Test
    public void testDepositPositiveAmountToSavings() {
        // Test Case 1: "Deposit positive amount to savings"

        // Setup
        Customer customer = new Customer("Doli", "123 Main St");
        boolean accountAdded = customer.addSavingAccount("SAV004", 3.65);
        assertTrue("Failed to add savings account", accountAdded);

        SavingAccount savingAccount = (SavingAccount) customer.getAccounts().get(0);
        savingAccount.deposit(1000);

        // Action
        boolean depositSuccessful = savingAccount.deposit(500);

        // Assertions
        assertTrue("Deposit failed", depositSuccessful);
        assertEquals("Balance mismatch after deposit", 1500.0, savingAccount.getBalance(), 0.01);
    }

    @Test
    public void testDepositZeroAmount() {
        // Test Case 2: "Deposit zero amount"

        // Setup
        Customer customer = new Customer("Alie", "0812 Center St");
        boolean accountAdded = customer.addSavingAccount("SAV005", 3.65);
        assertTrue("Failed to add savings account", accountAdded);

        SavingAccount savingAccount = (SavingAccount) customer.getAccounts().get(0);
        savingAccount.deposit(200);

        // Action
        boolean depositSuccessful = savingAccount.deposit(0);

        // Assertions
        assertFalse("Deposit should fail for zero amount", depositSuccessful);
        assertEquals("Balance should remain unchanged after zero deposit", 200.0, savingAccount.getBalance(), 0.01);
    }

    @Test
    public void testDepositNegativeAmount() {
        // Test Case 3: "Deposit negative amount"

        // Setup
        Customer customer = new Customer("TestCustomer", "Test Address");
        boolean accountAdded = customer.addInvestmentAccount("INV001");
        assertTrue("Failed to add investment account", accountAdded);

        InvestmentAccount investmentAccount = (InvestmentAccount) customer.getAccounts().get(0);
        investmentAccount.deposit(300);

        // Action
        boolean depositSuccessful = investmentAccount.deposit(-100);

        // Assertions
        assertFalse("Deposit should fail for negative amount", depositSuccessful);
        assertEquals("Balance should remain unchanged after negative deposit", 300.0, investmentAccount.getBalance(),
                0.01);
    }

    @Test
    public void testDepositAtSingleDepositLimit() {
        // Test Case 4: "Deposit exactly at single-deposit limit"

        // Setup
        Customer customer = new Customer("Alie", "0812 Center St");
        boolean accountAdded = customer.addInvestmentAccount("INV002");
        assertTrue("Failed to add investment account", accountAdded);

        InvestmentAccount investmentAccount = (InvestmentAccount) customer.getAccounts().get(0);

        // Action
        boolean depositSuccessful = investmentAccount.deposit(1000000);

        // Assertions
        assertTrue("Deposit failed at single-deposit limit", depositSuccessful);
        assertEquals("Balance mismatch after max limit deposit", 1000000.0, investmentAccount.getBalance(), 0.01);
    }

    @Test
    public void testDepositExceedsLimitByOneDollar() {
        // Test Case 5: "Deposit exceeds limit by one dollar"

        // Setup
        Customer customer = new Customer("Alie", "0812 Center St");
        boolean accountAdded = customer.addSavingAccount("SAV006", 3.65);
        assertTrue("Failed to add savings account", accountAdded);

        SavingAccount savingAccount = (SavingAccount) customer.getAccounts().get(0);
        savingAccount.deposit(50);

        // Action
        boolean depositSuccessful = savingAccount.deposit(1000001);

        // Assertions
        assertFalse("Deposit should fail for amount exceeding limit", depositSuccessful);
        assertEquals("Balance should remain unchanged after exceeding limit deposit", 50.0, savingAccount.getBalance(),
                0.01);
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.013
 * 
 * OK (5 tests)
 * 
 * 
 */