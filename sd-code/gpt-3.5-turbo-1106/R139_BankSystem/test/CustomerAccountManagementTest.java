import org.junit.Test;
import static org.junit.Assert.*;
public class CustomerAccountManagementTest {
    @Test
    public void addNewSavingsAccountSuccessfully() {
        Customer john = new Customer("John Doe", "123 Main St");

        boolean added = john.addSavingAccount("SAV001", 0.02);

        assertTrue("The call should return true", added);
        assertEquals("Exactly one account should exist", 1, john.getAccounts().size());
        assertEquals("SAV001", john.getAccounts().get(0).getId());
    }

    @Test
    public void addAccountWithDuplicateId() {
        Customer mia = new Customer("Mia", "123 Main St");

        assertTrue("First account creation must succeed", mia.addInvestmentAccount("INV001"));

        boolean duplicateAdd = mia.addInvestmentAccount("INV001");

        assertFalse("Adding a duplicate ID must return false", duplicateAdd);
        assertEquals("The customer must still own exactly one account", 1, mia.getAccounts().size());
        assertEquals("INV001", mia.getAccounts().get(0).getId());
    }

    @Test
    public void removeExistingZeroBalanceAccount() {
        Customer doli = new Customer("Doli", "123 Main St");
        assertTrue(doli.addSavingAccount("SAV002", 0.0365));

        boolean removed = doli.removeSavingAccount("SAV002");

        assertTrue("Removal should succeed when balance is zero", removed);
        assertTrue("The account list should now be empty", doli.getAccounts().isEmpty());
    }

    @Test
    public void cannotRemoveAccountWithBalance() {
        Customer liam = new Customer("Liam", "123 Main St");
        assertTrue(liam.addSavingAccount("SAV003", 0.0365));

        Account sav003 = liam.getAccounts().get(0);
        sav003.deposit(250); // balance is now $250

        boolean removed = liam.removeSavingAccount("SAV003");

        assertFalse("Removal must fail when balance is non-zero", removed);
        assertEquals("The account should still exist", 1, liam.getAccounts().size());
        assertEquals("Balance should remain unchanged", 250, sav003.getBalance(), 0.0001);
    }

    @Test
    public void removeInvestmentAccounts() {
        Customer aliza = new Customer("Aliza", "123 Main St");

        // INV001: no balance, no transactions → removable
        assertTrue(aliza.addInvestmentAccount("INV001"));

        // INV002: balance > 0 and has one transaction → not removable
        assertTrue(aliza.addInvestmentAccount("INV002"));
        InvestmentAccount inv002 = (InvestmentAccount) findById(aliza, "INV002");

        inv002.deposit(155); // deposit $155
        assertTrue(inv002.buyStock("ABS", 10, 5)); // cost 50, commission 5, remaining balance 100

        boolean removedInv001 = aliza.removeInvestmentAccount("INV001");
        boolean removedInv002 = aliza.removeInvestmentAccount("INV002");

        assertTrue("INV001 should be removed", removedInv001);
        assertFalse("INV002 should NOT be removed", removedInv002);

        assertNull("INV001 must no longer exist", findById(aliza, "INV001"));
        assertNotNull("INV002 must still exist", findById(aliza, "INV002"));
    }

    private Account findById(Customer customer, String id) {
        for (Account acc : customer.getAccounts()) {
            if (acc.getId().equals(id)) {
                return acc;
            }
        }
        return null;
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
 * Time: 0.01
 * 
 * OK (5 tests)
 * 
 * 
 */