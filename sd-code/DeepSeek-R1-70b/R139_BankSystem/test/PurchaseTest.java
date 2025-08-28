import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class PurchaseTest {

    @Test
    public void tc1_SufficientBalancePurchase() {
        // Setup
        Customer poe = new Customer("Poe", "0814 Center St");
        assertTrue("Account should be added successfully", poe.addInvestmentAccount("INV100"));

        List<Account> accounts = poe.getAccounts();
        InvestmentAccount inv100 = (InvestmentAccount) accounts.stream()
                .filter(account -> account instanceof InvestmentAccount
                        && account.getId().equals("INV100"))
                .findFirst().orElse(null);

        inv100.deposit(10000); // Set balance to $10,000

        // Action
        boolean result = inv100.buyStock("ABC", 100, 50);

        // Assertions
        assertTrue("Expected to successfully purchase stocks", result);
        assertEquals("Balance mismatch after purchase", 4500.0, inv100.getBalance(), 0.01);
        assertEquals("Transactions count mismatch", 1, inv100.getTransactions().size());
    }

    @Test
    public void tc2_InsufficientFunds() {
        // Setup
        InvestmentAccount inv101 = new InvestmentAccount("INV101");
        inv101.deposit(5000); // Set balance to $5,000

        // Action
        boolean result = inv101.buyStock("XYZ", 200, 30);

        // Assertions
        assertFalse("Expected purchase to fail due to insufficient funds", result);
        assertEquals("Balance should remain unchanged", 5000.0, inv101.getBalance(), 0.01);
        assertTrue("Transactions list should be empty", inv101.getTransactions().isEmpty());
    }

    @Test
    public void tc3_ExactFundsPurchase() {
        // Setup
        Customer poe = new Customer("Poe", "0814 Center St");
        assertTrue("Account should be added successfully", poe.addInvestmentAccount("INV102"));

        List<Account> accounts = poe.getAccounts();
        InvestmentAccount inv102 = (InvestmentAccount) accounts.stream()
                .filter(account -> account instanceof InvestmentAccount
                        && account.getId().equals("INV102"))
                .findFirst().orElse(null);

        inv102.deposit(5500); // Set balance to $5,500

        // Action
        boolean result = inv102.buyStock("DEF", 100, 50);

        // Assertions
        assertTrue("Expected to successfully purchase stocks", result);
        assertEquals("Balance mismatch after purchase", 0.0, inv102.getBalance(), 0.01);
        assertEquals("Transactions count mismatch", 1, inv102.getTransactions().size());
    }

    @Test
    public void tc4_LowValueSingleShare() {
        // Setup
        Customer poe = new Customer("Poe", "0814 Center St");
        assertTrue("Account should be added successfully", poe.addInvestmentAccount("INV103"));

        List<Account> accounts = poe.getAccounts();
        InvestmentAccount inv103 = (InvestmentAccount) accounts.stream()
                .filter(account -> account instanceof InvestmentAccount
                        && account.getId().equals("INV103"))
                .findFirst().orElse(null);

        inv103.deposit(100); // Set balance to $100

        // Action
        boolean result = inv103.buyStock("GHI", 1, 80);

        // Assertions
        assertTrue("Expected to successfully purchase a single stock", result);
        assertEquals("Balance mismatch after purchase", 12.0, inv103.getBalance(), 0.01);
        assertEquals("Transactions count mismatch", 1, inv103.getTransactions().size());
    }

    @Test
    public void tc5_SecondPurchaseFailsAfterBalanceDrops() {
        // Setup
        Customer poe = new Customer("Poe", "0814 Center St");
        assertTrue("Account should be added successfully", poe.addInvestmentAccount("INV104"));

        List<Account> accounts = poe.getAccounts();
        InvestmentAccount inv104 = (InvestmentAccount) accounts.stream()
                .filter(account -> account instanceof InvestmentAccount
                        && account.getId().equals("INV104"))
                .findFirst().orElse(null);

        inv104.deposit(4000); // Set balance to $4,000

        // First purchase
        assertTrue("Expected first purchase to succeed", inv104.buyStock("JKL", 50, 40)); // Cost $2000, Commission $200
        assertEquals("Balance mismatch after first purchase", 1800.0, inv104.getBalance(), 0.01);

        // Second purchase
        boolean secondPurchaseResult = inv104.buyStock("JKL", 50, 40);

        // Assertions
        assertFalse("Expected second purchase to fail due to insufficient funds", secondPurchaseResult);
        assertEquals("Balance should remain unchanged after failed purchase", 1800.0, inv104.getBalance(), 0.01);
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
 * Time: 0.015
 * 
 * OK (5 tests)
 * 
 * 
 */