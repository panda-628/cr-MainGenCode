import java.util.ArrayList;
import java.util.List;

 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    // Getter and Setter methods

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
     * @return A list of funding group types of all community projects in the department.
     */
    public List<String> getCommunityProjectFundingGroupTypes() {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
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

    // Getter and Setter methods
public Employee() {
    }
}

 class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline;

    // Getter and Setter methods
public Project() {
    }
}

 class ProductionProject extends Project {
    private String siteCode;

    // Getter and Setter methods
public ProductionProject() {
    }
}

 class ResearchProject extends Project {
    // No additional fields
public ResearchProject() {
    }
}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and Setter methods
public EducationProject() {
    }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getter and Setter methods
public CommunityProject() {
    }
}

 class FundingGroup {
    private String type;

    // Getter and Setter methods
public FundingGroup() {
    }
}

 class Company {
    private List<Department> departments;

    // Getter and Setter methods

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of the company.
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
     * Count the total number of employees working on production projects across all departments in the company.
     * @return The total number of employees working on production projects in the company.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                for (Project project : department.getProjects()) {
                    if (project instanceof ProductionProject) {
                        if (project.getEmployees().contains(employee)) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:27:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:19: 错误: 找不到符号
            totalBudget += project.getBudgetAmount();
                                  ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:33: 错误: 找不到符号
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
                                                      ^
  符号:   方法 getFundingGroup()
  位置: 类型为CommunityProject的变量 communityProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:98: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:99: 错误: 找不到符号
                totalBudget += project.getBudgetAmount();
                                      ^
  符号:   方法 getBudgetAmount()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:112: 错误: 找不到符号
            for (Employee employee : department.getEmployees()) {
                                               ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:113: 错误: 找不到符号
                for (Project project : department.getProjects()) {
                                                 ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OPMS_sample8\src\FJC.java:115: 错误: 找不到符号
                        if (project.getEmployees().contains(employee)) {
                                   ^
  符号:   方法 getEmployees()
  位置: 类型为Project的变量 project
7 个错误
=== END COMPILE LOG ===*/
