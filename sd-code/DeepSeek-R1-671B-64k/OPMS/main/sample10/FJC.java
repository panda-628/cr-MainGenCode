import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Gets the list of departments in the company.
     * @return A list of departments.
     */
public Company() {
    }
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
        if (department != null) {
            departments.add(department);
        }
    }

    /**
     * Removes a department from the company.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * @return The sum of the budget amounts of all projects in the company.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudgetAmount();
            }
        }
        return total;
    }

    /**
     * Counts the number of distinct employees working on production projects across all departments.
     * @return The total number of employees working on at least one production project.
     */
    public int countEmployeesOnProductionProjects() {
        Set<Employee> employeesOnProduction = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    employeesOnProduction.addAll(project.getEmployees());
                }
            }
        }
        return employeesOnProduction.size();
    }
}

class Department {
    private String id;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

public Department() {
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    /**
     * Gets the department ID.
     * @return The ID of the department.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the department ID.
     * @param id The new ID of the department.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the department email.
     * @return The email of the department.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department email.
     * @param email The new email of the department.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the list of employees in the department.
     * @return A list of employees.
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
     * Gets the list of projects in the department.
     * @return A list of projects.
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
     * Adds an employee to the department and sets the employee's department reference.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (employee == null) return;
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }
        employees.add(employee);
        employee.setDepartment(this);
    }

    /**
     * Removes an employee from the department and clears the employee's department reference.
     * Also removes the employee from all projects in the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
            for (Project project : projects) {
                project.removeEmployee(employee);
            }
        }
    }

    /**
     * Adds a project to the department and sets the project's department reference.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (project == null) return;
        if (project.getDepartment() != null) {
            project.getDepartment().removeProject(project);
        }
        projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Removes a project from the department and clears the project's department reference.
     * Also removes all employees from the project.
     * @param project The project to remove.
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.setDepartment(null);
            for (Employee employee : new ArrayList<>(project.getEmployees())) {
                project.removeEmployee(employee);
            }
        }
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget amount, or 0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudgetAmount();
        }
        return total / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in the department.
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

abstract class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private Department department;
    private List<Project> projects = new ArrayList<>();

public Employee() {
    }
    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
    }

    /**
     * Gets the employee's name.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee's name.
     * @param name The new name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the employee's email.
     * @return The email of the employee.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee's email.
     * @param email The new email of the employee.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the employee's ID.
     * @return The ID of the employee.
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee's ID.
     * @param employeeId The new ID of the employee.
     */
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Gets the employee's number.
     * @return The employee number.
     */
    public String getEmployeeNumber() {
        return employeeNumber;
    }

    /**
     * Sets the employee's number.
     * @param employeeNumber The new employee number.
     */
    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    /**
     * Gets the department the employee belongs to.
     * @return The department of the employee.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department the employee belongs to. 
     * Note: Use Department.addEmployee() to maintain bidirectional relationship.
     * @param department The new department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Gets the list of projects the employee is working on.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Sets the list of projects the employee is working on.
     * @param projects The new list of projects.
     */
    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    /**
     * Adds a project to the employee's list and maintains bidirectional relationship.
     * @param project The project to add.
     * @throws IllegalArgumentException If the project is not in the same department as the employee.
     */
    public void addProject(Project project) {
        if (project == null) return;
        if (department != null && project.getDepartment() != department) {
            throw new IllegalArgumentException("Employee and project must be in the same department");
        }
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }

    /**
     * Removes a project from the employee's list and maintains bidirectional relationship.
     * @param project The project to remove.
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.removeEmployee(this);
        }
    }
}

class TemporaryEmployee extends Employee {
public TemporaryEmployee() {
    }
    public TemporaryEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}

class PermanentEmployee extends Employee {
public PermanentEmployee() {
    }
    public PermanentEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}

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

    /**
     * Gets the project title.
     * @return The title of the project.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project title.
     * @param title The new title of the project.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the project description.
     * @return The description of the project.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project description.
     * @param description The new description of the project.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the project's budget amount.
     * @return The budget amount.
     */
    public double getBudgetAmount() {
        return budgetAmount;
    }

    /**
     * Sets the project's budget amount.
     * @param budgetAmount The new budget amount.
     */
    public void setBudgetAmount(double budgetAmount) {
        this.budgetAmount = budgetAmount;
    }

    /**
     * Gets the project deadline.
     * @return The deadline of the project.
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * Sets the project deadline.
     * @param deadline The new deadline.
     */
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    /**
     * Gets the department that owns the project.
     * @return The department of the project.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department that owns the project.
     * Note: Use Department.addProject() to maintain bidirectional relationship.
     * @param department The new department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Gets the list of employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees working on the project.
     * @param employees The new list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Adds an employee to the project and maintains bidirectional relationship.
     * @param employee The employee to add.
     * @throws IllegalArgumentException If the employee is not in the same department as the project.
     */
    public void addEmployee(Employee employee) {
        if (employee == null) return;
        if (department != null && employee.getDepartment() != department) {
            throw new IllegalArgumentException("Employee must be in the same department as the project");
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.addProject(this);
        }
    }

    /**
     * Removes an employee from the project and maintains bidirectional relationship.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.removeProject(this);
        }
    }
}

class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budgetAmount, LocalDate deadline, String siteCode) {
        super(title, description, budgetAmount, deadline);
        this.siteCode = siteCode;
    }

    /**
     * Gets the production site code.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the production site code.
     * @param siteCode The new site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budgetAmount, LocalDate deadline) {
        super(title, description, budgetAmount, deadline);
    }
}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    /**
     * Gets the education project's funding group.
     * @return The funding group type.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the education project's funding group.
     * @param fundingGroup The new funding group type.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    /**
     * Gets the community project's funding group.
     * @return The funding group type.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the community project's funding group.
     * @param fundingGroup The new funding group type.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}
/*=== COMPILE LOG ===
2025-06-30 20:26:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
