
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
// Other required imports
public class ManagerSubordinatesTest {

    // Instance variables for test objects
    private Manager manager;
    private Worker worker;
    private SalesPeople salesPerson;
    private ShiftWorker shiftWorker;
    private OffShiftWorker offShiftWorker;

    @Test
    public void testSingleManagerWithMultipleSubordinates() {
        // Test Case 1 setup
        manager = new Manager("Sales", "M1", new Date(), "1234", 75000, "Senior Manager");
        worker = new Worker("Sales", "W1", new Date(), "5678", 40, 20) {
        };
        salesPerson = new SalesPeople("Sales", "S1", new Date(), "9101", 50000, 200000, 0.05);
        Manager manager2 = new Manager("Sales", "M2", new Date(), "1121", 70000, "Junior Manager");

        manager.addSubordinate(worker);
        manager.addSubordinate(salesPerson);
        manager.addSubordinate(manager2);

        // Assertion
        assertEquals("Number of subordinates mismatch", 3, manager.getDirectSubordinateEmployeesCount());
    }

    @Test
    public void testManagerWithNoSubordinates() {
        // Test Case 2 setup
        manager = new Manager("Marketing", "M1", new Date(), "1234", 80000, "Marketing Manager");

        // No subordinates assigned

        // Assertion
        assertEquals("Number of subordinates mismatch", 0, manager.getDirectSubordinateEmployeesCount());
    }

    @Test
    public void testMultipleManagersWithDifferentNumberOfSubordinates() {
        // Test Case 3 setup
        Manager managerA = new Manager("IT", "A", new Date(), "2222", 90000, "IT Manager");
        shiftWorker = new ShiftWorker("IT", "SW1", new Date(), "3333", 40, 25, 200);
        offShiftWorker = new OffShiftWorker("IT", "OSW1", new Date(), "4444", 35, 22);
        salesPerson = new SalesPeople("IT", "SP1", new Date(), "5555", 60000, 250000, 0.04);
        managerA.addSubordinate(shiftWorker);
        managerA.addSubordinate(offShiftWorker);
        managerA.addSubordinate(salesPerson);

        Manager managerB = new Manager("IT", "B", new Date(), "6666", 95000, "Head of IT");
        managerB.addSubordinate(new ShiftWorker("IT", "SW2", new Date(), "7777", 40, 25, 300));
        managerB.addSubordinate(new OffShiftWorker("IT", "OSW2", new Date(), "8888", 35, 22));
        managerB.addSubordinate(new SalesPeople("IT", "SP2", new Date(), "9999", 65000, 300000, 0.05));
        managerB.addSubordinate(new SalesPeople("IT", "SP3", new Date(), "1010", 60000, 260000, 0.06));
        managerB.addSubordinate(new ShiftWorker("IT", "SW3", new Date(), "1111", 40, 25, 250));
        managerB.addSubordinate(new OffShiftWorker("IT", "OSW3", new Date(), "1212", 35, 22));
        managerB.addSubordinate(new SalesPeople("IT", "SP4", new Date(), "1313", 64000, 280000, 0.07));

        // Assertions
        assertEquals("Number of subordinates mismatch for Manager A", 3, managerA.getDirectSubordinateEmployeesCount());
        assertEquals("Number of subordinates mismatch for Manager B", 7, managerB.getDirectSubordinateEmployeesCount());
    }

    @Test
    public void testManagerWithSingleSubordinate() {
        // Test Case 4 setup
        manager = new Manager("HR", "M1", new Date(), "3535", 73000, "HR Manager");
        worker = new Worker("HR", "W1", new Date(), "3636", 40, 18) {
        };

        manager.addSubordinate(worker);

        // Assertion
        assertEquals("Number of subordinates mismatch", 1, manager.getDirectSubordinateEmployeesCount());
    }

    @Test
    public void testMultipleManagersWithNestedSubordinates() {
        // Test Case 5 setup
        Manager managerA = new Manager("Finance", "A", new Date(), "4747", 120000, "Finance Head");
        worker = new Worker("Finance", "W1", new Date(), "4848", 40, 20) {
        };
        salesPerson = new SalesPeople("Finance", "S1", new Date(), "4949", 75000, 350000, 0.06);
        SalesPeople salesPerson2 = new SalesPeople("Finance", "S2", new Date(), "5050", 70000, 270000, 0.05);
        SalesPeople salesPerson3 = new SalesPeople("Finance", "S3", new Date(), "5151", 68000, 280000, 0.06);
        Manager managerB = new Manager("Finance", "B", new Date(), "5252", 110000, "Junior Finance Manager");

        managerA.addSubordinate(worker);
        managerA.addSubordinate(salesPerson);
        managerA.addSubordinate(salesPerson2);
        managerA.addSubordinate(salesPerson3);
        managerA.addSubordinate(managerB);

        managerB.addSubordinate(worker);

        // Assertions
        assertEquals("Number of subordinates mismatch for Manager A", 5, managerA.getDirectSubordinateEmployeesCount());
        assertEquals("Number of subordinates mismatch for Manager B", 1, managerB.getDirectSubordinateEmployeesCount());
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
 * Time: 0.009
 * 
 * OK (5 tests)
 * 
 * 
 */