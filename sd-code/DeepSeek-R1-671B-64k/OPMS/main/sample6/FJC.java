import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company composed of multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Gets all departments in the company.
     * @return List of departments
     */
public Company() {
    }
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Sets the departments of the company. Validates that the company has between 2 and 8 departments.
     * @param departments List of departments to set
     * @throws IllegalArgumentException if departments count is invalid
     */
    public void setDepartments(List<Department> departments) {
        if (departments.size() < 2 || departments.size() > 8) {
            throw new IllegalArgumentException("A company must have between 2 and 8 departments");
        }
        this.departments = departments;
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * @return Sum of all project budgets
     */
    public double totalBudgetOfAllProjects() {
        return departments.stream()
                .flatMap(dept -> dept.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts the number of employees working on production projects across all departments.
     * Uses a Set to ensure each employee is only counted once regardless of multiple projects.
     * @return Count of unique employees working on production projects
     */
    public int countEmployeesWorkingOnProductionProjects() {
        Set<Employee> productionEmployees = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    productionEmployees.addAll(project.getEmployees());
                }
            }
        }
        return productionEmployees.size();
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
     * @return Average budget value
     * @throws ArithmeticException if department has no projects (division by zero)
     */
    public double averageBudgetOfProjects() {
        if (projects.isEmpty()) {
            throw new ArithmeticException("Cannot calculate average with zero projects");
        }
        double total = projects.stream().mapToDouble(Project::getBudget).sum();
        return total / projects.size();
    }

    /**
     * Retrieves funding group types for all community projects in this department.
     * @return List of funding group enums (empty if no community projects)
     */
    public List<FundingGroup> getFundingGroupsOfCommunityProjects() {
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
 * Represents an employee working on projects.
 */
public abstract class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private List<Project> projects = new ArrayList<>();
    private Department department;

public Employee() {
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

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a temporary employee.
 */
 class TemporaryEmployee extends Employee {
    // Additional temporary-specific properties could be added here
public TemporaryEmployee() {
    }
}

/**
 * Represents a permanent employee.
 */
 class PermanentEmployee extends Employee {
    // Additional permanent-specific properties could be added here
public PermanentEmployee() {
    }
}

/**
 * Abstract base class for all project types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline; // LocalDate could be used for real applications
    private List<Employee> employees = new ArrayList<>();
    private Department department;

public Project() {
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Production project with site code identifier.
 */
 class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Research project without additional properties.
 */
 class ResearchProject extends Project {
    // No additional properties beyond base Project
public ResearchProject() {
    }
}

/**
 * Education project with funding group.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Community project with funding group.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Enum representing types of funding groups.
 */
 enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}
/*=== COMPILE LOG ===
2025-06-30 20:12:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample6\src\FJC.java:133: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample6\src\FJC.java:207: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Project() {
}
