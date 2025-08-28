import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an employee with details like name, email, employee ID, and employee number.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;
    private EmployeeType type;

    /**
     * Constructor to initialize an employee.
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param employeeId The employee ID.
     * @param employeeNumber The employee number.
     * @param type The type of employee (Temporary or Permanent).
     */
public Employee() {
    }
    public Employee(String name, String email, int employeeId, int employeeNumber, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.type = type;
    }

    // Getters and Setters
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

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Represents a project with details like title, description, budget, deadline, and type.
 */
 class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private ProjectType type;
    private List<Employee> employees = new ArrayList<>();
    private FundingGroup fundingGroup;

    /**
     * Constructor to initialize a project.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget amount of the project.
     * @param deadline The deadline of the project.
     * @param type The type of the project (Production, Research, Education, Community).
     */
public Project() {
    }
    public Project(String title, String description, double budget, Date deadline, ProjectType type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
    }

    // Getters and Setters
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

    public ProjectType getType() {
        return type;
    }

    public void setType(ProjectType type) {
        this.type = type;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Represents a department with details like ID, email, and projects.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Constructor to initialize a department.
     * @param id The ID of the department.
     * @param email The email of the department.
     */
public Department() {
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
    }

    // Getters and Setters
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public void removeProject(Project project) {
        projects.remove(project);
    }
}

/**
 * Represents a company with details like departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    // Getters and Setters
public Company() {
    }
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget of all projects.
     */
    public double totalBudgetOfAllProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Calculate the average budget of all projects in a department.
     * @param departmentId The ID of the department.
     * @return The average budget of all projects in the department.
     * @throws IllegalArgumentException If the department ID is invalid.
     */
    public double averageBudgetOfAllProjectsInDepartment(int departmentId) {
        Department department = departments.stream()
                .filter(d -> d.getId() == departmentId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid department ID"));
        return department.getProjects().stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Count the number of employees working on production projects in the company.
     * @return The number of employees working on production projects.
     */
    public int numberOfEmployeesWorkingOnProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project.getType() == ProjectType.PRODUCTION)
                .flatMap(project -> project.getEmployees().stream())
                .distinct()
                .count();
    }

    /**
     * Retrieve the funding group type of all community projects in a department.
     * @param departmentId The ID of the department.
     * @return The set of funding group types of community projects.
     * @throws IllegalArgumentException If the department ID is invalid.
     */
    public Set<FundingGroupType> fundingGroupTypeOfAllCommunityProjectsInDepartment(int departmentId) {
        Department department = departments.stream()
                .filter(d -> d.getId() == departmentId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid department ID"));
        return department.getProjects().stream()
                .filter(project -> project.getType() == ProjectType.COMMUNITY)
                .map(Project::getFundingGroup)
                .map(FundingGroup::getType)
                .collect(Collectors.toSet());
    }
}

/**
 * Represents a funding group with details like type.
 */
 class FundingGroup {
    private FundingGroupType type;

    /**
     * Constructor to initialize a funding group.
     * @param type The type of the funding group (Private, Government, Mixed).
     */
public FundingGroup() {
    }
    public FundingGroup(FundingGroupType type) {
        this.type = type;
    }

    // Getter and Setter
    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing the types of employees.
 */
enum EmployeeType {
    TEMPORARY, PERMANENT
}

/**
 * Enum representing the types of projects.
 */
enum ProjectType {
    PRODUCTION, RESEARCH, EDUCATION, COMMUNITY
}

/**
 * Enum representing the types of funding groups.
 */
enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}
/*=== COMPILE LOG ===
2025-06-29 22:47:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample9\src\FJC.java:296: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
1 个错误
=== END COMPILE LOG ===*/
