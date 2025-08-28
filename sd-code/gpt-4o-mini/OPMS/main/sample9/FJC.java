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

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget amount of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Count the number of employees working on production projects across all departments.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesOnProductionProjects();
        }
        return count;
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

    public String getEmail() {
        return email;
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget amount of all projects, or 0 if no projects exist.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        double totalBudget = calculateTotalBudget();
        return totalBudget / projects.size();
    }

    /**
     * Calculate the total budget of all projects in this department.
     * @return The total budget amount of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
    }

    /**
     * Count the number of employees working on production projects in this department.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getEmployees().size();
            }
        }
        return count;
    }

    /**
     * Retrieve the funding group type of all community projects within this department.
     * @return A list of funding group types for community projects.
     */
    public List<String> getFundingGroupTypesForCommunityProjects() {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }
}

/**
 * Represents an employee in a department.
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

    public String getEmail() {
        return email;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }
}

/**
 * Represents a project that can be of various types.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, String deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public double getBudget() {
        return budget;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDeadline() {
        return deadline;
    }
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

    public String getSiteCode() {
        return siteCode;
    }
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
}

/**
 * Represents a funding group.
 */
abstract class FundingGroup {
    protected String type;

public FundingGroup() {
    }
    public String getType() {
        return type;
    }
}

/**
 * Represents a private funding group.
 */
class PrivateFundingGroup extends FundingGroup {
    public PrivateFundingGroup() {
        this.type = "Private";
    }
}

/**
 * Represents a government funding group.
 */
class GovernmentFundingGroup extends FundingGroup {
    public GovernmentFundingGroup() {
        this.type = "Government";
    }
}

/**
 * Represents a mixed funding group.
 */
class MixedFundingGroup extends FundingGroup {
    public MixedFundingGroup() {
        this.type = "Mixed";
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:45:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
