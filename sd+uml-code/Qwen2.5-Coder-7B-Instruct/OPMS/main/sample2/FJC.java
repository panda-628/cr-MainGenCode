import java.util.*;

/**
 * Represents a company consisting of multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructor to initialize the company with an empty list of departments.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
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
     * @return The total number of employees.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMap(project -> ((ProductionProject) project).getWorkingEmployees().stream())
                .mapToInt(Employee::getNumber)
                .sum();
    }

    /**
     * Getter for the list of departments.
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
     * Constructor to initialize the department with an empty list of employees and projects.
     */
    public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Getter for the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Setter for the department ID.
     * @param id The department ID to set.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Getter for the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Setter for the department email.
     * @param email The department email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter for the list of employees.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Getter for the list of projects.
     * @return The list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0);
    }

    /**
     * Retrieves the funding group type of all community projects within the department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }
}

/**
 * Represents an employee with details such as type, name, email, ID, and number.
 */
 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Constructor to initialize the employee with the specified details.
     * @param type The type of employee (TEMPORARY or PERMANENT).
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param id The ID of the employee.
     * @param number The number of the employee.
     */
    public Employee(EmployeeType type, String name, String email, String id, String number) {
        this.type = type;
        this.name = name;
        this.email = email;
        this.ID = id;
        this.number = number;
    }

    /**
     * Getter for the employee type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Setter for the employee type.
     * @param type The employee type to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Getter for the employee name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the employee name.
     * @param name The employee name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the employee email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Setter for the employee email.
     * @param email The employee email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter for the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Setter for the employee ID.
     * @param id The employee ID to set.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Getter for the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Setter for the employee number.
     * @param number The employee number to set.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Represents a project with details such as title, description, budget, and deadline.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees;

    /**
     * Constructor to initialize the project with an empty list of working employees.
     */
    public Project() {
        this.workingEmployees = new ArrayList<>();
    }

    /**
     * Getter for the project title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Setter for the project title.
     * @param title The project title to set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for the project description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Setter for the project description.
     * @param description The project description to set.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for the project budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Setter for the project budget.
     * @param budget The project budget to set.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Getter for the project deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Setter for the project deadline.
     * @param deadline The project deadline to set.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Getter for the list of working employees.
     * @return The list of working employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Getter for the production project site code.
     * @return The production project site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Setter for the production project site code.
     * @param siteCode The production project site code to set.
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
     * Getter for the funding group.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Setter for the funding group.
     * @param fundingGroup The funding group to set.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group with a name and type.
 */
 class FundingGroup {
    private String name;
    private FundingGroupType type;

    /**
     * Constructor to initialize the funding group with the specified details.
     * @param name The name of the funding group.
     * @param type The type of the funding group (PRIVATE, GOVERNMENT, or MIXED).
     */
    public FundingGroup(String name, FundingGroupType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Getter for the funding group name.
     * @return The funding group name.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the funding group name.
     * @param name The funding group name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the funding group type.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Setter for the funding group type.
     * @param type The funding group type to set.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing the type of employee (temporary or permanent).
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

/**
 * Enum representing the type of funding group (private, government, or mixed).
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-06-28 21:00:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample2\src\FJC.java:44: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Employee::getNumber)
                          ^
    String无法转换为int
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample2\src\FJC.java:160: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Department
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
