import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructor for Company.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        if (departments.size() < 8) {
            departments.add(department);
        }
    }

    /**
     * Calculates the total budget of all projects in all departments of the company.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts the total number of employees working on production projects across all departments in the company.
     * @return The count of employees.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMap(project -> project.getWorkingEmployees().stream())
                .distinct()
                .mapToInt(Employee::getId)
                .sum();
    }

    /**
     * Gets the list of departments.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private String ID;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    /**
     * Constructor for Department.
     */
    public Department(String ID, String email) {
        this.ID = ID;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Adds a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget amount of all projects in the department.
     * @return The average budget.
     */
    public double calculateAverageBudget() {
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Gets the list of funding group types for all community projects within the department.
     * @return The list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }

    /**
     * Gets the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the department ID.
     * @param ID The department ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department email.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the list of employees.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Gets the list of projects.
     * @return The list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }
}

/**
 * Represents an employee.
 */
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Constructor for Employee.
     */
    public Employee(EmployeeType type, String name, String email, String ID, String number) {
        this.type = type;
        this.name = name;
        this.email = email;
        this.ID = ID;
        this.number = number;
    }

    /**
     * Gets the employee type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the employee type.
     * @param type The employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the employee name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee name.
     * @param name The employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the employee email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee email.
     * @param email The employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the employee ID.
     * @param ID The employee ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Gets the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the employee number.
     * @param number The employee number.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Represents a project.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees;

    /**
     * Constructor for Project.
     */
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.workingEmployees = new ArrayList<>();
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to be added.
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }

    /**
     * Gets the project title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project title.
     * @param title The project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the project description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project description.
     * @param description The project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the project budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the project budget.
     * @param budget The project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Gets the project deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the project deadline.
     * @param deadline The project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Gets the list of employees working on the project.
     * @return The list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }
}

/**
 * Represents a production project.
 */
class ProductionProject extends Project {
    private String siteCode;

    /**
     * Constructor for ProductionProject.
     */
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    /**
     * Gets the site code of the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the site code of the production project.
     * @param siteCode The site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
class ResearchProject extends Project {}

/**
 * Represents an education project.
 */
class EducationProject extends Project {}

/**
 * Represents a community project.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Constructor for CommunityProject.
     */
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    /**
     * Gets the funding group of the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group of the community project.
     * @param fundingGroup The funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group.
 */
class FundingGroup {
    private String name;
    private FundingGroupType type;

    /**
     * Constructor for FundingGroup.
     */
    public FundingGroup(String name, FundingGroupType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Gets the funding group name.
     * @return The funding group name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the funding group name.
     * @param name The funding group name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the funding group type.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the funding group type.
     * @param type The funding group type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Represents the type of funding group.
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Represents the type of employee.
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}
/*=== COMPILE LOG ===
2025-06-28 21:00:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:48: 错误: 方法引用无效
                .mapToInt(Employee::getId)
                          ^
  找不到符号
    符号:   方法 getId(T)
    位置: 类 Employee
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:405: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
class ResearchProject extends Project {}
^
  需要: String,String,double,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:410: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
class EducationProject extends Project {}
^
  需要: String,String,double,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
3 个错误
=== END COMPILE LOG ===*/
