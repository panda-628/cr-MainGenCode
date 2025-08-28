import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class CompanyTest {

    @Test
    public void tc1_CompanyWithBothManagedAndUnmanagedDepartments() {
        // Test logic for TC1: "Company with Both Managed and Unmanaged Departments"
        
        // SetUp:
        Company company = new Company();

        // Create employees
        Employee m1 = new Employee();

        // Add departments
        Department managedDept = new Department();
        Department unmanagedDept = new Department();
        Department newDept = new Department();

        company.addDepartment(managedDept);
        company.addDepartment(unmanagedDept);
        company.addDepartment(newDept);

        // Add employees to the company
        company.addEmployee(m1);

        // Assign manager to "Managed" department
        company.assignManager(m1, managedDept);

        // Action: List departments without manager
        List<Department> result = company.listDepartmentsWithoutManager();

        // Expected Output: ["Unmanaged", "New"]
        assertNotNull("Expected list of unmanaged departments, got null.", result);
        assertEquals("Mismatch in number of unmanaged departments", 2, result.size());
        assertTrue("Expected 'Unmanaged' department in the result.", result.contains(unmanagedDept));
        assertTrue("Expected 'New' department in the result.", result.contains(newDept));
    }

    @Test
    public void tc2_FullyManagedCompany() {
        // Test logic for TC2: "Fully Managed Company"
        
        // SetUp:
        Company company = new Company();

        // Create employees
        Employee m1 = new Employee();
        Employee m2 = new Employee();
        Employee m3 = new Employee();

        // Add departments
        Department dept1 = new Department();
        Department dept2 = new Department();
        Department dept3 = new Department();

        company.addDepartment(dept1);
        company.addDepartment(dept2);
        company.addDepartment(dept3);

        // Add employees to the company
        company.addEmployee(m1);
        company.addEmployee(m2);
        company.addEmployee(m3);

        // Assign managers to each department
        company.assignManager(m1, dept1);
        company.assignManager(m2, dept2);
        company.assignManager(m3, dept3);

        // Action: List departments without manager
        List<Department> result = company.listDepartmentsWithoutManager();

        // Expected Output: null
        assertNull("Expected null when all departments are managed.", result);
    }

    @Test
    public void tc3_EmptyCompany() {
        // Test logic for TC3: "Empty Company"
        
        // SetUp:
        Company company = new Company();

        // Action: List departments without manager
        List<Department> result = company.listDepartmentsWithoutManager();

        // Expected Output: null
        assertNull("Expected null for a company with no departments.", result);
    }

    @Test
    public void tc4_SingleUnmanagedDepartment() {
        // Test logic for TC4: "Single Unmanaged Department"
        
        // SetUp:
        Company company = new Company();

        // Add "Orphan" department
        Department orphanDept = new Department();
        company.addDepartment(orphanDept);

        // Action: List departments without manager
        List<Department> result = company.listDepartmentsWithoutManager();

        // Expected Output: ["Orphan"]
        assertNotNull("Expected list of unmanaged departments, got null.", result);
        assertEquals("Mismatch in number of unmanaged departments", 1, result.size());
        assertTrue("Expected 'Orphan' department in the result.", result.contains(orphanDept));
    }

    @Test
    public void tc5_AfterManagerRemoval() {
        // Test logic for TC5: "After Manager Removal"
        
        // SetUp:
        Company company = new Company();

        // Create employee
        Employee m1 = new Employee();

        // Create "Volatile" department
        Department volatileDept = new Department();

        company.addDepartment(volatileDept);
        company.addEmployee(m1);

        // Assign manager to "Volatile" department
        company.assignManager(m1, volatileDept);

        // Remove manager
        volatileDept.deleteEmployee(m1);

        // Action: List departments without manager
        List<Department> result = company.listDepartmentsWithoutManager();

        // Expected Output: ["Volatile"]
        assertNotNull("Expected list of unmanaged departments, got null.", result);
        assertEquals("Mismatch in number of unmanaged departments", 1, result.size());
        assertTrue("Expected 'Volatile' department in the result.", result.contains(volatileDept));
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.008

OK (5 tests)


*/