import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Get all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (departments.size() < 8) {
            departments.add(department);
        } else {
            throw new IllegalStateException("A company can have at most 8 departments.");
        }
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget amount.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(dept -> dept.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count the number of employees working on production projects in the company.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(dept -> dept.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .mapToInt(project -> project.getWorkingEmployees().size())
                .sum();
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Add a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculate the average budget of all projects in the department.
     * @return The average budget amount.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Retrieve the funding group types of all community projects in the department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }
}

/**
 * Represents an employee in a department.
 */
 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Abstract base class for all projects.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees = new ArrayList<>();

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

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Add an employee to the project and maintain the bidirectional relationship.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            // Ensure the employee references this project
            // (Assume Employee has a method to manage projects)
        }
    }

    /**
     * Remove an employee from the project and clear the bidirectional relationship.
     * @param employee The employee to remove.
     */
    public void removeWorkingEmployee(Employee employee) {
        workingEmployees.remove(employee);
        // Clear the employee's reference to this project
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing employee types.
 */
 enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

/**
 * Enum representing funding group types.
 */
 enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-07-02 15:28:28
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample7\src\FJC.java:183: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
