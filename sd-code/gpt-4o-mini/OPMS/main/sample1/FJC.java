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
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the number of employees working on production projects across all departments.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesOnProductionProjects();
        }
        return count;
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
        department.setCompany(this); // Maintain back-reference
    }

    /**
     * Removes a department from the company.
     * @param department The department to be removed.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
        department.setCompany(null); // Clear back-reference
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
    private Company company;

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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Calculates the total budget of all projects in this department.
     * @return The total budget amount of all projects in this department.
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
     * @return The average budget amount of all projects, or 0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0;
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Counts the number of employees working on production projects in this department.
     * @return The count of employees working on production projects.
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
     * Retrieves the funding group types of all community projects within this department.
     * @return A list of funding group types of community projects.
     */
    public List<FundingGroup> getCommunityProjectFundingGroups() {
        List<FundingGroup> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroup());
            }
        }
        return fundingGroups;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(this); // Maintain back-reference
    }

    /**
     * Removes an employee from the department.
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null); // Clear back-reference
    }

    /**
     * Adds a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.setDepartment(this); // Maintain back-reference
    }

    /**
     * Removes a project from the department.
     * @param project The project to be removed.
     */
    public void removeProject(Project project) {
        projects.remove(project);
        project.setDepartment(null); // Clear back-reference
    }
}

/**
 * Represents a generic employee.
 */
class Employee {
    private String name;
    private String email;
    private String employeeID;
    private String employeeNumber;
    private Department department;

public Employee() {
    }
    public Employee(String name, String email, String employeeID, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeID = employeeID;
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

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a generic project.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private Department department;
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.getDepartment().removeEmployee(employee); // Ensure employee is removed from old department
        employee.setDepartment(this.department); // Set new department
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null); // Clear back-reference to department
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

    public void setSiteCode(String siteCode) {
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

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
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

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents the types of funding groups.
 */
enum FundingGroup {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-06-30 08:39:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
