
import static org.junit.Assert.*;
import java.util.Date;
public class CountEmployeesInProductionProjectsTest {
    @org.junit.Test
    public void tc1_CountEmployeesInSingleDepartmentWithProductionProjects() {
        // Create a company C001
        Company companyC001 = new Company();

        // Create department D001
        Department departmentD001 = new Department();
        departmentD001.setID("D001");
        departmentD001.setEmail("department1@example.com");
        companyC001.addDepartment(departmentD001);

        // Add production project
        ProductionProject project1 = new ProductionProject();
        project1.setTitle("Product Launch");
        project1.setSiteCode("PL123");
        departmentD001.addProject(project1);

        // Hire 3 permanent employees
        Employee emp1 = new Employee();
        emp1.setType(EmployeeType.PERMANENT);
        emp1.setName("Alice");
        emp1.setID("E001");
        departmentD001.addEmployee(emp1);

        Employee emp2 = new Employee();
        emp2.setType(EmployeeType.PERMANENT);
        emp2.setName("Bob");
        emp2.setID("E002");
        departmentD001.addEmployee(emp2);

        Employee emp3 = new Employee();
        emp3.setType(EmployeeType.PERMANENT);
        emp3.setName("Charlie");
        emp3.setID("E003");
        departmentD001.addEmployee(emp3);

        // Hire 2 temporary employees
        Employee emp4 = new Employee();
        emp4.setType(EmployeeType.TEMPORARY);
        emp4.setName("David");
        emp4.setID("E004");
        departmentD001.addEmployee(emp4);

        Employee emp5 = new Employee();
        emp5.setType(EmployeeType.TEMPORARY);
        emp5.setName("Eve");
        emp5.setID("E005");
        departmentD001.addEmployee(emp5);

        // Assertions
        int employeeCount = companyC001.countEmployeesInProductionProjects();
        assertEquals("Total number of permanent employees mismatch", 5, employeeCount);
    }

    @org.junit.Test
    public void tc2_CountEmployeesAcrossMultipleDepartments() {
        // Create a company C002
        Company companyC002 = new Company();

        // Create departments D001 and D002
        Department departmentD001 = new Department();
        departmentD001.setID("D001");
        departmentD001.setEmail("department1@example.com");
        companyC002.addDepartment(departmentD001);

        Department departmentD002 = new Department();
        departmentD002.setID("D002");
        departmentD002.setEmail("department2@example.com");
        companyC002.addDepartment(departmentD002);

        // Add production project to D001
        ProductionProject project2 = new ProductionProject();
        project2.setTitle("Factory Upgrade");
        project2.setSiteCode("FU456");
        departmentD001.addProject(project2);

        // Hire 4 permanent employees in D001
        for (int i = 1; i <= 4; i++) {
            Employee emp = new Employee();
            emp.setType(EmployeeType.PERMANENT);
            emp.setName("Permanent Employee " + i);
            emp.setID("E00" + i);
            departmentD001.addEmployee(emp);
        }

        // Add production project to D002
        ProductionProject project3 = new ProductionProject();
        project3.setTitle("New Product Development");
        project3.setSiteCode("NPD789");
        departmentD002.addProject(project3);

        // Hire 3 temporary employees in D002
        for (int i = 5; i <= 7; i++) {
            Employee emp = new Employee();
            emp.setType(EmployeeType.TEMPORARY);
            emp.setName("Temporary Employee " + (i - 4));
            emp.setID("E00" + i);
            departmentD002.addEmployee(emp);
        }

        // Assertions
        int employeeCount = companyC002.countEmployeesInProductionProjects();
        assertEquals("Total number of permanent employees mismatch", 7, employeeCount);
    }

    @org.junit.Test
    public void tc3_CountEmployeesWithNoProductionProjects() {
        // Create a company C003
        Company companyC003 = new Company();

        // Create department D003
        Department departmentD003 = new Department();
        departmentD003.setID("D003");
        departmentD003.setEmail("department3@example.com");
        companyC003.addDepartment(departmentD003);

        // Add a research project (no production project)
        ResearchProject project4 = new ResearchProject();
        project4.setTitle("Market Research");
        departmentD003.addProject(project4);

        // Hire 2 permanent employees
        Employee emp1 = new Employee();
        emp1.setType(EmployeeType.PERMANENT);
        emp1.setName("Frank");
        emp1.setID("E006");
        departmentD003.addEmployee(emp1);

        Employee emp2 = new Employee();
        emp2.setType(EmployeeType.PERMANENT);
        emp2.setName("Grace");
        emp2.setID("E007");
        departmentD003.addEmployee(emp2);

        // Assertions
        int employeeCount = companyC003.countEmployeesInProductionProjects();
        assertEquals("Total number of employees mismatch", 0, employeeCount);
    }

    @org.junit.Test
    public void tc4_CountEmployeesWithMixedProjectTypes() {
        // Create a company C004
        Company companyC004 = new Company();

        // Create department D004
        Department departmentD004 = new Department();
        departmentD004.setID("D004");
        departmentD004.setEmail("department4@example.com");
        companyC004.addDepartment(departmentD004);

        // Add a production project
        ProductionProject project5 = new ProductionProject();
        project5.setTitle("Process Optimization");
        project5.setSiteCode("PO101");
        departmentD004.addProject(project5);

        // Hire 2 temporary employees
        for (int i = 1; i <= 2; i++) {
            Employee emp = new Employee();
            emp.setType(EmployeeType.TEMPORARY);
            emp.setName("Temporary Employee " + i);
            emp.setID("E00" + (i + 10));
            departmentD004.addEmployee(emp);
        }

        // Add a community project and an education project
        CommunityProject project6 = new CommunityProject();
        project6.setTitle("Community Support Initiative");
        departmentD004.addProject(project6);

        EducationProject project7 = new EducationProject();
        project7.setTitle("Scholarship Program");
        departmentD004.addProject(project7);

        // Assertions
        int employeeCount = companyC004.countEmployeesInProductionProjects();
        assertEquals("Total number of temporary employees mismatch", 2, employeeCount);
    }

    @org.junit.Test
    public void tc5_CountEmployeesInDepartmentWithoutActiveProjects() {
        // Create a company C005
        Company companyC005 = new Company();

        // Create department D005
        Department departmentD005 = new Department();
        departmentD005.setID("D005");
        departmentD005.setEmail("department5@example.com");
        companyC005.addDepartment(departmentD005);

        // Hire 3 permanent employees
        for (int i = 1; i <= 3; i++) {
            Employee emp = new Employee();
            emp.setType(EmployeeType.PERMANENT);
            emp.setName("Permanent Employee " + i);
            emp.setID("E00" + (i + 20));
            departmentD005.addEmployee(emp);
        }

        // No projects are currently ongoing in this department

        // Assertions
        int employeeCount = companyC005.countEmployeesInProductionProjects();
        assertEquals("Total number of employees mismatch", 0, employeeCount);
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
 * Time: 0.032
 * 
 * OK (5 tests)
 * 
 * 
 */