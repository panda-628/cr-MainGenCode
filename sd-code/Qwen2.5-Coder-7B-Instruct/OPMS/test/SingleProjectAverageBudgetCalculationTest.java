
import static org.junit.Assert.*;
import java.util.Date;
public class SingleProjectAverageBudgetCalculationTest {
    @org.junit.Test
    public void tc1_SingleProjectAverageBudgetCalculation() {
        // Test logic (implement test case 1 set up)
        Department departmentD001 = new Department();
        departmentD001.setID("D001");
        departmentD001.setEmail("marketing@company.com");

        ProductionProject project1 = new ProductionProject();
        project1.setTitle("Ads Campaign");
        project1.setDescription("Q1 advertising budget");
        project1.setBudget(50000);
        project1.setDeadline(new Date(2025 - 1900, 11, 31)); // December 31, 2025

        ProductionProject project2 = new ProductionProject();
        project2.setTitle("Market Research");
        project2.setDescription("Research on consumer behavior");
        project2.setBudget(30000);
        project2.setDeadline(new Date(2025 - 1900, 10, 30)); // November 30, 2025

        departmentD001.addProject(project1);
        departmentD001.addProject(project2);

        Department departmentD002 = new Department();
        departmentD002.setID("D002");
        departmentD002.setEmail("development@company.com");

        ProductionProject project3 = new ProductionProject();
        project3.setTitle("New Feature Development");
        project3.setDescription("Developing a new feature");
        project3.setBudget(200000);
        project3.setDeadline(new Date(2026 - 1900, 0, 15)); // January 15, 2026

        departmentD002.addProject(project3);

        // Calculate average budget for department D001
        double averageBudgetD001 = departmentD001.calculateAverageBudget();

        // Assertions
        assertEquals("Average budget calculation for department D001 is incorrect", 40000.0, averageBudgetD001, 0.01);
    }

    @org.junit.Test
    public void tc2_MultipleDepartmentsAverageBudgetCalculation() {
        // Test logic (implement test case 2 set up)
        Department departmentD001 = new Department();
        departmentD001.setID("D001");
        departmentD001.setEmail("hr@company.com");

        ProductionProject project1 = new ProductionProject();
        project1.setTitle("Employee Training");
        project1.setDescription("Training for employees");
        project1.setBudget(20000);
        project1.setDeadline(new Date(2025 - 1900, 7, 15)); // August 15, 2025
        departmentD001.addProject(project1);

        Department departmentD002 = new Department();
        departmentD002.setID("D002");
        departmentD002.setEmail("sales@company.com");

        ProductionProject project2 = new ProductionProject();
        project2.setTitle("Sales Strategy");
        project2.setDescription("New sales strategy implementation");
        project2.setBudget(40000);
        project2.setDeadline(new Date(2025 - 1900, 8, 15)); // September 15, 2025
        departmentD002.addProject(project2);

        Department departmentD003 = new Department();
        departmentD003.setID("D003");
        departmentD003.setEmail("it@company.com");

        ProductionProject project3 = new ProductionProject();
        project3.setTitle("System Upgrade");
        project3.setDescription("Upgrade company systems");
        project3.setBudget(60000);
        project3.setDeadline(new Date(2025 - 1900, 9, 1)); // October 1, 2025
        departmentD003.addProject(project3);

        // Calculate average budget for each department
        double averageBudgetD001 = departmentD001.calculateAverageBudget();
        double averageBudgetD002 = departmentD002.calculateAverageBudget();
        double averageBudgetD003 = departmentD003.calculateAverageBudget();

        // Assertions
        assertEquals("Average budget for department D001 is incorrect", 20000.0, averageBudgetD001, 0.01);
        assertEquals("Average budget for department D002 is incorrect", 40000.0, averageBudgetD002, 0.01);
        assertEquals("Average budget for department D003 is incorrect", 60000.0, averageBudgetD003, 0.01);

        // Calculate overall average budget across departments
        double overallAverageBudget = (averageBudgetD001 + averageBudgetD002 + averageBudgetD003) / 3;
        assertEquals("Overall average budget for departments is incorrect", 40000.0, overallAverageBudget, 0.01);
    }

    @org.junit.Test
    public void tc3_SingleProjectCalculationForZeroBudget() {
        // Test logic (implement test case 3 set up)
        Department departmentD004 = new Department();
        departmentD004.setID("D004");
        departmentD004.setEmail("finance@company.com");

        ProductionProject project = new ProductionProject();
        project.setTitle("Budget Review");
        project.setDescription("Review of the annual budget");
        project.setBudget(0);
        project.setDeadline(new Date(2025 - 1900, 6, 30)); // July 30, 2025
        departmentD004.addProject(project);

        // Calculate average budget for department D004
        double averageBudgetD004 = departmentD004.calculateAverageBudget();

        // Assertions
        assertEquals("Average budget for department D004 with zero budget project is incorrect", 0.0, averageBudgetD004,
                0.01);
    }

    @org.junit.Test
    public void tc4_NoProjectsInDepartment() {
        // Test logic (implement test case 4 set up)
        Department departmentD005 = new Department();
        departmentD005.setID("D005");
        departmentD005.setEmail("research@company.com");

        // Calculate average budget for department D005 (which has no projects)
        double averageBudgetD005 = departmentD005.calculateAverageBudget();

        // Assertions
        assertEquals("Average budget for department D005 with no projects is incorrect", 0.0, averageBudgetD005, 0.01);
    }

    @org.junit.Test
    public void tc5_ProjectsWithDifferentBudgetsCalculation() {
        // Test logic (implement test case 5 set up)
        Department departmentD006 = new Department();
        departmentD006.setID("D006");
        departmentD006.setEmail("product@company.com");

        ProductionProject project1 = new ProductionProject();
        project1.setTitle("Product Launch");
        project1.setDescription("Launching new product");
        project1.setBudget(150000);
        project1.setDeadline(new Date(2025 - 1900, 11, 1)); // December 1, 2025
        departmentD006.addProject(project1);

        ProductionProject project2 = new ProductionProject();
        project2.setTitle("Market Analysis");
        project2.setDescription("Analysis of market trends");
        project2.setBudget(75000);
        project2.setDeadline(new Date(2025 - 1900, 9, 15)); // October 15, 2025
        departmentD006.addProject(project2);

        ProductionProject project3 = new ProductionProject();
        project3.setTitle("Client Engagement");
        project3.setDescription("Engaging with key clients");
        project3.setBudget(50000);
        project3.setDeadline(new Date(2025 - 1900, 10, 30)); // November 30, 2025
        departmentD006.addProject(project3);

        // Calculate average budget for department D006
        double averageBudgetD006 = departmentD006.calculateAverageBudget();

        // Assertions
        assertEquals("Average budget for department D006 with different budgets is incorrect", 91666.67,
                averageBudgetD006, 0.01);
    }
}

/*
 * compile_result:
 * 注: D:\eclipse-workshop\testCase\src\test\java\
 * SingleProjectAverageBudgetCalculationTest.java使用或覆盖了已过时的 API。
 * 注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.025
 * 
 * OK (5 tests)
 * 
 * 
 */