/**
 * Department class represents a department within a company.
 */
 class Department {
    private int departmentId;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getters and Setters

    /**
     * Calculate the average budget amount of all projects in a given department.
     * @return The average budget amount of all projects in the department.
     */
public Department() {
    }
    public double calculateAverageBudget() {
        // Logic to calculate average budget
    }

    /**
     * Retrieve the funding group type of all community projects within a given department.
     * @return A list of funding group types of all community projects in the department.
     */
    public List<String> getCommunityProjectFundingGroupTypes() {
        // Logic to retrieve funding group types
    }
}

/**
 * Employee class represents an employee working in a department.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;

    // Getters and Setters
public Employee() {
    }
}

/**
 * Project class represents a project within a department.
 */
 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline;
    private ProjectType projectType;
    private FundingGroup fundingGroup;
    private String siteCode;

    // Getters and Setters
public Project() {
    }
}

/**
 * ProjectType enum represents the types of projects.
 */
 enum ProjectType {
    PRODUCTION,
    RESEARCH,
    EDUCATION,
    COMMUNITY
}

/**
 * FundingGroup enum represents the types of funding groups.
 */
 enum FundingGroup {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Company class represents a company comprised of departments.
 */
 class Company {
    private List<Department> departments;

    // Getters and Setters

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of a company.
     * @return The total budget of all projects in the company.
     */
public Company() {
    }
    public double calculateTotalBudget() {
        // Logic to calculate total budget
    }

    /**
     * Count the total number of employees working on production projects across all departments in a company.
     * @return The number of employees working on production projects in the company.
     */
    public int countEmployeesOnProductionProjects() {
        // Logic to count employees on production projects
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:8: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:24: 错误: 找不到符号
    public List<String> getCommunityProjectFundingGroupTypes() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:79: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
4 个错误
=== END COMPILE LOG ===*/
