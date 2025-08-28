import static org.junit.Assert.*;
import java.util.List;
public class PartTimeDriversVehiclesTest {    
    @org.junit.Test
    public void tc1_SinglePartTimeEmployeeVehicleRetrieval() {
        // Test logic (implement test case 1 set up)
        Company company = new Company("Food Express");
        Employee employee1 = new Employee("Alice", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("Bob", EmployeeType.PART_TIME);
        Employee employee3 = new Employee("Charlie", EmployeeType.FULL_TIME);
        
        Vehicle vehicle1 = new OwnedVehicle("ABC123");
        vehicle1.setCurrentDriver(employee1);
        Vehicle vehicle2 = new OwnedVehicle("XYZ789");
        vehicle2.setCurrentDriver(employee2);
        Vehicle vehicle3 = new OwnedVehicle("LMN456");
        vehicle3.setCurrentDriver(employee3);

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addEmployee(employee3);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);
        company.addVehicle(vehicle3);

        List<String> registrationNumbers = company.getPartTimeDriverVehicleRegistrationNumbers();
        assertEquals("Registration numbers count mismatch", 2, registrationNumbers.size());
        assertTrue("Expected registration number 'ABC123' not found", registrationNumbers.contains("ABC123"));
        assertTrue("Expected registration number 'XYZ789' not found", registrationNumbers.contains("XYZ789"));
    }
    
    @org.junit.Test
    public void tc2_NoPartTimeEmployees() {
        // Test logic (implement test case 2 set up)
        Company company = new Company("Quick Delivery");
        Employee employee1 = new Employee("Ethan", EmployeeType.FULL_TIME);
        Employee employee2 = new Employee("Fiona", EmployeeType.FULL_TIME);
        Employee employee3 = new Employee("George", EmployeeType.FULL_TIME);
        
        Vehicle vehicle1 = new OwnedVehicle("QWE111");
        vehicle1.setCurrentDriver(employee1);
        Vehicle vehicle2 = new OwnedVehicle("RTY222");
        vehicle2.setCurrentDriver(employee2);
        
        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addEmployee(employee3);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);

        List<String> registrationNumbers = company.getPartTimeDriverVehicleRegistrationNumbers();
        assertEquals("Registration numbers count mismatch", 0, registrationNumbers.size());
    }
    
    @org.junit.Test
    public void tc3_MixedEmployeesAndVehicles() {
        // Test logic (implement test case 3 set up)
        Company company = new Company("Gourmet Delivery");
        Employee employee1 = new Employee("Henry", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("Isla", EmployeeType.FULL_TIME);
        Employee employee3 = new Employee("Jack", EmployeeType.FULL_TIME);
        
        Vehicle vehicle1 = new OwnedVehicle("DEF333");
        vehicle1.setCurrentDriver(employee1);
        Vehicle vehicle2 = new OwnedVehicle("GHI444");
        vehicle2.setCurrentDriver(employee2);
        Vehicle vehicle3 = new OwnedVehicle("JKL555");
        vehicle3.setCurrentDriver(employee3);

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addEmployee(employee3);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);
        company.addVehicle(vehicle3);

        List<String> registrationNumbers = company.getPartTimeDriverVehicleRegistrationNumbers();
        assertEquals("Registration numbers count mismatch", 1, registrationNumbers.size());
        assertTrue("Expected registration number 'DEF333' not found", registrationNumbers.contains("DEF333"));
    }
    
    @org.junit.Test
    public void tc4_MultipleDriversForOneVehicle() {
        // Test logic (implement test case 4 set up)
        Company company = new Company("City Foods");
        Employee employee1 = new Employee("Lily", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("Mike", EmployeeType.PART_TIME);
        Employee employee3 = new Employee("Nina", EmployeeType.FULL_TIME);
        
        Vehicle vehicle1 = new OwnedVehicle("PQR777");
        vehicle1.setCurrentDriver(employee1);
        Vehicle vehicle2 = new OwnedVehicle("STU888");
        vehicle2.setCurrentDriver(employee2);
        Vehicle vehicle3 = new OwnedVehicle("VWX999");
        vehicle3.setCurrentDriver(employee3);

        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addEmployee(employee3);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);
        company.addVehicle(vehicle3);

        List<String> registrationNumbers = company.getPartTimeDriverVehicleRegistrationNumbers();
        assertEquals("Registration numbers count mismatch", 2, registrationNumbers.size());
        assertTrue("Expected registration number 'PQR777' not found", registrationNumbers.contains("PQR777"));
        assertTrue("Expected registration number 'STU888' not found", registrationNumbers.contains("STU888"));
    }
    
    @org.junit.Test
    public void tc5_AllVehiclesWithoutDrivers() {
        // Test logic (implement test case 5 set up)
        Company company = new Company("Rapid Deliveries");
        Employee employee1 = new Employee("Olivia", EmployeeType.PART_TIME);
        Employee employee2 = new Employee("Paul", EmployeeType.PART_TIME);
        
        Vehicle vehicle1 = new OwnedVehicle("AAA000");
        Vehicle vehicle2 = new OwnedVehicle("BBB111");
        
        company.addEmployee(employee1);
        company.addEmployee(employee2);
        company.addVehicle(vehicle1);
        company.addVehicle(vehicle2);

        List<String> registrationNumbers = company.getPartTimeDriverVehicleRegistrationNumbers();
        assertEquals("Registration numbers count mismatch", 0, registrationNumbers.size());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.012

OK (5 tests)


*/