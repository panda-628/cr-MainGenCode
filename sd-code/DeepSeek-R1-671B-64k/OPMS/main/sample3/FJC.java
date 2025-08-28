import java.util.*;

/**
 * Represents a company with departments managing projects and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company while maintaining 2-8 departments constraint.
     * @param department The department to add
     * @throws IllegalStateException if adding would exceed 8 departments
     */
public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Cannot exceed 8 departments");
        }
        departments.add(department);
    }

    /**
     * Removes a department while maintaining 2-8 departments constraint.
     * @param department The department to remove
     * @throws IllegalStateException if removing would leave fewer than 2 departments
     */
    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Cannot have fewer than 2 departments");
        }
        departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects across all departments.
     * @return Sum of all project budgets in the company
     */
    public double getTotalBudget() {
        return departments.stream()
                .mapToDouble(Department::getTotalBudget)
                .sum();
    }

    /**
     * Counts distinct employees working on production projects company-wide.
     * @return Number of unique employees in production projects
     */
    public int countProductionProjectEmployees() {
        Set<Employee> employees = new HashSet<>();
        departments.forEach(dept -> dept.getProjects().stream()
                .filter(ProductionProject.class::isInstance)
                .forEach(project -> employees.addAll(project.getEmployees()))
        );
        return employees.size();
    }

    // Generated Getters & Setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private String id;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Calculates average budget of all projects in this department.
     * @return Average project budget, or 0 if no projects exist
     */
public Department() {
    }
    public double getAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .getAsDouble();
    }

    /**
     * Retrieves funding group types for all community projects.
     * @return List of funding group types for community projects
     */
    public List<FundingGroupType> getCommunityProjectsFunding() {
        return projects.stream()
                .filter(CommunityProject.class::isInstance)
                .map(p -> ((CommunityProject) p).getFundingGroup())
                .toList();
    }

    // Helper method to get total department budget
    double getTotalBudget() {
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .sum();
    }

    // Generated Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
}

/**
 * Represents an employee working on projects.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private List<Project> projects = new ArrayList<>();

    /**
     * Assigns to a project and maintains bidirectional relationship.
     * @param project The project to join
     */
public Employee() {
    }
    public void assignToProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }

    /**
     * Removes from a project and maintains bidirectional relationship.
     * @param project The project to leave
     */
    public void unassignFromProject(Project project) {
        if (projects.remove(project)) {
            project.removeEmployee(this);
        }
    }

    // Package-private helper methods for bidirectional updates
    void addProjectDirectly(Project project) {
        projects.add(project);
    }

    void removeProjectDirectly(Project project) {
        projects.remove(project);
    }

    // Generated Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
}

/**
 * Enum for funding group types.
 */
 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

/**
 * Abstract base class for all project types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds an employee to the project (bidirectional).
     * @param employee The employee to add
     */
public Project() {
    }
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.addProjectDirectly(this);
        }
    }

    /**
     * Removes an employee from the project (bidirectional).
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.removeProjectDirectly(this);
        }
    }

    // Generated Getters & Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
}

/**
 * Production project with site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Generated Getters & Setters
public ProductionProject() {
    }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

/**
 * Research project without special attributes.
 */
 class ResearchProject extends Project {
    // No additional attributes
public ResearchProject() {
    }
}

/**
 * Abstract base for projects with funding groups.
 */
public abstract class FundedProject extends Project {
    private FundingGroupType fundingGroup;

    // Generated Getters & Setters
public FundedProject() {
    }
    public FundingGroupType getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroupType fundingGroup) { this.fundingGroup = fundingGroup; }
}

/**
 * Education project with funding group.
 */
 class EducationProject extends FundedProject {
    // Inherits funding group
public EducationProject() {
    }
}

/**
 * Community project with funding group.
 */
 class CommunityProject extends FundedProject {
    // Inherits funding group
public CommunityProject() {
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:12:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample3\src\FJC.java:174: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample3\src\FJC.java:236: 错误: 类 FundedProject 是公共的, 应在名为 FundedProject.java 的文件中声明
public abstract class FundedProject extends Project {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
public FundedProject() {
}
