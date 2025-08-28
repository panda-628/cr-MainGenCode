import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculate the sum of the budget amounts of all projects in all departments of a company.
     * @return Total budget of all projects.
     */
    public double totalBudgetOfAllProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Calculate the average budget amount of all projects in a given department.
     * @param department The department to calculate the average budget for.
     * @return Average budget amount of all projects in the department.
     */
    public double averageBudgetOfAllProjects(Department department) {
        if (department.getProjects().isEmpty()) {
            return 0.0;
        }
        return department.getProjects().stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Count the total number of employees working on production projects across all departments in a company.
     * @return Total number of employees working on production projects.
     */
    public int numberOfEmployeesWorkingOnProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMapToInt(project -> ((ProductionProject) project).getEmployees().stream().mapToInt(Employee::getId))
                .sum();
    }

    /**
     * Retrieve the funding group type of all community projects within a given department.
     * @param department The department to retrieve the funding group types for.
     * @return List of funding group types for all community projects.
     */
    public List<String> fundingGroupTypeOfAllCommunityProjects(Department department) {
        return department.getProjects().stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .toList();
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private String id;
    private String email;
    private List<Project> projects;

public Department() {
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.projects = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

/**
 * Represents a project with various types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;

public Project() {
    }
    public Project(String title, String description, double budget, String deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
    }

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

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;
    private List<Employee> employees;

public ProductionProject() {
        this.employees = new ArrayList<>();
    }
    public ProductionProject(String title, String description, double budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
        this.employees = new ArrayList<>();
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a research project.
 */
 class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, String deadline) {
        super(title, description, budget, deadline);
    }
}

/**
 * Represents an education project.
 */
 class EducationProject extends Project {
    private String fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private String fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group with different types.
 */
 class FundingGroup {
    private String type;

public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents an employee with different types.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;

public Employee() {
    }
    public Employee(String name, String email, int employeeId, int employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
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

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(int employeeNumber) {
        this.employeeNumber = employeeNumber;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample6\src\FJC.java:115: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample6\src\FJC.java:56: 错误: 方法引用无效
                .flatMapToInt(project -> ((ProductionProject) project).getEmployees().stream().mapToInt(Employee::getId))
                                                                                                        ^
  找不到符号
    符号:   方法 getId(T)
    位置: 类 Employee
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample6\src\FJC.java:68: 错误: 找不到符号
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                                                                              ^
  符号:   方法 getType()
  位置: 类 String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample6\src\FJC.java:69: 错误: 不兼容的类型: List<Object>无法转换为List<String>
                .toList();
                       ^
4 个错误
=== END COMPILE LOG ===*/
public Project() {
}
