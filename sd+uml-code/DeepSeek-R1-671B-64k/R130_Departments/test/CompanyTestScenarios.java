import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Test suite for the described test scenarios
public class CompanyTestScenarios {
    
    @Test
    public void tc1_AssignValidEmployeeToManagerlessDepartment() {
        Company company = new Company();
        Department sales = new Department();
        Employee e001 = new Employee();
        
        company.addDepartment(sales);
        company.addEmployee(e001);
        
        boolean result = company.assignManager(e001, sales);
        
        assertEquals("Expected employee to be assigned as manager", true, result);
        assertEquals("Manager mismatch", e001, sales.getManager());
    }
    
    @Test
    public void tc2_AssignNonExistentEmployee() {
        Company company = new Company();
        Department finance = new Department();
        Employee e999 = new Employee();
        
        company.addDepartment(finance);
        
        boolean result = company.assignManager(e999, finance);
        
        assertEquals("Expected to fail due to non-existent employee", false, result);
        assertNull("Finance department should not have manager", finance.getManager());
    }
    
    @Test
    public void tc3_ReassignToDepartmentWithExistingManager() {
        Company company = new Company();
        Department it = new Department();
        Employee e002 = new Employee();
        Employee e003 = new Employee();
        
        company.addDepartment(it);
        company.addEmployee(e002);
        company.addEmployee(e003);
        company.assignManager(e002, it);
        
        boolean result = company.assignManager(e003, it);
        
        assertEquals("Expected to fail due to existing manager", false, result);
        assertEquals("Manager should still be e002", e002, it.getManager());
    }
    
    @Test
    public void tc4_AssignEmployeeFromDifferentDepartment() {
        Company company = new Company();
        Department rnd = new Department();
        Department support = new Department();
        Employee e004 = new Employee();
        
        company.addDepartment(rnd);
        company.addDepartment(support);
        company.addEmployee(e004);
        
        boolean result = company.assignManager(e004, support);
        
        assertEquals("Expected to successfully assign employee as manager", true, result);
        assertEquals("Support's manager should be e004", e004, support.getManager());
    }
    
    @Test
    public void tc5_AssignToNonExistentDepartment() {
        Company company = new Company();
        Department ghostDept = new Department();
        Employee e001 = new Employee();
        
        company.addEmployee(e001);
        
        boolean result = company.assignManager(e001, ghostDept);
        
        assertEquals("Expected to fail due to non-existent department", false, result);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.017

OK (5 tests)


*/