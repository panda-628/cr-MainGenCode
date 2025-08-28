import java.util.*;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company while maintaining the constraint of 2-8 departments.
     * @param department The department to add
     * @throws IllegalStateException If adding would exceed maximum departments (8)
     * @throws IllegalArgumentException If department is null
     */
    public void addDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        if (departments.size() >= 8) {
            throw new IllegalStateException("Cannot exceed maximum of 8 departments");
        }
        departments.add(department);
    }

    /**
     * Removes a department from the company while maintaining the constraint of 2-8 departments.
     * @param department The department to remove
     * @throws IllegalStateException If removal would result in fewer than 2 departments
     */
    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Cannot have fewer than 2 departments");
        }
        departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects in the company by summing
     * the budget of every project in every department.
     * @return The total budget as a double
     */
    public double getTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    /**
     * Counts the number of distinct employees working on production projects
     * across all departments in the company.
     * @return The number of distinct employees working on production projects
     */
    public int getNumberOfEmployeesOnProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    employees.addAll(project.getAssignedEmployees());
                }
            }
        }
        return employees.size();
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        if (departments.size() < 2 || departments.size() > 8) {
            throw new IllegalArgumentException("Company must have 2 to 8 departments");
        }
        this.departments = departments;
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
    private Company company;

public Department() {
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    /**
     * Adds an employee to the department and sets back-reference.
     * @param employee The employee to add
     * @throws IllegalArgumentException If employee is null
     */
    public void addEmployee(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee cannot be null");
        if (!employees.contains(employee)) {
            employees.add(employee);
            if (employee.getDepartment() != this) {
                employee.setDepartment(this);
            }
        }
    }

    /**
     * Removes an employee from the department and clears back-reference.
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (employee.getDepartment() == this) {
                employee.setDepartment(null);
            }
        }
    }

    /**
     * Adds a project to the department and sets back-reference.
     * @param project The project to add
     * @throws IllegalArgumentException If project is null
     */
    public void addProject(Project project) {
        if (project == null) throw new IllegalArgumentException("Project cannot be null");
        if (!projects.contains(project)) {
            projects.add(project);
            if (project.getDepartment() != this) {
                project.setDepartment(this);
            }
        }
    }

    /**
     * Removes a project from the department and clears back-reference.
     * @param project The project to remove
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            if (project.getDepartment() == this) {
                project.setDepartment(null);
            }
        }
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget of projects, or 0.0 if no projects exist
     */
    public double getAverageProjectBudget() {
        if (projects.isEmpty()) return 0.0;
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total / projects.size();
    }

    /**
     * Retrieves the funding group types for all community projects in this department.
     * @return List of funding group types for community projects
     */
    public List<FundingGroupType> getFundingGroupsForCommunityProjects() {
        List<FundingGroupType> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroup());
            }
        }
        return fundingGroups;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
}

/**
 * Represents an employee working in a department.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private int employeeNumber;
    private EmployeeType type;
    private Department department;
    private List<Project> projects = new ArrayList<>();

public Employee() {
    }
    public Employee(String name, String email, String employeeId, int employeeNumber, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.type = type;
    }

    /**
     * Adds project assignment with bidirectional linking.
     * @param project The project to assign
     */
    public void addProject(Project project) {
        if (project != null && !projects.contains(project)) {
            projects.add(project);
            if (!project.getAssignedEmployees().contains(this)) {
                project.addEmployee(this);
            }
        }
    }

    /**
     * Removes project assignment with bidirectional unlinking.
     * @param project The project to unassign
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            if (project.getAssignedEmployees().contains(this)) {
                project.removeEmployee(this);
            }
        }
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public int getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(int employeeNumber) { this.employeeNumber = employeeNumber; }
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
}

/**
 * Base class for different project types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> assignedEmployees = new ArrayList<>();
    private Department department;

public Project() {
    }
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
    }

    /**
     * Adds employee to project with bidirectional linking.
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        if (employee != null && !assignedEmployees.contains(employee)) {
            assignedEmployees.add(employee);
            if (!employee.getProjects().contains(this)) {
                employee.addProject(this);
            }
        }
    }

    /**
     * Removes employee from project with bidirectional unlinking.
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (assignedEmployees.remove(employee)) {
            if (employee.getProjects().contains(this)) {
                employee.removeProject(this);
            }
        }
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public List<Employee> getAssignedEmployees() { return assignedEmployees; }
    public void setAssignedEmployees(List<Employee> assignedEmployees) { this.assignedEmployees = assignedEmployees; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    // Getters and setters
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

/**
 * Represents a research project (no additional attributes).
 */
 class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }
}

/**
 * Base class for projects with funding groups.
 */
public abstract class FundedProject extends Project {
    private FundingGroupType fundingGroup;

public FundedProject() {
    }
    public FundedProject(String title, String description, double budget, Date deadline, FundingGroupType fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getter and setter
    public FundingGroupType getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroupType fundingGroup) { this.fundingGroup = fundingGroup; }
}

/**
 * Represents an education project with funding group.
 */
 class EducationProject extends FundedProject {
public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, FundingGroupType fundingGroup) {
        super(title, description, budget, deadline, fundingGroup);
    }
}

/**
 * Represents a community project with funding group.
 */
 class CommunityProject extends FundedProject {
public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroupType fundingGroup) {
        super(title, description, budget, deadline, fundingGroup);
    }
}

// Enumerations for domain types
 enum EmployeeType { TEMPORARY, PERMANENT }
 enum FundingGroupType { PRIVATE, GOVERNMENT, MIXED }
/*=== COMPILE LOG ===
2025-06-30 20:12:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample2\src\FJC.java:260: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample2\src\FJC.java:343: 错误: 类 FundedProject 是公共的, 应在名为 FundedProject.java 的文件中声明
public abstract class FundedProject extends Project {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
public FundedProject() {
}
