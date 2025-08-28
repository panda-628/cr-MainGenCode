import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a company with departments and projects.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructs a company with an empty list of departments.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Calculates the average budget of all projects in a department.
     * @param departmentId The ID of the department.
     * @return The average budget.
     */
    public double calculateAverageBudget(int departmentId) {
        Department department = departments.stream()
                .filter(dept -> dept.getId() == departmentId)
                .findFirst()
                .orElse(null);
        if (department == null) {
            return 0;
        }
        return department.getProjects().stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0);
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The total number of employees.
     */
    public int countProductionProjectEmployees() {
        return departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee.getProjects().stream()
                        .anyMatch(project -> project instanceof ProductionProject))
                .mapToInt(Employee::getEmployeeNumber)
                .sum();
    }

    /**
     * Retrieves the funding group type of all community projects within a department.
     * @param departmentId The ID of the department.
     * @return A list of funding group types.
     */
    public List<String> getCommunityProjectFundingGroups(int departmentId) {
        Department department = departments.stream()
                .filter(dept -> dept.getId() == departmentId)
                .findFirst()
                .orElse(null);
        if (department == null) {
            return new ArrayList<>();
        }
        return department.getProjects().stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup())
                .collect(Collectors.toList());
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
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

    /**
     * Constructs a department with an ID, email, empty lists of employees and projects.
     * @param id The ID of the department.
     * @param email The email of the department.
     */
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

    /**
     * Adds an employee to the department and sets the department for the employee.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(this);
    }

    /**
     * Adds a project to the department and sets the department for the project.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.setDepartment(this);
    }

    // Getters and setters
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
}

/**
 * Represents an employee within a department.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private int employeeNumber;
    private Department department;
    private List<Project> projects;

    /**
     * Constructs an employee with a name, email, employee ID, employee number, and an empty list of projects.
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param employeeId The employee ID.
     * @param employeeNumber The employee number.
     */
public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, int employeeId, int employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.projects = new ArrayList<>();
    }

    /**
     * Adds a project to the employee and sets the employee for the project.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.addEmployee(this);
    }

    // Getters and setters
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

/**
 * Represents a project within a department.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private Department department;

    /**
     * Constructs a project with a title, description, budget, and deadline, and no department.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     */
public Project() {
    }
    protected Project(String title, String description, double budget, String deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to be added.
     */
    public abstract void addEmployee(Employee employee);

    // Getters and setters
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a production project within a department.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Constructs a production project with a title, description, budget, deadline, and site code.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param siteCode The site code of the production project.
     */
public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to production project
    }

    // Getters and setters
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents an education project within a department.
 */
 class EducationProject extends Project {
    private String fundingGroup;

    /**
     * Constructs an education project with a title, description, budget, deadline, and funding group.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param fundingGroup The funding group of the education project.
     */
public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to education project
    }

    // Getters and setters
    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project within a department.
 */
 class CommunityProject extends Project {
    private String fundingGroup;

    /**
     * Constructs a community project with a title, description, budget, deadline, and funding group.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param fundingGroup The funding group of the community project.
     */
public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    @Override
    public void addEmployee(Employee employee) {
        // Logic to add employee to community project
    }

    // Getters and setters
    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:260: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:86: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
