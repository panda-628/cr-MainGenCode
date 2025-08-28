import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents the type of funding group for projects.
 */
enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}

/**
 * Represents the type of employee.
 */
enum EmployeeType {
    TEMPORARY, PERMANENT
}

/**
 * Represents an employee in a department.
 */
class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private EmployeeType type;
    private Department department;
    private List<Project> projects = new ArrayList<>();

public Employee() {
    }
    public Employee(String name, String email, String employeeId, String employeeNumber, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.type = type;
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

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department for this employee and updates bidirectional relationship.
     * @param department The department to assign
     */
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.removeEmployee(this);
        }
        this.department = department;
        if (department != null && !department.getEmployees().contains(this)) {
            department.addEmployee(this);
        }
    }

    public List<Project> getProjects() {
        return new ArrayList<>(projects);
    }

    /**
     * Adds a project to this employee and updates bidirectional relationship.
     * @param project The project to add
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }

    /**
     * Removes a project from this employee and updates bidirectional relationship.
     * @param project The project to remove
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.removeEmployee(this);
        }
    }
}

/**
 * Abstract class representing a project.
 */
abstract class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private LocalDate deadline;
    private Department department;
    private List<Employee> employees = new ArrayList<>();

public Project() {
    }
    public Project(String title, String description, double budgetAmount, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.budgetAmount = budgetAmount;
        this.deadline = deadline;
    }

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

    public double getBudgetAmount() {
        return budgetAmount;
    }

    public void setBudgetAmount(double budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department for this project and updates bidirectional relationship.
     * @param department The department to assign
     */
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.removeProject(this);
        }
        this.department = department;
        if (department != null && !department.getProjects().contains(this)) {
            department.addProject(this);
        }
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Adds an employee to this project and updates bidirectional relationship.
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.addProject(this);
        }
    }

    /**
     * Removes an employee from this project and updates bidirectional relationship.
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.removeProject(this);
        }
    }
}

/**
 * Represents a production project with a site code.
 */
class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budgetAmount, LocalDate deadline, String siteCode) {
        super(title, description, budgetAmount, deadline);
        this.siteCode = siteCode;
    }

    // Getter and setter
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project (no additional fields).
 */
class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budgetAmount, LocalDate deadline) {
        super(title, description, budgetAmount, deadline);
    }
}

/**
 * Represents an education project with a funding group.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getter and setter
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project with a funding group.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getter and setter
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a department in a company.
 */
class Department {
    private String id;
    private String email;
    private Company company;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

public Department() {
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    // Getters and setters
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

    public Company getCompany() {
        return company;
    }

    /**
     * Sets the company for this department and updates bidirectional relationship.
     * @param company The company to assign
     */
    public void setCompany(Company company) {
        if (this.company != null) {
            this.company.removeDepartment(this);
        }
        this.company = company;
        if (company != null && !company.getDepartments().contains(this)) {
            company.addDepartment(this);
        }
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Adds an employee to this department and updates bidirectional relationship.
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Removes an employee from this department and updates bidirectional relationship.
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
        }
    }

    public List<Project> getProjects() {
        return new ArrayList<>(projects);
    }

    /**
     * Adds a project to this department and updates bidirectional relationship.
     * @param project The project to add
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Removes a project from this department and updates bidirectional relationship.
     * @param project The project to remove
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.setDepartment(null);
        }
    }

    /**
     * Calculates the total budget of all projects in this department.
     * @return The sum of the budget amounts of all projects in the department.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudgetAmount();
        }
        return total;
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget amount of all projects in the department.
     *         Returns 0.0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in this department.
     * @return A list of funding group types for community projects.
     */
    public List<FundingGroup> getCommunityProjectsFundingGroups() {
        List<FundingGroup> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroup());
            }
        }
        return fundingGroups;
    }
}

/**
 * Represents a company with departments.
 */
class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company, enforcing the 2-8 department constraint.
     * @param department The department to add
     * @throws IllegalStateException If adding would exceed 8 departments
     */
public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Company cannot have more than 8 departments");
        }
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Removes a department from the company, enforcing the 2-8 department constraint.
     * @param department The department to remove
     * @throws IllegalStateException If removal would result in fewer than 2 departments
     */
    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Company must have at least 2 departments");
        }
        if (departments.remove(department)) {
            department.setCompany(null);
        }
    }

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    /**
     * Calculates the total budget of all projects across all departments.
     * @return The sum of the budget amounts of all projects in the company.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            total += dept.calculateTotalBudget();
        }
        return total;
    }

    /**
     * Counts the distinct employees working on production projects across all departments.
     * @return The number of distinct employees working on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        Set<Employee> employeesSet = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    employeesSet.addAll(project.getEmployees());
                }
            }
        }
        return employeesSet.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:22:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
