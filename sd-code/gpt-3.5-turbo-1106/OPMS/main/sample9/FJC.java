/**
 * Department class represents a department in the company.
 */
 class Department {
    private int departmentId;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getter and setter methods for private properties

    /**
     * Calculate the average budget amount of all projects in a given department.
     * @return The average budget amount of all projects in the department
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
     * @return List of funding group types of community projects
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
 * Employee class represents an employee in the company.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;

    // Getter and setter methods for private properties
public Employee() {
    }
}

/**
 * Project class represents a project in the company.
 */
 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private Date deadline;

    // Getter and setter methods for private properties
public Project() {
    }
}

/**
 * ProductionProject class represents a production project in the company.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getter and setter methods for private properties
public ProductionProject() {
    }
}

/**
 * CommunityProject class represents a community project in the company.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and setter methods for private properties
public CommunityProject() {
    }
}

/**
 * EducationProject class represents an education project in the company.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and setter methods for private properties
public EducationProject() {
    }
}

/**
 * FundingGroup class represents a funding group for projects.
 */
 class FundingGroup {
    private String type;

    // Getter and setter methods for private properties
public FundingGroup() {
    }
}

/**
 * Company class represents the company containing multiple departments.
 */
 class Company {
    private List<Department> departments;

    // Getter and setter methods for private properties

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of a company.
     * @return Total budget of all projects in the company
     */
public Company() {
    }
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                totalBudget += project.getBudgetAmount();
            }
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects across all departments in a company.
     * @return The total number of employees working on production projects
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += department.getEmployees().size();
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:8: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:28: 错误: 找不到符号
    public List<String> getCommunityProjectFundingGroupTypes() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:58: 错误: 找不到符号
    private Date deadline;
            ^
  符号:   类 Date
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:103: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:19: 错误: 找不到符号
            totalBudget += project.getBudgetAmount();
                                  ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingGroupTypes = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingGroupTypes = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:32: 错误: 找不到符号
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
                                                                  ^
  符号:   方法 getFundingGroup()
  位置: 类 CommunityProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:114: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:115: 错误: 找不到符号
                totalBudget += project.getBudgetAmount();
                                      ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:128: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample9\src\FJC.java:130: 错误: 找不到符号
                    count += department.getEmployees().size();
                                       ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
13 个错误
=== END COMPILE LOG ===*/
