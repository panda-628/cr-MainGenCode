import static org.junit.Assert.*;
import java.util.List;
import org.junit.Test;
public class DepartmentManagerAssignmentTest {
    
    // Test Case 1: "Check Department with Assigned Manager"
    @Test
    public void tc1_checkDepartmentWithAssignedManager() {
        // Setup: Create a company with department and assign an employee as manager
        Company company = new Company();
        Department department = new Department();
        company.addDepartment(department);

        Employee employee = new Employee();
        company.addEmployee(employee);

        boolean isAssigned = company.assignManager(employee, department);
        assertTrue("Manager should be assigned successfully", isAssigned);

        // Action: Verify manager assignment for department
        boolean hasManager = department.hasManager();

        // Expected Output: true
        assertTrue("The department should have a manager assigned", hasManager);
    }

    // Test Case 2: "Check Managerless Department"
    @Test
    public void tc2_checkManagerlessDepartment() {
        // Setup: Create company with a department having no manager
        Company company = new Company();
        Department department = new Department();
        company.addDepartment(department);

        // Action: Verify manager assignment for department
        boolean hasManager = department.hasManager();

        // Expected Output: false
        assertFalse("The department should not have a manager assigned", hasManager);
    }

    // Test Case 3: "Check After Manager Removal"
    @Test
    public void tc3_checkAfterManagerRemoval() {
        // Setup: Create a company with department, assign manager, and then delete manager
        Company company = new Company();
        Department department = new Department();
        company.addDepartment(department);

        Employee employee = new Employee();
        company.addEmployee(employee);

        // Assign the manager
        company.assignManager(employee, department);
        assertTrue("The department should initially have a manager", department.hasManager());

        // Delete the manager
        boolean isRemoved = department.deleteEmployee(employee);
        assertTrue("The manager should be removed successfully", isRemoved);

        // Action: Verify manager assignment
        boolean hasManager = department.hasManager();

        // Expected Output: false
        assertFalse("The department should not have a manager after removal", hasManager);
    }

    // Test Case 4: "Check Non-Existent Department"
    @Test
    public void tc4_checkNonExistentDepartment() {
        // Setup: Create an empty company
        Company company = new Company();

        // Create a new department but do not add it to the company
        Department nonExistentDept = new Department();

        // Action: Verify manager assignment for the non-existent department
        boolean hasManager = nonExistentDept.hasManager();

        // Expected Output: false
        assertFalse("Non-existent department should not have any manager", hasManager);
    }

    // Test Case 5: "Check Recently Assigned Manager"
    @Test
    public void tc5_checkRecentlyAssignedManager() {
        // Setup: Create a company with department and assign manager
        Company company = new Company();
        Department department = new Department();
        company.addDepartment(department);

        Employee employee = new Employee();
        company.addEmployee(employee);

        // Assign the manager
        boolean isAssigned = company.assignManager(employee, department);
        assertTrue("Manager should be assigned successfully", isAssigned);

        // Action: Verify manager assignment for department
        boolean hasManager = department.hasManager();

        // Expected Output: true
        assertTrue("The department should have a manager assigned after immediate assignment", hasManager);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.014

OK (5 tests)


*/