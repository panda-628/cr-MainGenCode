import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company comprised of multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company. Ensures the company has between 2 and 8 departments.
     * 
     * @param department The department to add
     * @throws IllegalStateException If adding would exceed the maximum of 8 departments
     */
public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("A company can have at most 8 departments");
        }
        departments.add(department);
    }

    /**
     * Removes a department from the company. Ensures the company maintains at least 2 departments.
     * 
     * @param department The department to remove
     * @throws IllegalStateException If removal would result in fewer than 2 departments
     */
    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("A company must have at least 2 departments");
        }
        departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * 
     * @return Sum of all project budgets in the company
     */
    public double computeTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            total += dept.computeTotalProjectBudget();
        }
        return total;
    }

    /**
     * Counts distinct employees working on production projects across all departments.
     * 
     * @return Number of employees working on production projects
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

    // Getters and setters
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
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

    /**
     * Adds an employee to the department and sets the employee's department.
     * 
     * @param employee The employee to add
     */
public Department() {
    }
    public void addEmployee(Employee employee) {
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }
        employees.add(employee);
        employee.setDepartment(this);
    }

    /**
     * Removes an employee from the department and clears the employee's department reference.
     * 
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee.getDepartment() == this) {
            employee.setDepartment(null);
        }
    }

    /**
     * Adds a project to the department and sets the project's department.
     * 
     * @param project The project to add
     */
    public void addProject(Project project) {
        if (project.getDepartment() != null) {
            project.getDepartment().removeProject(project);
        }
        projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Removes a project from the department and clears the project's department reference.
     * 
     * @param project The project to remove
     */
    public void removeProject(Project project) {
        projects.remove(project);
        if (project.getDepartment() == this) {
            project.setDepartment(null);
        }
    }

    /**
     * Calculates the average budget of all projects in this department.
     * 
     * @return Average project budget, or 0.0 if no projects exist
     */
    public double computeAverageProjectBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return computeTotalProjectBudget() / projects.size();
    }

    /**
     * Retrieves funding group types for all community projects in this department.
     * 
     * @return List of funding group types
     */
    public List<FundingGroup> getCommunityProjectsFundingGroups() {
        List<FundingGroup> result = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                result.add(((CommunityProject) project).getFundingGroup());
            }
        }
        return result;
    }

    // Helper method to compute total project budget
    private double computeTotalProjectBudget() {
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudgetAmount();
        }
        return total;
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
        return Collections.unmodifiableList(employees);
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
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
    private Department department;
    private List<Project> projects = new ArrayList<>();
    private EmployeeType type;

    /**
     * Assigns the employee to a project and adds them to the project's employee list.
     * 
     * @param project The project to assign
     * @throws IllegalArgumentException If employee and project are in different departments
     */
public Employee() {
    }
    public void assignToProject(Project project) {
        if (department != project.getDepartment()) {
            throw new IllegalArgumentException("Employee and project must be in the same department");
        }
        projects.add(project);
        project.getEmployees().add(this);
    }

    /**
     * Removes the employee from a project and removes them from the project's employee list.
     * 
     * @param project The project to remove from
     */
    public void removeFromProject(Project project) {
        projects.remove(project);
        project.getEmployees().remove(this);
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Abstract base class for all project types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private String deadline; // Simplified for example; use LocalDate in real implementations
    private Department department;
    private List<Employee> employees = new ArrayList<>();

    // Getters and setters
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
        return Collections.unmodifiableList(employees);
    }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getters and setters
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
 * Represents a research project without additional attributes.
 */
 class ResearchProject extends Project {
    // No additional attributes
public ResearchProject() {
    }
}

/**
 * Represents an education project with funding group information.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    // Getters and setters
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
 * Represents a community project with funding group information.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getters and setters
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
 * Enumeration of funding group types.
 */
 enum FundingGroup {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Enumeration of employee types.
 */
 enum EmployeeType {
    TEMPORARY,
    PERMANENT
}
/*=== COMPILE LOG ===
2025-06-30 20:13:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample5\src\FJC.java:289: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample5\src\FJC.java:47: 错误: computeTotalProjectBudget() 在 Department 中是 private 访问控制
            total += dept.computeTotalProjectBudget();
                         ^
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
