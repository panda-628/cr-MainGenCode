/**
 * Department class represents a department in a company.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getter and setter methods

    /**
     * Calculate the average budget amount of all projects in the department.
     * @return The average budget amount of all projects in the department.
     */
public Department() {
    }
    public double calculateAverageBudget() {
        // Logic to calculate average budget
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return List of funding group types of all community projects within the department.
     */
    public List<String> retrieveCommunityProjectFundingGroup() {
        // Logic to retrieve funding group type
    }
}

/**
 * Employee class represents an employee in a department.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeID;
    private int employeeNumber;
    private boolean isTemporary;

    // Getter and setter methods
public Employee() {
    }
}

/**
 * Project class represents a project in a department.
 */
 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline;
    private String type;
    private String siteCode;
    private FundingGroup fundingGroup;

    // Getter and setter methods
public Project() {
    }
}

/**
 * FundingGroup class represents a funding group for education and community projects.
 */
 class FundingGroup {
    private String type;

    // Getter and setter methods
public FundingGroup() {
    }
}

/**
 * Company class represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    // Getter and setter methods

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of the company.
     * @return The total budget of all projects in the company.
     */
public Company() {
    }
    public double calculateTotalBudget() {
        // Logic to calculate total budget
    }

    /**
     * Count the total number of employees working on production projects across all departments in the company.
     * @return The total number of employees working on production projects in the company.
     */
    public int countEmployeesOnProductionProjects() {
        // Logic to count employees on production projects
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample7\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample7\src\FJC.java:8: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample7\src\FJC.java:24: 错误: 找不到符号
    public List<String> retrieveCommunityProjectFundingGroup() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample7\src\FJC.java:70: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
4 个错误
=== END COMPILE LOG ===*/
