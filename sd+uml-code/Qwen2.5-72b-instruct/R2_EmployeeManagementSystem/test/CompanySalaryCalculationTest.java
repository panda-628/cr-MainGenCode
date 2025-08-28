
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class CompanySalaryCalculationTest {

    private Company company;
    private Worker worker;
    private SalesPeople salesPerson;
    private Manager manager;

    @Test
    public void testCalculateTotalSalaryForCompanyWithSingleWorker() {
        company = new Company();
        worker = new OffShiftWorker("Production", "John Doe", new Date(), "123456789", 40, 20.00);

        company.addEmployee(worker);

        double expectedSalary = 800.00;
        double actualSalary = company.calculateTotalEmployeeSalary();

        assertEquals("Total salary calculation mismatch for single Worker", expectedSalary, actualSalary, 0.01);
    }

    @Test
    public void testCalculateTotalSalaryForCompanyWithSingleSalesPerson() {
        company = new Company();
        salesPerson = new SalesPeople("Sales", "Jane Smith", new Date(), "987654321", 3000.00, 2000.00, 0.10);

        company.addEmployee(salesPerson);

        double expectedSalary = 3200.00;
        double actualSalary = company.calculateTotalEmployeeSalary();

        assertEquals("Total salary calculation mismatch for single SalesPerson", expectedSalary, actualSalary, 0.01);
    }

    @Test
    public void testCalculateTotalSalaryForCompanyWithSingleManager() {
        company = new Company();
        manager = new Manager("Management", "Bob Johnson", new Date(), "234567891", 5000.00, "Project Manager");

        company.addEmployee(manager);

        double expectedSalary = 5000.00;
        double actualSalary = company.calculateTotalEmployeeSalary();

        assertEquals("Total salary calculation mismatch for single Manager", expectedSalary, actualSalary, 0.01);
    }

    @Test
    public void testCalculateTotalSalaryForCompanyWithWorkerSalesPersonAndManager() {
        company = new Company();
        worker = new OffShiftWorker("Production", "John Doe", new Date(), "123456789", 35, 22.00);
        salesPerson = new SalesPeople("Sales", "Jane Smith", new Date(), "987654321", 2800.00, 1500.00, 0.15);
        manager = new Manager("Management", "Bob Johnson", new Date(), "234567891", 4800.00, "Project Manager");

        company.addEmployee(worker);
        company.addEmployee(salesPerson);
        company.addEmployee(manager);

        double expectedSalary = 8595.00;
        double actualSalary = company.calculateTotalEmployeeSalary();

        assertEquals("Total salary computation mismatch for company with mixed employees", expectedSalary, actualSalary,
                0.01);
    }

    @Test
    public void testCalculateTotalSalaryForCompanyWithMultipleWorkers() {
        company = new Company();
        Worker worker1 = new OffShiftWorker("Production", "John Doe", new Date(), "123456789", 45, 18.00);
        Worker worker2 = new OffShiftWorker("Production", "Alice Brown", new Date(), "456789123", 38, 21.00);
        Worker shiftWorker = new ShiftWorker("Production", "Mike Davis", new Date(), "789123456", 30, 24.00, 200.00);

        company.addEmployee(worker1);
        company.addEmployee(worker2);
        company.addEmployee(shiftWorker);

        double expectedSalary = 2528.00;
        double actualSalary = company.calculateTotalEmployeeSalary();

        assertEquals("Total salary calculation mismatch for multiple Workers", expectedSalary, actualSalary, 0.01);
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
 * Time: 0.007
 * 
 * OK (5 tests)
 * 
 * 
 */