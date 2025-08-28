import static org.junit.Assert.*;
import java.util.List;
public class CurrentDriversTest {

    @org.junit.Test
    public void tc1_SingleEmployeeWithVehicle() {
        // Test logic (implement test case 1 set up)
        Company company = new Company("Food Express");
        Employee employee = new Employee("John Doe", EmployeeType.FULL_TIME);
        OwnedVehicle vehicle = new OwnedVehicle("ABC123");

        company.addEmployee(employee);
        company.addVehicle(vehicle);
        employee.setCurrentDriver(vehicle);

        // Assertions
        List<String> driverNames = company.getCurrentDriversNames();
        assertEquals("Driver name mismatch", 1, driverNames.size());
        assertEquals("Unexpected driver name", "John Doe", driverNames.get(0));
    }

    @org.junit.Test
    public void tc2_MultipleEmployeesMultipleVehicles() {
        // Test logic (implement test case 2 set up)
        Company company = new Company("Quick Delivery");
        Employee employee1 = new Employee("Alice Smith", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Bob Johnson", EmployeeType.PART_TIME);
        OwnedVehicle vehicle1 = new OwnedVehicle("XYZ789");
        OwnedVehicle vehicle2 = new OwnedVehicle("LMN456");

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);
        employee1.setCurrentDriver(vehicle1);
        employee2.setCurrentDriver(vehicle2);

        // Assertions
        List<String> driverNames = company.getCurrentDriversNames();
        assertEquals("Driver count mismatch", 2, driverNames.size());
        assertTrue("Expected driver not found", driverNames.contains("Alice Smith"));
        assertTrue("Expected driver not found", driverNames.contains("Bob Johnson"));
    }

    @org.junit.Test
    public void tc3_NoCurrentDrivers() {
        // Test logic (implement test case 3 set up)
        Company company = new Company("Gourmet Delivery");
        Employee employee1 = new Employee("Charlie Brown", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("David Warner", EmployeeType.FULL_TIME);
        Vehicle vehicle1 = new OwnedVehicle("DEF321");
        Vehicle vehicle2 = new OwnedVehicle("JKL654");

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);

        // Assertions
        List<String> driverNames = company.getCurrentDriversNames();
        assertEquals("Unexpected drivers found when none assigned", 0, driverNames.size());
    }

    @org.junit.Test
    public void tc4_MixedVehiclesState() {
        // Test logic (implement test case 4 set up)
        Company company = new Company("Fast Meals Co.");
        Employee employee1 = new Employee("Eva Green", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Frank Wright", EmployeeType.PART_TIME);
        OwnedVehicle vehicle1 = new OwnedVehicle("RST234");
        Vehicle vehicle2 = new OwnedVehicle("UVW567");
        OwnedVehicle vehicle3 = new OwnedVehicle("OPQ890");

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);
        company.addVehicle(vehicle3);
        employee1.setCurrentDriver(vehicle1);
        employee2.setCurrentDriver(vehicle3);

        // Assertions
        List<String> driverNames = company.getCurrentDriversNames();
        assertEquals("Driver count mismatch", 2, driverNames.size());
        assertTrue("Expected driver not found", driverNames.contains("Eva Green"));
        assertTrue("Expected driver not found", driverNames.contains("Frank Wright"));
    }

    @org.junit.Test
    public void tc5_EmployeesWithoutVehicles() {
        // Test logic (implement test case 5 set up)
        Company company = new Company("Delicious Delivery");
        Employee employee1 = new Employee("Grace Title", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Henry Field", EmployeeType.PART_TIME);

        company.addEmployee(employee1);
        company.addEmployee(employee2);

        // Assertions
        List<String> driverNames = company.getCurrentDriversNames();
        assertEquals("Unexpected drivers found when employees have no vehicles", 0, driverNames.size());
    }
}
