import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Enum representing the type of a funding group.
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Represents a funding group with a specific type.
 */
class FundingGroup {
    private FundingGroupType type;

    /**
     * Constructs a FundingGroup with the specified type.
     * @param type The type of the funding group.
     */
public FundingGroup() {
    }
    public FundingGroup(FundingGroupType type) {
        this.type = type;
    }

    /**
     * Gets the type of the funding group.
     * @return The type of the funding group.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the type of the funding group.
     * @param type The new type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Abstract class representing a project with common attributes.
 */
abstract class Project {
    protected String title;
    protected String description;
    protected double budget;
    protected Date deadline;
    protected List<Employee> employees;

    /**
     * Constructs a Project with the given attributes.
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
     * Gets the title of the project.
     * @return The title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the project.
     * @param title The new title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the project.
     * @return The description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the project.
     * @param description The new description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the budget of the project.
     * @return The budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the budget of the project.
     * @param budget The new budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Gets the deadline of the project.
     * @return The deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the deadline of the project.
     * @param deadline The new deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Gets the list of employees working on this project.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees working on this project.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Adds an employee to this project.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }
}

/**
 * Represents a production project, which is a type of project with a site code.
 */
class ProductionProject extends Project {
    private String siteCode;

    /**
     * Constructs a ProductionProject with the given attributes.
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

    /**
     * Gets the site code of the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the site code of the production project.
     * @param siteCode The new site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents an education project, which is a type of project with a funding group.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Constructs an EducationProject with the given attributes.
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

    /**
     * Gets the funding group of the education project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group of the education project.
     * @param fundingGroup The new funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project, which is a type of project with a funding group.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Constructs a CommunityProject with the given attributes.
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

    /**
     * Gets the funding group of the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group of the community project.
     * @param fundingGroup The new funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a research project, which is a type of project.
 */
class ResearchProject extends Project {
    /**
     * Constructs a ResearchProject with the given attributes.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget of the project.
     * @param deadline The deadline of the project.
     */
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }
}

/**
 * Represents an employee with basic attributes.
 */
class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;

    /**
     * Constructs an Employee with the given attributes.
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param employeeId The ID of the employee.
     * @param employeeNumber The employee number.
     */
public Employee() {
    }
    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
    }

    /**
     * Gets the name of the employee.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email of the employee.
     * @return The email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the employee.
     * @param email The new email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the employee ID.
     * @return The employee ID.
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID.
     * @param employeeId The new employee ID.
     */
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Gets the employee number.
     * @return The employee number.
     */
    public String getEmployeeNumber() {
        return employeeNumber;
    }

    /**
     * Sets the employee number.
     * @param employeeNumber The new employee number.
     */
    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }
}

/**
 * Represents a department with projects and employees.
 */
class Department {
    private String id;
    private String email;
    private List<Project> projects;
    private List<Employee> employees;

    /**
     * Constructs a Department with the given ID and email.
     * @param id The ID of the department.
     * @param email The email of the department.
     */
public Department() {
        this.projects = new ArrayList<>();
        this.employees = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.projects = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Gets the ID of the department.
     * @return The ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the department.
     * @param id The new ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the email of the department.
     * @return The email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the department.
     * @param email The new email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the list of projects in the department.
     * @return The list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Sets the list of projects in the department.
     * @param projects The new list of projects.
     */
    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    /**
     * Gets the list of employees in the department.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees in the department.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        this.projects.add(project);
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget.
     */
    public double averageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total / projects.size();
    }

    /**
     * Retrieves the funding group type of all community projects in this department.
     * @return A list of FundingGroupType for each community project.
     */
    public List<FundingGroupType> getCommunityProjectFundingGroupTypes() {
        List<FundingGroupType> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject cp = (CommunityProject) project;
                fundingTypes.add(cp.getFundingGroup().getType());
            }
        }
        return fundingTypes;
    }
}

/**
 * Represents a company with multiple departments.
 */
class Company {
    private List<Department> departments;

    /**
     * Constructs a Company with an empty list of departments.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Gets the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Sets the list of departments in the company.
     * @param departments The new list of departments.
     */
    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget.
     */
    public double totalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    /**
     * Counts the number of unique employees working on production projects across all departments in the company.
     * @return The number of employees.
     */
    public int countProductionProjectEmployees() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    for (Employee emp : project.getEmployees()) {
                        employees.add(emp);
                    }
                }
            }
        }
        return employees.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:27:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
