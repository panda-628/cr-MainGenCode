import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class DepartmentDeletionTest {
    @Test
    public void testDeleteExistingDepartmentWithOfficesAndEmployees() {
        // SetUp
        Company company = new Company();
        Department legal = new Department();
        Office l1 = new Office();
        Office l2 = new Office();
        Employee e101 = new Employee();

        // Add Department
        company.addDepartment(legal);

        // Add Offices
        legal.setOffice(l1);
        legal.setOffice(l2);

        // Add Employee (only manager needed for this test)
        company.addEmployee(e101);

        // Assign Headquarter and Manager
        assertTrue("Failed to assign office as headquarter", legal.assignOfficeAsHeadquarter(l1));
        assertTrue("Failed to assign employee as manager", company.assignManager(e101, legal));

        // Pre-deletion verification
        assertTrue("Department should exist before deletion", company.getDepartments().contains(legal));
        assertTrue("Employee should exist before deletion", company.getEmployees().contains(e101));
        assertFalse("Department offices should not be empty before deletion", legal.getOffices().isEmpty());
        assertNotNull("Headquarter should be set before deletion", legal.getHeadquarter());

        // Action
        boolean result = company.deleteDepartment(legal);

        // Expected Output
        assertTrue("Expected deletion to return true", result);

        // Post-deletion verification
        // 1. Verify department is removed from company
        assertFalse("Department should be removed from company", company.getDepartments().contains(legal));

        // 2. Verify manager is removed from company
        assertFalse("Manager should be removed from company employees", company.getEmployees().contains(e101));

        // 3. Verify offices are removed from department
        assertTrue("Department offices should be empty after deletion", legal.getOffices().isEmpty());

        // 4. Verify headquarter is cleared
        assertNull("Headquarter should be cleared after deletion", legal.getHeadquarter());

        // 5. Verify manager reference is cleared
        assertNull("Manager reference should be cleared after deletion", legal.getManager());
    }

    @Test
    public void testDeleteNonExistentDepartment() {
        // SetUp
        Company company = new Company();
        Department phantom = new Department();

        // Action
        boolean result = company.deleteDepartment(phantom);

        // Expected Output
        assertFalse("Expected deletion of non-existent department to return false!", result);
    }

    @Test
    public void testDeleteDepartmentWithOnlyOffices() {
        // SetUp
        Company company = new Company();
        Department emptyDept = new Department();
        Office o1 = new Office();

        // Add Department
        company.addDepartment(emptyDept);

        // Add Office
        emptyDept.setOffice(o1);

        // Action
        boolean result = company.deleteDepartment(emptyDept);

        // Expected Output
        assertTrue("Expected deletion of department with only offices to return true!", result);

        // Verification
        // Manual validation for department existence
        assertFalse("Department should not exist in company!", company.getDepartments().contains(emptyDept)); // Using
                                                                                                              // departmentList()
        assertTrue(
                "Offices within the department should be empty after deletion!",
                emptyDept.getOffices().isEmpty() // Offices should be empty
        );
    }

    @Test
    public void testDeleteLastRemainingDepartment() {
        // SetUp
        Company company = new Company();
        Department solo = new Department();

        // Add Department
        company.addDepartment(solo);

        // Action
        boolean result = company.deleteDepartment(solo);

        // Expected Output
        assertTrue("Expected deletion of last remaining department to return true!", result);

        // Verification
        // Validate department list manually
        assertTrue(
                "Company's department list should be empty after deleting the last department!",
                company.getDepartments().isEmpty() // Using departmentList()
        );
    }

    @Test
    public void testDeleteDepartmentWithManagerButNoOffices() {
        // SetUp
        Company company = new Company();
        Department remote = new Department();
        Employee e201 = new Employee();

        // Add Department
        company.addDepartment(remote);

        // Add Employee
        company.addEmployee(e201);

        // Assign Manager
        assertTrue("Failed to assign manager for department!", company.assignManager(e201, remote));

        // Action
        boolean result = company.deleteDepartment(remote);

        // Expected Output
        assertTrue("Expected deletion of department with manager but no offices to return true!", result);

        // Verification
        // Employee check
        assertFalse("Employee E201 should not exist in company!", company.getEmployees().contains(e201));
        // Manual validation for department existence
        assertFalse("Department should not exist in company!", company.getDepartments().contains(remote)); // Using
                                                                                                           // departmentList()
        assertTrue(
                "Offices within the department should be empty after deletion!",
                remote.getOffices().isEmpty() // Offices should be empty
        );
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