import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a company which consists of multiple departments.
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
     * Calculate the total budget of all projects in the company.
     * @return The total budget amount across all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects in the company.
     * @return The total number of employees assigned to production projects.
     */
    public int countProductionProjectEmployees() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesOnProductionProjects();
        }
        return count;
    }
}

/**
 * Represents a department in the company.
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
     * Calculate the average budget of all projects in this department.
     * @return The average budget amount of the projects.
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
     * Count the number of employees working on production projects.
     * @return The count of employees on production projects.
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
     * Retrieve the funding group types of all community projects within this department.
     * @return A list of funding group types for community projects.
     */
    public List<String> getCommunityProjectFundingGroups() {
        List<String> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingGroups;
    }
}

/**
 * Abstract class representing an employee.
 */
abstract class Employee {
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

    // Getters and setters omitted for brevity
}

/**
 * Represents a temporary employee.
 */
class TemporaryEmployee extends Employee {
public TemporaryEmployee() {
    }
    public TemporaryEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}

/**
 * Represents a permanent employee.
 */
class PermanentEmployee extends Employee {
public PermanentEmployee() {
    }
    public PermanentEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}

/**
 * Abstract class representing a project.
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

    public double getBudget() {
        return budget;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    // Getters and setters omitted for brevity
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
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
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

    public void setType(String type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:46:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
