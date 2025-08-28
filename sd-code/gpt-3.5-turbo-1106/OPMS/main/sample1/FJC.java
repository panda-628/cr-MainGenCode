/**
 * Department class represents a department in a company.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getter and setter methods for all private properties

    /**
     * Calculate the average budget amount of all projects in a given department.
     * @return The average budget amount of all projects in the department.
     */
public Department() {
    }
    public double calculateAverageBudget() {
        double totalBudget = 0.0;
        for (Project project : projects) {
            totalBudget += project.getBudgetAmount();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects within a given department.
     * @return The funding group type of all community projects in the department.
     */
    public List<String> getCommunityProjectFundingTypes() {
        List<String> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingTypes;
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
    private List<Project> projects;

    // Getter and setter methods for all private properties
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

    // Getter and setter methods for all private properties
public Project() {
    }
}

/**
 * ProductionProject class represents a production project in a department.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getter and setter methods for all private properties
public ProductionProject() {
    }
}

/**
 * ResearchProject class represents a research project in a department.
 */
 class ResearchProject extends Project {
    // No additional properties or methods needed
public ResearchProject() {
    }
}

/**
 * EducationProject class represents an education project in a department.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and setter methods for all private properties
public EducationProject() {
    }
}

/**
 * CommunityProject class represents a community project in a department.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and setter methods for all private properties
public CommunityProject() {
    }
}

/**
 * FundingGroup class represents a funding group for education and community projects.
 */
 class FundingGroup {
    private String type;

    // Getter and setter methods for all private properties
public FundingGroup() {
    }
}

/**
 * Company class represents a company that consists of multiple departments.
 */
 class Company {
    private List<Department> departments;

    // Getter and setter methods for all private properties

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of a company.
     * @return The total budget of all projects in the company.
     */
public Company() {
    }
    public double calculateTotalBudget() {
        double totalBudget = 0.0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                totalBudget += project.getBudgetAmount();
            }
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects across all departments in a company.
     * @return The number of employees working on production projects in the company.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                for (Project project : department.getProjects()) {
                    if (project instanceof ProductionProject && project.getEmployees().contains(employee)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:8: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:28: 错误: 找不到符号
    public List<String> getCommunityProjectFundingTypes() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:59: 错误: 找不到符号
    private Date deadline;
            ^
  符号:   类 Date
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:47: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:111: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:19: 错误: 找不到符号
            totalBudget += project.getBudgetAmount();
                                  ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingTypes = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:29: 错误: 找不到符号
        List<String> fundingTypes = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:32: 错误: 找不到符号
                fundingTypes.add(((CommunityProject) project).getFundingGroup().getType());
                                                             ^
  符号:   方法 getFundingGroup()
  位置: 类 CommunityProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:122: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:123: 错误: 找不到符号
                totalBudget += project.getBudgetAmount();
                                      ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:136: 错误: 找不到符号
            for (Employee employee : department.getEmployees()) {
                                               ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:137: 错误: 找不到符号
                for (Project project : department.getProjects()) {
                                                 ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample1\src\FJC.java:138: 错误: 找不到符号
                    if (project instanceof ProductionProject && project.getEmployees().contains(employee)) {
                                                                       ^
  符号:   方法 getEmployees()
  位置: 类型为Project的变量 project
15 个错误
=== END COMPILE LOG ===*/
