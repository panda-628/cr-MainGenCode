import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with departments.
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
     * Calculates the total budget of all projects in the company.
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Calculates the average budget of all projects in a given department.
     * @param department Department to calculate the average budget for.
     * @return Average budget of all projects in the department.
     */
    public double calculateAverageBudget(Department department) {
        return department.getProjects().stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    /**
     * Counts the number of employees working on production projects in the department.
     * @return Number of employees working on production projects.
     */
    public long countProductionProjectEmployees() {
        return employees.stream()
                .filter(employee -> employee.getWorkingProjects().stream()
                        .anyMatch(project -> project instanceof ProductionProject))
                .count();
    }

    /**
     * Retrieves the funding group types of all community projects within the department.
     * @return List of funding group types of community projects.
     */
    public List<String> getCommunityProjectFundingGroups() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup())
                .collect(Collectors.toList());
    }
}

/**
 * Represents an employee with a type (temporary or permanent).
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private List<Project> workingProjects;

public Employee() {
        this.workingProjects = new ArrayList<>();
    }
    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.workingProjects = new ArrayList<>();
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

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public List<Project> getWorkingProjects() {
        return workingProjects;
    }

    public void setWorkingProjects(List<Project> workingProjects) {
        this.workingProjects = workingProjects;
    }

    public void addProject(Project project) {
        workingProjects.add(project);
    }
}

/**
 * Represents a project with a type.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private LocalDate deadline;

public Project() {
    }
    public Project(String title, String description, double budget, LocalDate deadline) {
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

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public abstract void addEmployee(Employee employee);
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, LocalDate deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to the project
    }
}

/**
 * Represents an education project with a funding group.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to the project
    }
}

/**
 * Represents a community project with a funding group.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to the project
    }
}

/**
 * Represents a funding group with a type.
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
/*=== COMPILE LOG ===
2025-06-29 22:47:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:183: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:187: 错误: 找不到符号
    private LocalDate deadline;
            ^
  符号:   类 LocalDate
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:189: 错误: 找不到符号
public Project() {
    }
    public Project(String title, String description, double budget, LocalDate deadline) {
                                                                    ^
  符号:   类 LocalDate
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:220: 错误: 找不到符号
    public LocalDate getDeadline() {
           ^
  符号:   类 LocalDate
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:224: 错误: 找不到符号
    public void setDeadline(LocalDate deadline) {
                            ^
  符号:   类 LocalDate
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:237: 错误: 找不到符号
    public ProductionProject(String title, String description, double budget, LocalDate deadline, String siteCode) {
                                                                              ^
  符号:   类 LocalDate
  位置: 类 ProductionProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:262: 错误: 找不到符号
    public EducationProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
                                                                             ^
  符号:   类 LocalDate
  位置: 类 EducationProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:287: 错误: 找不到符号
    public CommunityProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
                                                                             ^
  符号:   类 LocalDate
  位置: 类 CommunityProject
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample8\src\FJC.java:113: 错误: 不兼容的类型: 推论变量 T 具有不兼容的上限
                .collect(Collectors.toList());
                        ^
    等式约束条件：String
    下限：FundingGroup
  其中, T是类型变量:
    T扩展已在方法 <T>toList()中声明的Object
9 个错误
=== END COMPILE LOG ===*/
