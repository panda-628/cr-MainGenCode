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
     * @return The total budget amount of all projects.
     */
    public double totalBudgetOfAllProjects() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.totalBudgetOfProjects();
        }
        return totalBudget;
    }

    /**
     * Counts the total number of employees working on production projects in the company.
     * @return The total number of employees working on production projects.
     */
    public int numberOfEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.numberOfEmployeesOnProductionProjects();
        }
        return count;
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
     * Calculates the average budget of all projects in this department.
     * @return The average budget amount of all projects.
     */
    public double averageBudgetOfProjects() {
        if (projects.isEmpty()) return 0;
        double total = totalBudgetOfProjects();
        return total / projects.size();
    }

    /**
     * Calculates the total budget of all projects in this department.
     * @return The total budget amount of all projects.
     */
    public double totalBudgetOfProjects() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the number of employees working on production projects in this department.
     * @return The total number of employees working on production projects.
     */
    public int numberOfEmployeesOnProductionProjects() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getAssignedEmployees().size();
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects within this department.
     * @return A list of funding group types of community projects.
     */
    public List<String> fundingGroupTypeOfCommunityProjects() {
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
 * Represents an employee in the company.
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

/**
 * Represents a project in the company.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private List<Employee> assignedEmployees;

public Project() {
        this.assignedEmployees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, String deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.assignedEmployees = new ArrayList<>();
    }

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

    public List<Employee> getAssignedEmployees() {
        return assignedEmployees;
    }

    public void assignEmployee(Employee employee) {
        this.assignedEmployees.add(employee);
    }

    public void unassignEmployee(Employee employee) {
        this.assignedEmployees.remove(employee);
    }
}

/**
 * Represents a production project in the company.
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

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a community project in the company.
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

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group for projects.
 */
class FundingGroup {
    private String type; // types can be "private", "government", "mixed"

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

/**
 * Represents an education project in the company.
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

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:49:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
