import java.util.ArrayList;
import java.util.List;

 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getter and setter for id, email, employees, and projects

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
     * @return List of funding group types of all community projects in the department.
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

 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;

    // Getter and setter for name, email, employeeId, and employeeNumber
public Employee() {
    }
}

 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline;

    // Getter and setter for title, description, budgetAmount, and deadline
public Project() {
    }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and setter for fundingGroup
public CommunityProject() {
    }
}

 class ProductionProject extends Project {
    private String siteCode;

    // Getter and setter for siteCode
public ProductionProject() {
    }
}

 class FundingGroup {
    private String type;

    // Getter and setter for type
public FundingGroup() {
    }
}

 class Company {
    private List<Department> departments;

    // Getter and setter for departments

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of a company.
     * @return The total budget of all projects in the company.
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
     * @return The total number of employees working on production projects in the company.
     */
    public int countEmployeesOnProductionProjects() {
        int totalEmployees = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                for (Project project : department.getProjects()) {
                    if (project instanceof ProductionProject && project.getEmployees().contains(employee)) {
                        totalEmployees++;
                    }
                }
            }
        }
        return totalEmployees;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:19: 错误: 找不到符号
            totalBudget += project.getBudgetAmount();
                                  ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:32: 错误: 找不到符号
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
                                                                  ^
  符号:   方法 getFundingGroup()
  位置: 类 CommunityProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:87: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:88: 错误: 找不到符号
                totalBudget += project.getBudgetAmount();
                                      ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:101: 错误: 找不到符号
            for (Employee employee : department.getEmployees()) {
                                               ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:102: 错误: 找不到符号
                for (Project project : department.getProjects()) {
                                                 ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample6\src\FJC.java:103: 错误: 找不到符号
                    if (project instanceof ProductionProject && project.getEmployees().contains(employee)) {
                                                                       ^
  符号:   方法 getEmployees()
  位置: 类型为Project的变量 project
7 个错误
=== END COMPILE LOG ===*/
