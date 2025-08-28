import java.util.ArrayList;
import java.util.List;

// Base Company class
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
     * @return The total budget amount of all projects across all departments.
     */
    public double totalBudget() {
        double total = 0;
        for (Department dept : departments) {
            total += dept.totalBudget();
        }
        return total;
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The count of employees on production projects.
     */
    public int countProductionProjectEmployees() {
        int count = 0;
        for (Department dept : departments) {
            count += dept.countEmployeesOnProductionProjects();
        }
        return count;
    }
}

// Department class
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
     * @return The average budget amount of all projects.
     */
    public double averageBudget() {
        if (projects.isEmpty()) return 0;
        double total = totalBudget();
        return total / projects.size();
    }

    /**
     * Calculate the total budget of all projects in this department.
     * @return The total budget amount for this department.
     */
    public double totalBudget() {
        double total = 0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total;
    }

    /**
     * Count the number of employees working on production projects in this department.
     * @return The count of employees on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getEmployeeCount();
            }
        }
        return count;
    }

    /**
     * Retrieve the funding group type of all community projects.
     * @return A list of funding group types for community projects.
     */
    public List<String> fundingGroupTypesForCommunityProjects() {
        List<String> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroupType());
            }
        }
        return fundingGroups;
    }
}

// Abstract Employee class
abstract class Employee {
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

    // Getters and setters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getEmployeeId() { return employeeId; }
    public int getEmployeeNumber() { return employeeNumber; }
}

// Implementation of Projects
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

    public double getBudget() { return budget; }
    
    public int getEmployeeCount() {
        // Placeholder for the actual count of employees working on this project
        return 0; // To be implemented based on actual employee assignment logic
    }
}

// Specific Project Types
class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() { return siteCode; }
}

class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, String deadline) {
        super(title, description, budget, deadline);
    }
}

class EducationProject extends Project {
    private String fundingGroupType;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, String fundingGroupType) {
        super(title, description, budget, deadline);
        this.fundingGroupType = fundingGroupType;
    }
}

class CommunityProject extends Project {
    private String fundingGroupType;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, String fundingGroupType) {
        super(title, description, budget, deadline);
        this.fundingGroupType = fundingGroupType;
    }

    public String getFundingGroupType() { return fundingGroupType; }
}
/*=== COMPILE LOG ===
2025-06-30 08:45:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
