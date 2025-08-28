import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
import java.util.ArrayList;
public class DepartmentHeadquarterAssignmentTest {

    @Test
    public void tc1_AssignValidHeadquarterToDepartmentWithoutExistingHeadquarter() {
        // Setup
        Company company = new Company();
        Department engineering = new Department();
        company.addDepartment(engineering);
        Office officeA = new Office();
        engineering.setOffice(officeA);

        // Action
        boolean result = engineering.assignOfficeAsHeadquarter(officeA);

        // Assertion
        assertTrue("Expected assignment of a valid headquarter to succeed", result);
        assertEquals("OfficeA should be the headquarter of Engineering", officeA, engineering.getHeadquarter());
    }

    @Test
    public void tc2_AssignOfficeNotBelongingToDepartment() {
        // Setup
        Company company = new Company();
        Department engineering = new Department();
        Department marketing = new Department();
        company.addDepartment(engineering);
        company.addDepartment(marketing);
        Office officeA = new Office();
        marketing.setOffice(officeA);

        // Action
        boolean result = engineering.assignOfficeAsHeadquarter(officeA);

        // Assertion
        assertFalse("Expected assignment to fail when office does not belong to department", result);
        assertNull("Engineering department should not have a headquarter", engineering.getHeadquarter());
    }

    @Test
    public void tc3_ReassignExistingHeadquarter() {
        // Setup
        Company company = new Company();
        Department engineering = new Department();
        company.addDepartment(engineering);
        Office officeA = new Office();
        Office officeB = new Office();
        engineering.setOffice(officeA);
        engineering.setOffice(officeB);
        engineering.assignOfficeAsHeadquarter(officeA);

        // Action
        boolean result = engineering.assignOfficeAsHeadquarter(officeB);

        // Assertion
        assertFalse("Expected reassignment of headquarter to be unsuccessful", result);
        assertEquals("Headquarter should remain OfficeA", officeA, engineering.getHeadquarter());
    }

    @Test
    public void tc4_AssignToDepartmentWithSingleOffice() {
        // Setup
        Company company = new Company();
        Department hr = new Department();
        company.addDepartment(hr);
        Office hrMain = new Office();
        hr.setOffice(hrMain);

        // Action
        boolean result = hr.assignOfficeAsHeadquarter(hrMain);

        // Assertion
        assertTrue("Expected assignment to succeed for a department with a single office", result);
        assertEquals("HR's headquarter should be HR-Main", hrMain, hr.getHeadquarter());
    }

    @Test
    public void tc5_AssignToNonExistentDepartment() {
        // Setup
        Company company = new Company();
        Office officeX = new Office();

        // There is no department in the company; trying to assign headquarter to an arbitrary department
        Department nonExistentDept = new Department();

        // Action
        boolean result = nonExistentDept.assignOfficeAsHeadquarter(officeX);

        // Assertion
        assertFalse("Expected assignment to fail for a non-existent department", result);
        assertNull("Non-existent department should not have a headquarter", nonExistentDept.getHeadquarter());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.02

OK (5 tests)


*/