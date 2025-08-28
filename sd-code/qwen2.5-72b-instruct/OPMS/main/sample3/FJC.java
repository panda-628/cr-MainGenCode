import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that comprises multiple departments.
 */
 class Company {
    private List<Department> departments;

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
     * Calculates the total budget of all projects across all departments.
     * @return The total budget amount.
     */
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
     * Counts the total number of employees working on production projects across all departments.
     * @return The total number of employees on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getEmployees().size();
                }
            }
        }
        return count;
    }

    // Getter and Setter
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
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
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
     * @return The average budget amount.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudgetAmount();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in the department.
     * @return A list of funding group types.
     */
    public List<String> getFundingGroupTypesForCommunityProjects() {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }

    // Getters and Setters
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
 * Abstract base class for all projects.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budgetAmount, String deadline) {
        this.title = title;
        this.description = description;
        this.budgetAmount = budgetAmount;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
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

    public double getBudgetAmount() {
        return budgetAmount;
    }

    public void setBudgetAmount(double budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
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
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budgetAmount, String deadline, String siteCode) {
        super(title, description, budgetAmount, deadline);
        this.siteCode = siteCode;
    }

    // Getter and Setter
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budgetAmount, String deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getter and Setter
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String type;

public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    // Getter and Setter
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents an employee.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;

public Employee() {
    }
    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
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
}
/*=== COMPILE LOG ===
2025-06-29 08:32:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OPMS_sample3\src\FJC.java:161: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Project() {
}
