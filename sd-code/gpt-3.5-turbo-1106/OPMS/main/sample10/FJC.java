/**
 * Department class represents a department in a company.
 */
 class Department {
    private int id;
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
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudgetAmount();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects within a given department.
     * @return The funding group type of all community projects in the department.
     */
    public List<String> getCommunityProjectFundingGroupTypes() {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }
}

/**
 * Employee class represents an employee in a company.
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
 * Project class represents a project in a department.
 */
 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private Date deadline;
    private List<Employee> employees;

    // Getters and Setters
public Project() {
    }
}

/**
 * CommunityProject class represents a community project in a department.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getters and Setters
public CommunityProject() {
    }
}

/**
 * FundingGroup class represents a funding group for projects.
 */
 class FundingGroup {
    private String type;

    // Getters and Setters
public FundingGroup() {
    }
}

/**
 * ProductionProject class represents a production project in a department.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getters and Setters
public ProductionProject() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:05
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:8: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:28: 错误: 找不到符号
    public List<String> getCommunityProjectFundingGroupTypes() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:58: 错误: 找不到符号
    private Date deadline;
            ^
  符号:   类 Date
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:59: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:19: 错误: 找不到符号
            totalBudget += project.getBudgetAmount();
                                  ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingGroupTypes = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingGroupTypes = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample10\src\FJC.java:32: 错误: 找不到符号
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
                                                                  ^
  符号:   方法 getFundingGroup()
  位置: 类 CommunityProject
9 个错误
=== END COMPILE LOG ===*/
