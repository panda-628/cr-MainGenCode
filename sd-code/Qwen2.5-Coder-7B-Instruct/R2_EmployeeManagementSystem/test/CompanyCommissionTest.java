
import static org.junit.Assert.*;
import org.junit.Test;
// Additional required imports
import java.util.Date;
public class CompanyCommissionTest {

    @Test
    public void testSingleSalespersonWithNonZeroSales() {
        // Test Case 1: Single Salesperson with Non-zero Sales
        Company company = new Company();
        SalesPeople salesperson = new SalesPeople("Sales", "John Doe", new Date(), "123-456-789", 50000.0, 1000.00,
                0.10);
        company.addEmployee(salesperson);

        // Testing: calculateTotalSalesPeopleCommission
        double totalCommission = company.calculateTotalSalesPeopleCommission();

        // Assertions
        assertEquals("Total commission amount for single salesperson with sales is incorrect", 100.00, totalCommission,
                0.01);
    }

    @Test
    public void testZeroSalespersonsInCompany() {
        // Test Case 2: Zero Salespersons in Company
        Company company = new Company();

        // Testing: calculateTotalSalesPeopleCommission
        double totalCommission = company.calculateTotalSalesPeopleCommission();

        // Assertions
        assertEquals("Total commission amount for zero salespersons should be zero", 0.00, totalCommission, 0.01);
    }

    @Test
    public void testMultipleSalespersonsWithNonZeroSales() {
        // Test Case 3: Multiple Salespersons with Non-zero Sales
        Company company = new Company();
        SalesPeople salesperson1 = new SalesPeople("Sales", "Alice", new Date(), "123-456-789", 60000.0, 2000.00, 0.15);
        SalesPeople salesperson2 = new SalesPeople("Sales", "Bob", new Date(), "987-654-321", 55000.0, 3000.00, 0.20);
        company.addEmployee(salesperson1);
        company.addEmployee(salesperson2);

        // Testing: calculateTotalSalesPeopleCommission
        double totalCommission = company.calculateTotalSalesPeopleCommission();

        // Assertions
        assertEquals("Total commission amount for multiple salespersons is incorrect", 900.00, totalCommission, 0.01);
    }

    @Test
    public void testSingleSalespersonWithZeroSales() {
        // Test Case 4: Single Salesperson with Zero Sales
        Company company = new Company();
        SalesPeople salesperson = new SalesPeople("Sales", "Charlie", new Date(), "222-333-444", 50000.0, 0.00, 0.12);
        company.addEmployee(salesperson);

        // Testing: calculateTotalSalesPeopleCommission
        double totalCommission = company.calculateTotalSalesPeopleCommission();

        // Assertions
        assertEquals("Total commission amount for single salesperson with zero sales should be zero", 0.00,
                totalCommission, 0.01);
    }

    @Test
    public void testMultipleSalespersonsWithMixedSales() {
        // Test Case 5: Multiple Salespersons with Mixed Sales
        Company company = new Company();
        SalesPeople salesperson1 = new SalesPeople("Sales", "Dave", new Date(), "555-666-777", 62000.0, 1500.00, 0.08);
        SalesPeople salesperson2 = new SalesPeople("Sales", "Eve", new Date(), "333-444-555", 58000.0, 0.00, 0.10);
        SalesPeople salesperson3 = new SalesPeople("Sales", "Frank", new Date(), "444-555-666", 59000.0, 4000.00, 0.25);
        company.addEmployee(salesperson1);
        company.addEmployee(salesperson2);
        company.addEmployee(salesperson3);

        // Testing: calculateTotalSalesPeopleCommission
        double totalCommission = company.calculateTotalSalesPeopleCommission();

        // Assertions
        assertEquals("Total commission amount for multiple salespersons with mixed sales is incorrect", 1120.00,
                totalCommission, 0.01);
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
 * Time: 0.008
 * 
 * OK (5 tests)
 * 
 * 
 */