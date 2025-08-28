import static org.junit.Assert.*;
import java.util.List;
public class CountFullTimeEmployeesTest {

    @org.junit.Test
    public void tc1_CountFullTimeEmployeesWithMixedTypes() {
        // Test logic
        Company foodExpress = new Company("FoodExpress");
        Employee employee1 = new Employee("Alice", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Bob", EmployeeType.PART_TIME);
        Employee employee3 = new Employee("Charlie", EmployeeType.FULL_TIME);
        foodExpress.addEmployee(employee1);
        foodExpress.addEmployee(employee2);
        foodExpress.addEmployee(employee3);

        // Assertions
        assertEquals("Full-time employee count mismatch", 2, foodExpress.getFullTimeEmployeeCount());
    }

    @org.junit.Test
    public void tc2_CountFullTimeEmployeesWithNoEmployees() {
        // Test logic
        Company quickDeliver = new Company("QuickDeliver");

        // Assertions
        assertEquals("Full-time employee count mismatch", 0, quickDeliver.getFullTimeEmployeeCount());
    }

    @org.junit.Test
    public void tc3_CountFullTimeEmployeesWithOnlyPartTimeEmployees() {
        // Test logic
        Company snackNation = new Company("SnackNation");
        Employee employee1 = new Employee("Dave", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("Eva", EmployeeType.PART_TIME);
        Employee employee3 = new Employee("Frank", EmployeeType.PART_TIME);
        Employee employee4 = new Employee("Grace", EmployeeType.PART_TIME);
        snackNation.addEmployee(employee1);
        snackNation.addEmployee(employee2);
        snackNation.addEmployee(employee3);
        snackNation.addEmployee(employee4);

        // Assertions
        assertEquals("Full-time employee count mismatch", 0, snackNation.getFullTimeEmployeeCount());
    }

    @org.junit.Test
    public void tc4_CountFullTimeEmployeesWithSameType() {
        // Test logic
        Company pizzaPro = new Company("PizzaPro");
        Employee employee1 = new Employee("Henry", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Isla", EmployeeType.FULL_TIME);
        Employee employee3 = new Employee("Jack", EmployeeType.FULL_TIME);
        Employee employee4 = new Employee("Kate", EmployeeType.FULL_TIME);
        Employee employee5 = new Employee("Liam", EmployeeType.FULL_TIME);
        pizzaPro.addEmployee(employee1);
        pizzaPro.addEmployee(employee2);
        pizzaPro.addEmployee(employee3);
        pizzaPro.addEmployee(employee4);
        pizzaPro.addEmployee(employee5);

        // Assertions
        assertEquals("Full-time employee count mismatch", 5, pizzaPro.getFullTimeEmployeeCount());
    }

    @org.junit.Test
    public void tc5_CountFullTimeEmployeesWithOneOfEachType() {
        // Test logic
        Company tastyBites = new Company("TastyBites");
        Employee employee1 = new Employee("Mona", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Noah", EmployeeType.PART_TIME);
        tastyBites.addEmployee(employee1);
        tastyBites.addEmployee(employee2);

        // Assertions
        assertEquals("Full-time employee count mismatch", 1, tastyBites.getFullTimeEmployeeCount());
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