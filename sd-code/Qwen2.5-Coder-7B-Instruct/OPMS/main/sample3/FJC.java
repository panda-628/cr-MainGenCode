import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Creates a new company with an empty list of departments.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @throws IllegalArgumentException If the department is null.
     */
    public void addDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        this.departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget of all projects.
     */
    public double totalBudgetOfAllProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Calculates the average budget of all projects in a given department.
     * @param department The department to calculate the average budget for.
     * @return The average budget of all projects in the department.
     * @throws IllegalArgumentException If the department is null or not found.
     */
    public double averageBudgetOfAllProjects(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        boolean found = departments.contains(department);
        if (!found) {
            throw new IllegalArgumentException("Department not found");
        }
        List<Project> projects = department.getProjects();
        if (projects.isEmpty()) {
            return 0;
        }
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0);
    }

    /**
     * Counts the total number of employees working on production projects in the company.
     * @return The total number of employees working on production projects.
     */
    public int numberOfEmployeesWorkingOnProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee.getProjects().stream()
                        .anyMatch(project -> project instanceof ProductionProject))
                .mapToInt(Employee::getId).sum();
    }

    /**
     * Retrieves the funding group type of all community projects in a given department.
     * @param department The department to retrieve the funding group types for.
     * @return A list of funding group types for all community projects in the department.
     * @throws IllegalArgumentException If the department is null or not found.
     */
    public List<String> fundingGroupTypeOfAllCommunityProjects(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        boolean found = departments.contains(department);
        if (!found) {
            throw new IllegalArgumentException("Department not found");
        }
        return department.getProjects().stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }

    // Getters and setters for departments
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
     * Creates a new department with empty lists of employees and projects.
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
     * Adds an employee to the department.
     * @param employee The employee to add.
     * @throws IllegalArgumentException If the employee is null.
     */
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        this.employees.add(employee);
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     * @throws IllegalArgumentException If the project is null.
     */
    public void addProject(Project project) {
        if (project == null) {
            throw new IllegalArgumentException("Project cannot be null");
        }
        this.projects.add(project);
    }

    // Getters and setters for id, email, employees, and projects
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
 * Represents an employee working on projects.
 */
 class Employee {
    private int id;
    private String name;
    private String email;
    private String employeeNumber;
    private List<Project> projects;

    /**
     * Creates a new employee with an empty list of projects.
     * @param id The ID of the employee.
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param employeeNumber The employee number of the employee.
     */
public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(int id, String name, String email, String employeeNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.employeeNumber = employeeNumber;
        this.projects = new ArrayList<>();
    }

    /**
     * Adds a project to the employee's list of projects.
     * @param project The project to add.
     * @throws IllegalArgumentException If the project is null.
     */
    public void addProject(Project project) {
        if (project == null) {
            throw new IllegalArgumentException("Project cannot be null");
        }
        this.projects.add(project);
    }

    // Getters and setters for id, name, email, employee number, and projects
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

/**
 * Represents a project with a title, description, budget, and deadline.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> employees;

    /**
     * Creates a new project with an empty list of employees.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     */
public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the project's list of employees.
     * @param employee The employee to add.
     * @throws IllegalArgumentException If the employee is null.
     */
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        this.employees.add(employee);
    }

    // Getters and setters for title, description, budget, deadline, and employees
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Creates a new production project.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param siteCode The site code of the production project.
     */
public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    // Getters and setters for site code
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
 class ResearchProject extends Project {
    // No additional fields or methods
public ResearchProject() {
    }
}

/**
 * Represents an education project associated with a funding group.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Creates a new education project.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param fundingGroup The funding group of the education project.
     */
public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getters and setters for funding group
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project associated with a funding group.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Creates a new community project.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     * @param fundingGroup The funding group of the community project.
     */
public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getters and setters for funding group
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group with a type.
 */
 class FundingGroup {
    private String type;

    /**
     * Creates a new funding group.
     * @param type The type of the funding group.
     */
public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    // Getter and setter for type
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample3\src\FJC.java:267: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample3\src\FJC.java:375: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
 class ResearchProject extends Project {
 ^
  需要: String,String,double,Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
public ResearchProject() {
}
