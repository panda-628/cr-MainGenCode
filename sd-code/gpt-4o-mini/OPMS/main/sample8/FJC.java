import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that contains multiple departments.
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
     * @return The total budget amount of all projects across all departments.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department dept : departments) {
            totalBudget += dept.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Adds a department to the company.
     * @param department the department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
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
     * Calculates the total budget of all projects in this department.
     * @return The total budget amount of all projects in the department.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget amount of all projects in the department, or 0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Retrieves the funding group type of all community projects within this department.
     * @return A list of funding group types for community projects.
     */
    public List<String> getCommunityProjectFundingTypes() {
        List<String> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingTypes;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private String email;
    private String employeeId;
    private int employeeNumber;

public Employee() {
    }
    public Employee(String name, String email, String employeeId, int employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
    }

    // Getters and setters...
}

/**
 * Abstract class representing a project.
 */
abstract class Project {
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

    public double getBudget() {
        return budget;
    }

    // Other getters and setters...
}

/**
 * Represents a production project.
 */
class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    // Getters and setters...
}

/**
 * Represents an education project.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getters and setters...
}

/**
 * Represents a community project.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    // Getters and setters...
}

/**
 * Represents a funding group.
 */
class FundingGroup {
    private String type; // "private", "government", or "mixed"

public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    // Setter...
}
/*=== COMPILE LOG ===
2025-06-30 08:54:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
