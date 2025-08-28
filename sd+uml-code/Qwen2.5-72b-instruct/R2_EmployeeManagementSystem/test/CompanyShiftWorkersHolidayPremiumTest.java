
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;

// Keeping to JUnit 4 constraints and the given functional Java code
public class CompanyShiftWorkersHolidayPremiumTest {

    @Test
    public void testNoShiftWorkersInCompany() {
        // Test Case 1: "No shift workers in the company"
        Company company = new Company(); // Initialize a company with no shift workers

        double expectedTotalHolidayPremium = 0.0;
        double actualTotalHolidayPremium = company.calculateTotalShiftWorkerHolidayPremiums();

        assertEquals("Expected total holiday premium to be 0 when there are no shift workers",
                expectedTotalHolidayPremium, actualTotalHolidayPremium, 0.01);
    }

    @Test
    public void testOneShiftWorkerInCompany() {
        // Test Case 2: "One shift worker in the company"
        Company company = new Company();
        ShiftWorker worker = new ShiftWorker("Production", "Alice", new Date(), "123456", 40, 20.0, 500.00);
        company.addEmployee(worker);

        double expectedTotalHolidayPremium = 500.00;
        double actualTotalHolidayPremium = company.calculateTotalShiftWorkerHolidayPremiums();

        assertEquals("Expected total holiday premium to be 500.00 for one shift worker with a premium of 500.00",
                expectedTotalHolidayPremium, actualTotalHolidayPremium, 0.01);
    }

    @Test
    public void testMultipleShiftWorkersWithDifferentPremiums() {
        // Test Case 3: "Multiple shift workers with different premiums"
        Company company = new Company();
        company.addEmployee(new ShiftWorker("Production", "Alice", new Date(), "123456", 40, 20.0, 200.00));
        company.addEmployee(new ShiftWorker("Production", "Bob", new Date(), "789012", 40, 20.0, 300.00));
        company.addEmployee(new ShiftWorker("Production", "Charlie", new Date(), "345678", 40, 20.0, 400.00));

        double expectedTotalHolidayPremium = 900.00;
        double actualTotalHolidayPremium = company.calculateTotalShiftWorkerHolidayPremiums();

        assertEquals(
                "Expected total holiday premium to be 900.00 for multiple shift workers with premiums of 200.00, 300.00, and 400.00",
                expectedTotalHolidayPremium, actualTotalHolidayPremium, 0.01);
    }

    @Test
    public void testMultipleShiftWorkersWithSomeZeroPremiums() {
        // Test Case 4: "Multiple shift workers with some zero premiums"
        Company company = new Company();
        company.addEmployee(new ShiftWorker("Production", "Harry", new Date(), "901234", 40, 20.0, 0.00));
        company.addEmployee(new ShiftWorker("Production", "Alice", new Date(), "123456", 40, 20.0, 250.00));
        company.addEmployee(new ShiftWorker("Production", "Bob", new Date(), "789012", 40, 20.0, 0.00));
        company.addEmployee(new ShiftWorker("Production", "Charlie", new Date(), "345678", 40, 20.0, 150.00));

        double expectedTotalHolidayPremium = 400.00;
        double actualTotalHolidayPremium = company.calculateTotalShiftWorkerHolidayPremiums();

        assertEquals("Expected total holiday premium to be 400.00 when some shift workers have zero premiums",
                expectedTotalHolidayPremium, actualTotalHolidayPremium, 0.01);
    }

    @Test
    public void testSingleShiftWorkerWithZeroPremium() {
        // Test Case 5: "Single shift worker with zero premium"
        Company company = new Company();
        ShiftWorker worker = new ShiftWorker("Production", "Alice", new Date(), "123456", 40, 20.0, 0.00);
        company.addEmployee(worker);

        double expectedTotalHolidayPremium = 0.0;
        double actualTotalHolidayPremium = company.calculateTotalShiftWorkerHolidayPremiums();

        assertEquals("Expected total holiday premium to be 0 when a single shift worker has a premium of 0",
                expectedTotalHolidayPremium, actualTotalHolidayPremium, 0.01);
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