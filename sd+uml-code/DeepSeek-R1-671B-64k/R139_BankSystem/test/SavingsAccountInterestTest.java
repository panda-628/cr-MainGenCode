import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class SavingsAccountInterestTest {
    
    @Test
    public void tc1_StandardBalanceAndRate() {
        // SetUp: Initialize Customer with Savings Account
        Customer customer = new Customer("Alie", "0812 Center St");
        customer.addSavingAccount("SAV007", 0.0365);
        List<Account> accounts = customer.getAccounts();
        SavingAccount savingAccount = null;
        
        // Ensure we have added the correct type of account
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals("SAV007")) {
                savingAccount = (SavingAccount) account;
                break;
            }
        }
        
        assertNotNull("Account with ID SAV007 should exist", savingAccount);
        
        // Set initial balance
        boolean depositResult = savingAccount.deposit(10000.00);
        assertTrue("Deposit should be successful", depositResult);
        
        // Action: Calculate daily interest
        double interest = savingAccount.calculateDailyInterest();
        
        // Expected Output: Verify interest and new balance
        assertEquals("Interest added", 1.01, interest, 0.01);
        assertEquals("New balance", 10001.01, savingAccount.getBalance(), 0.01);
    }

    @Test
    public void tc2_ZeroBalance() {
        // SetUp: Initialize Customer with Savings Account
        Customer customer = new Customer("Poe", "0814 Center St");
        customer.addSavingAccount("SAV008", 0.05);
        List<Account> accounts = customer.getAccounts();
        SavingAccount savingAccount = null;
        
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals("SAV008")) {
                savingAccount = (SavingAccount) account;
                break;
            }
        }
        
        assertNotNull("Account with ID SAV008 should exist", savingAccount);
        
        // Action: Calculate daily interest
        double interest = savingAccount.calculateDailyInterest();
        
        // Expected Output: Verify interest
        assertEquals("Interest added", 0.00, interest, 0.01);
    }
    
    @Test
    public void tc3_VerySmallBalance() {
        // SetUp: Initialize Customer with Savings Account
        Customer customer = new Customer("Paul", "0815 Center St");
        customer.addSavingAccount("SAV009", 0.02);
        List<Account> accounts = customer.getAccounts();
        SavingAccount savingAccount = null;
        
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals("SAV009")) {
                savingAccount = (SavingAccount) account;
                break;
            }
        }
        
        assertNotNull("Account with ID SAV009 should exist", savingAccount);
        
        // Set initial balance
        boolean depositResult = savingAccount.deposit(0.01);
        assertTrue("Deposit should be successful", depositResult);
        
        // Action: Calculate daily interest
        double interest = savingAccount.calculateDailyInterest();
        
        // Expected Output: Verify interest
        assertEquals("Interest added", 0.00, interest, 0.01);
    }
    
    @Test
    public void tc4_LargeBalance() {
        // SetUp: Initialize Customer with Savings Account
        Customer customer = new Customer("Peter", "0816 Center St");
        customer.addSavingAccount("SAV010", 0.02);
        List<Account> accounts = customer.getAccounts();
        SavingAccount savingAccount = null;
        
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals("SAV010")) {
                savingAccount = (SavingAccount) account;
                break;
            }
        }
        
        assertNotNull("Account with ID SAV010 should exist", savingAccount);
        
        // Set initial balance
        boolean depositResult = savingAccount.deposit(1000000.00);
        assertTrue("Deposit should be successful", depositResult);
        
        // Action: Calculate daily interest
        double interest = savingAccount.calculateDailyInterest();
        
        // Expected Output: Verify interest
        assertEquals("Interest added", 55.56, interest, 0.01);
    }
    
    @Test
    public void tc5_HighPrecisionRate() {
        // SetUp: Initialize Customer with Savings Account
        Customer customer = new Customer("Beli", "0819 Center St");
        customer.addSavingAccount("SAV011", 0.0275);
        List<Account> accounts = customer.getAccounts();
        SavingAccount savingAccount = null;
        
        for (Account account : accounts) {
            if (account instanceof SavingAccount && account.getId().equals("SAV011")) {
                savingAccount = (SavingAccount) account;
                break;
            }
        }
        
        assertNotNull("Account with ID SAV011 should exist", savingAccount);
        
        // Set initial balance
        boolean depositResult = savingAccount.deposit(1234.56);
        assertTrue("Deposit should be successful", depositResult);
        
        // Action: Calculate daily interest
        double interest = savingAccount.calculateDailyInterest();
        
        // Expected Output: Verify interest
        assertEquals("Interest added", 0.09, interest, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.01

OK (5 tests)


*/