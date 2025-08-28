import java.util.Date;
import java.util.List;

 class Company {
    private List<Department> departments;

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in a company.
     * @return Total budget of all projects in the company.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0.0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                totalBudget += project.getBudget();
            }
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects across all departments in a company.
     * @return Total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getWorkingEmployees().size();
                }
            }
        }
        return count;
    }
}

 class Department {
    private String ID;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculate the average budget amount of all projects in the department.
     * @return Average budget of all projects in the department.
     */
    public double calculateAverageBudget() {
        double totalBudget = 0.0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return List of funding group types of all community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }
}

 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

 class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

 class ResearchProject extends Project {}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:22:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:159: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:100: 错误: 找不到符号
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
                ^
  符号:   类 FundingGroupType
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:112: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:118: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:122: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:247: 错误: 找不到符号
    private FundingGroupType type;
            ^
  符号:   类 FundingGroupType
  位置: 类 FundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:257: 错误: 找不到符号
    public FundingGroupType getType() {
           ^
  符号:   类 FundingGroupType
  位置: 类 FundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:261: 错误: 找不到符号
    public void setType(FundingGroupType type) {
                        ^
  符号:   类 FundingGroupType
  位置: 类 FundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:101: 错误: 找不到符号
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
             ^
  符号:   类 FundingGroupType
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OPMS_sample2\src\FJC.java:101: 错误: 找不到符号
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
                                                       ^
  符号:   类 ArrayList
  位置: 类 Department
10 个错误
=== END COMPILE LOG ===*/
