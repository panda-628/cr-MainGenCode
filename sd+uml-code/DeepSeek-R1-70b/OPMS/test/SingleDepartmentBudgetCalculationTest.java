
import static org.junit.Assert.*;
import java.util.Date;
public class SingleDepartmentBudgetCalculationTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_SingleDepartmentBudgetCalculation() {
        // Test logic (implement test case 1 set up)
        Company company = new Company();
        Department department = new Department();
        department.setID("D001");
        department.setEmail("department1@company.com");
        company.addDepartment(department);

        Project project1 = new ProductionProject();
        project1.setTitle("Website Redevelopment");
        project1.setDescription("Redesigning the company website");
        project1.setBudget(10000);
        project1.setDeadline(new Date(2025 - 1900, 12 - 1, 31)); // Set date year, month, day

        Project project2 = new ProductionProject();
        project2.setTitle("Mobile App Development");
        project2.setDescription("Developing a customer service app");
        project2.setBudget(15000);
        project2.setDeadline(new Date(2026 - 1900, 1 - 1, 15)); // Set date year, month, day

        department.addProject(project1);
        department.addProject(project2);

        double totalBudget = company.calculateTotalBudget(); // Testing: calculateTotalBudget(): double

        assertEquals("Total budget mismatch", 25000, totalBudget, 0.01);
    }

    @org.junit.Test
    public void tc2_MultipleDepartmentsBudgetCalculation() {
        // Test logic (implement test case 2 set up)
        Company company = new Company();

        Department department1 = new Department();
        department1.setID("D001");
        department1.setEmail("department1@company.com");
        company.addDepartment(department1);

        Project project1 = new ProductionProject();
        project1.setTitle("HR Software");
        project1.setBudget(20000);
        department1.addProject(project1);

        Department department2 = new Department();
        department2.setID("D002");
        department2.setEmail("department2@company.com");
        company.addDepartment(department2);

        Project project2 = new ProductionProject();
        project2.setTitle("Sales Training Program");
        project2.setBudget(30000);
        department2.addProject(project2);

        Project project3 = new ProductionProject();
        project3.setTitle("Marketing Campaign");
        project3.setBudget(25000);
        department2.addProject(project3);

        double totalBudget = company.calculateTotalBudget(); // Testing: calculateTotalBudget(): double

        assertEquals("Total budget mismatch", 75000, totalBudget, 0.01);
    }

    @org.junit.Test
    public void tc3_BudgetCalculationWithZeroProjects() {
        // Test logic (implement test case 3 set up)
        Company company = new Company();
        Department department = new Department();
        department.setID("D003");
        department.setEmail("department3@company.com");
        company.addDepartment(department);

        double totalBudget = company.calculateTotalBudget(); // Testing: calculateTotalBudget(): double

        assertEquals("Expected budget should be zero", 0, totalBudget, 0.01);
    }

    @org.junit.Test
    public void tc4_EducationProjectBudgetWithFundingGroup() {
        // Test logic (implement test case 4 set up)
        Company company = new Company();

        Department department1 = new Department();
        department1.setID("D004");
        department1.setEmail("department4@company.com");
        company.addDepartment(department1);

        EducationProject educationProject = new EducationProject();
        educationProject.setTitle("Scholarship Program");
        educationProject.setBudget(50000);
        educationProject.setDeadline(new Date(2026 - 1900, 5 - 1, 31)); // Set date year, month, day
        FundingGroup fundingGroup = new FundingGroup();
        fundingGroup.setType(FundingGroupType.GOVERNMENT);
        educationProject.setFundingGroup(fundingGroup);
        department1.addProject(educationProject);

        Project project1 = new ProductionProject();
        project1.setTitle("R&D Initiative");
        project1.setBudget(70000);
        project1.setDeadline(new Date(2026 - 1900, 7 - 1, 15)); // Set date year, month, day
        department1.addProject(project1);

        Department department2 = new Department();
        department2.setID("D005");
        department2.setEmail("department5@company.com");
        company.addDepartment(department2);

        Project project2 = new ProductionProject();
        project2.setTitle("R&D5 Initiative");
        project2.setBudget(70000);
        project2.setDeadline(new Date(2026 - 1900, 7 - 1, 19)); // Set date year, month, day
        department2.addProject(project2);

        double totalBudget = company.calculateTotalBudget(); // Testing: calculateTotalBudget(): double

        assertEquals("Total budget mismatch", 190000, totalBudget, 0.01);
    }

    @org.junit.Test
    public void tc5_CommunityProjectBudgetWithMixedFundingGroup() {
        // Test logic (implement test case 5 set up)
        Company company = new Company();

        Department department = new Department();
        department.setID("D006");
        department.setEmail("department5@company.com");
        company.addDepartment(department);

        CommunityProject communityProject = new CommunityProject();
        communityProject.setTitle("Community Health Awareness");
        communityProject.setBudget(40000);
        communityProject.setDeadline(new Date(2027 - 1900, 2 - 1, 28)); // Set date year, month, day
        FundingGroup fundingGroup = new FundingGroup();
        fundingGroup.setType(FundingGroupType.MIXED);
        communityProject.setFundingGroup(fundingGroup);
        department.addProject(communityProject);

        Project project1 = new ProductionProject();
        project1.setTitle("Environmental Clean-up Initiative");
        project1.setBudget(60000);
        project1.setDeadline(new Date(2027 - 1900, 3 - 1, 30)); // Set date year, month, day
        department.addProject(project1);

        double totalBudget = company.calculateTotalBudget(); // Testing: calculateTotalBudget(): double

        assertEquals("Total budget mismatch", 100000, totalBudget, 0.01);
    }
}

/*
 * compile_result:
 * 注: D:\eclipse-workshop\testCase\src\test\java\
 * SingleDepartmentBudgetCalculationTest.java使用或覆盖了已过时的 API。
 * 注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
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