import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company while enforcing the 2-8 department constraint.
     * @param department The department to add
     * @throws IllegalStateException If adding exceeds maximum departments (8) or department is already added
     */
public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Company cannot have more than 8 departments");
        }
        if (departments.contains(department)) {
            throw new IllegalArgumentException("Department already exists in company");
        }
        departments.add(department);
    }

    /**
     * Removes a department from the company while enforcing the 2-8 department constraint.
     * @param department The department to remove
     * @throws IllegalStateException If removal would result in fewer than 2 departments
     */
    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Company must have at least 2 departments");
        }
        if (!departments.remove(department)) {
            throw new IllegalArgumentException("Department not found in company");
        }
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public void setDepartments(List<Department> departments) {
        this.departments = new ArrayList<>(departments);
    }

    /**
     * Calculates the total budget of all projects in the company across all departments.
     * @return The total budget amount as a double
     */
    public double getTotalBudgetOfAllProjects() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudgetAmount();
            }
        }
        return total;
    }

    /**
     * Counts the number of distinct employees working on production projects in the entire company.
     * @return The number of distinct employees working on at least one production project
     */
    public int getNumberOfEmployeesOnProductionProjects() {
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

/**
 * Represents a department within a company.
 */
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

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }

    public List<Project> getProjects() {
        return new ArrayList<>(projects);
    }

    public void setProjects(List<Project> projects) {
        this.projects = new ArrayList<>(projects);
    }

    /**
     * Adds an employee to the department and sets bidirectional relationship.
     * @param employee The employee to add
     * @throws IllegalArgumentException If employee is null or already in department
     */
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        if (employees.contains(employee)) {
            throw new IllegalArgumentException("Employee already in department");
        }
        employees.add(employee);
        employee.setDepartment(this);
    }

    /**
     * Removes an employee from the department and cleans up relationships.
     * @param employee The employee to remove
     * @throws IllegalArgumentException If employee is not found
     */
    public void removeEmployee(Employee employee) {
        if (!employees.remove(employee)) {
            throw new IllegalArgumentException("Employee not found in department");
        }
        employee.setDepartment(null);
        // Remove employee from all projects in this department
        for (Project project : projects) {
            if (project.getEmployees().contains(employee)) {
                project.removeEmployee(employee);
            }
        }
    }

    /**
     * Adds a project to the department and sets bidirectional relationship.
     * @param project The project to add
     * @throws IllegalArgumentException If project is null or already in department
     */
    public void addProject(Project project) {
        if (project == null) {
            throw new IllegalArgumentException("Project cannot be null");
        }
        if (projects.contains(project)) {
            throw new IllegalArgumentException("Project already in department");
        }
        projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Removes a project from the department and cleans up relationships.
     * @param project The project to remove
     * @throws IllegalArgumentException If project is not found
     */
    public void removeProject(Project project) {
        if (!projects.remove(project)) {
            throw new IllegalArgumentException("Project not found in department");
        }
        project.setDepartment(null);
        // Clear all employee assignments from this project
        for (Employee employee : new ArrayList<>(project.getEmployees())) {
            project.removeEmployee(employee);
        }
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget amount, or 0.0 if no projects exist
     */
    public double getAverageBudgetOfProjects() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudgetAmount();
        }
        return total / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in this department.
     * @return List of FundingGroup types for community projects (empty list if none)
     */
    public List<FundingGroup> getFundingGroupTypesOfCommunityProjects() {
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
 * Represents an employee working in a department.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private EmployeeType type;
    private Department department;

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

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Enum for employee types.
 */
 enum EmployeeType {
    TEMPORARY, PERMANENT
}

/**
 * Abstract base class for all project types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline; // Using String for simplicity; LocalDate could be used in real implementation
    private Department department;
    private List<Employee> employees = new ArrayList<>();

public Project() {
    }
    public Project(String title, String description, double budgetAmount, String deadline) {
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
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }

    /**
     * Adds an employee to the project with department validation.
     * @param employee The employee to add
     * @throws IllegalStateException If project has no department assigned
     * @throws IllegalArgumentException If employee is not in same department
     */
    public void addEmployee(Employee employee) {
        if (department == null) {
            throw new IllegalStateException("Project is not assigned to a department");
        }
        if (employee.getDepartment() == null || !employee.getDepartment().equals(department)) {
            throw new IllegalArgumentException("Employee must be in the same department as project");
        }
        if (employees.contains(employee)) {
            throw new IllegalArgumentException("Employee already assigned to project");
        }
        employees.add(employee);
    }

    /**
     * Removes an employee from the project.
     * @param employee The employee to remove
     * @throws IllegalArgumentException If employee is not found
     */
    public void removeEmployee(Employee employee) {
        if (!employees.remove(employee)) {
            throw new IllegalArgumentException("Employee not assigned to project");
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
    public ProductionProject(String title, String description, double budgetAmount, String deadline, String siteCode) {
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
    public ResearchProject(String title, String description, double budgetAmount, String deadline) {
        super(title, description, budgetAmount, deadline);
    }
}

/**
 * Represents an education project with funding group.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budgetAmount, String deadline, FundingGroup fundingGroup) {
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
 * Represents a community project with funding group.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budgetAmount, String deadline, FundingGroup fundingGroup) {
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
 * Enum for funding group types.
 */
 enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}
/*=== COMPILE LOG ===
2025-06-30 20:13:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample7\src\FJC.java:303: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Project() {
}
