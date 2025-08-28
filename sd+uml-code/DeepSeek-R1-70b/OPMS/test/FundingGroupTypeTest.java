
import static org.junit.Assert.*;
import java.util.Date;
public class FundingGroupTypeTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_RetrieveFundingGroupTypeForSingleCommunityProject() {
        // Test logic for retrieving funding group type for a single community project
        Department department = new Department();
        department.setID("D001");
        department.setEmail("department1@example.com");

        CommunityProject communityProject = new CommunityProject();
        communityProject.setTitle("Community Clean-Up");
        communityProject.setDescription("A project to clean the local park");
        communityProject.setBudget(5000);
        communityProject.setDeadline(new Date(2025 - 1900, 11, 31)); // December 31, 2025

        FundingGroup fundingGroup = new FundingGroup();
        fundingGroup.setName("Government Group");
        fundingGroup.setType(FundingGroupType.GOVERNMENT);
        communityProject.setFundingGroup(fundingGroup);

        department.addProject(communityProject);

        // Actual assertion
        assertEquals("Expected funding group type size mismatch", 1,
                department.getFundingGroupTypeCommunityProjects().size());
        assertEquals("Funding group type mismatch", FundingGroupType.GOVERNMENT,
                department.getFundingGroupTypeCommunityProjects().get(0));
    }

    @org.junit.Test
    public void tc2_RetrieveFundingGroupTypeForMultipleCommunityProjects() {
        // Test logic for retrieving funding group types for multiple community projects
        Department department = new Department();
        department.setID("D002");
        department.setEmail("department2@example.com");

        CommunityProject project1 = new CommunityProject();
        project1.setTitle("Food Drive");
        project1.setDescription("Collect food for the needy");
        project1.setBudget(3000);
        project1.setDeadline(new Date(2025 - 1900, 10, 15)); // November 15, 2025
        FundingGroup fundingGroup1 = new FundingGroup();
        fundingGroup1.setName("Private Group");
        fundingGroup1.setType(FundingGroupType.PRIVATE);
        project1.setFundingGroup(fundingGroup1);

        CommunityProject project2 = new CommunityProject();
        project2.setTitle("Health Awareness Campaign");
        project2.setDescription("Promote health screenings");
        project2.setBudget(2000);
        project2.setDeadline(new Date(2025 - 1900, 9, 20)); // October 20, 2025
        FundingGroup fundingGroup2 = new FundingGroup();
        fundingGroup2.setName("Mixed Group");
        fundingGroup2.setType(FundingGroupType.MIXED);
        project2.setFundingGroup(fundingGroup2);

        department.addProject(project1);
        department.addProject(project2);

        // Actual assertion
        assertEquals("Expected funding group type size mismatch", 2,
                department.getFundingGroupTypeCommunityProjects().size());
        assertEquals("Funding group type at index 0 mismatch", FundingGroupType.PRIVATE,
                department.getFundingGroupTypeCommunityProjects().get(0));
        assertEquals("Funding group type at index 1 mismatch", FundingGroupType.MIXED,
                department.getFundingGroupTypeCommunityProjects().get(1));
    }

    @org.junit.Test
    public void tc3_NoCommunityProjectsInDepartment() {
        // Test logic for retrieving funding group type when no projects exist
        Department department = new Department();
        department.setID("D003");
        department.setEmail("department3@example.com");

        // No community projects are added

        // Actual assertion
        assertEquals("Expected funding group type size mismatch", 0,
                department.getFundingGroupTypeCommunityProjects().size());
    }

    @org.junit.Test
    public void tc4_RetrieveFundingGroupTypeWithMultipleDepartments() {
        // Test logic for retrieving funding group types with multiple departments
        Department department1 = new Department();
        department1.setID("D004");
        department1.setEmail("department4@example.com");

        CommunityProject communityProject = new CommunityProject();
        communityProject.setTitle("Neighborhood Beautification");
        communityProject.setDescription("Enhancing community space");
        communityProject.setBudget(7500);
        communityProject.setDeadline(new Date(2025 - 1900, 11, 1)); // December 1, 2025
        FundingGroup fundingGroup = new FundingGroup();
        fundingGroup.setName("Mixed Group");
        fundingGroup.setType(FundingGroupType.MIXED);
        communityProject.setFundingGroup(fundingGroup);
        department1.addProject(communityProject);

        Department department2 = new Department();
        department2.setID("D005");
        department2.setEmail("department5@example.com");

        CommunityProject communityProject2 = new CommunityProject();
        communityProject2.setTitle("Local Library Improvement");
        FundingGroup fundingGroup2 = new FundingGroup();
        fundingGroup2.setName("Government Group");
        fundingGroup2.setType(FundingGroupType.GOVERNMENT);
        communityProject2.setFundingGroup(fundingGroup2);
        department2.addProject(communityProject2);

        // Actual assertion for department D004
        assertEquals("Expected funding group type size mismatch for D004", 1,
                department1.getFundingGroupTypeCommunityProjects().size());
        assertEquals("Funding group type mismatch in D004", FundingGroupType.MIXED,
                department1.getFundingGroupTypeCommunityProjects().get(0));

        // Actual assertion for department D005
        assertEquals("Expected funding group type size mismatch for D005", 1,
                department2.getFundingGroupTypeCommunityProjects().size());
        assertEquals("Funding group type mismatch in D005", FundingGroupType.GOVERNMENT,
                department2.getFundingGroupTypeCommunityProjects().get(0));
    }

    @org.junit.Test
    public void tc5_FundingGroupTypeWithInvalidDepartmentID() {
        // Test logic for retrieving funding group types in an invalid department
        Department department = new Department();
        department.setID("D999");

        // No community projects are added

        // Actual assertion
        assertEquals("Expected funding group type size mismatch", 0,
                department.getFundingGroupTypeCommunityProjects().size());
    }
}

/*
 * compile_result:
 * 注: D:\eclipse-workshop\testCase\src\test\java\FundingGroupTypeTest.
 * java使用或覆盖了已过时的 API。
 * 注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.035
 * 
 * OK (5 tests)
 * 
 * 
 */