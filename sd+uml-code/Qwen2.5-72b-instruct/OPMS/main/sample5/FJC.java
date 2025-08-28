import java.util.*;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Retrieves all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget amount.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                totalBudget += project.getBudget();
            }
        }
        return totalBudget;
    }

    /**
     * Counts the total number of employees working on production projects in the company.
     * @return The total count of employees.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getWorkingEmployees().size();
                }
            }
        }
        return count;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private String ID;
    private String email;
    private Company company;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Retrieves the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the department ID.
     * @param ID The department ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department email.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves all employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Retrieves all projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget amount.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieves the funding group type of all community projects in the department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }

    /**
     * Sets the company associated with the department.
     * @param company The company.
     */
    protected void setCompany(Company company) {
        this.company = company;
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
    private Department department;

    // Getters and setters for all fields...

    /**
     * Assigns the employee to a department.
     * @param department The department.
     */
    protected void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Retrieves the department of the employee.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }
}

/**
 * Abstract base class for projects.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    // Getters and setters for all fields...

    /**
     * Assigns an employee to the project.
     * @param employee The employee to assign.
     */
    public void assignEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.getDepartment().addEmployee(employee); // Ensure employee is part of the department
        }
    }

    /**
     * Retrieves employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Sets the department associated with the project.
     * @param department The department.
     */
    protected void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getters and setters for siteCode...
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    // Getters and setters for fundingGroup...
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String name;
    private FundingGroupType type;

    // Getters and setters for all fields...
}

/**
 * Enumeration for employee types.
 */
 enum EmployeeType {
    TEMPORARY, PERMANENT
}

/**
 * Enumeration for funding group types.
 */
 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}
/*=== COMPILE LOG ===
2025-07-02 15:28:18
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample10\src\FJC.java:211: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample10\src\FJC.java:36: 错误: 找不到符号
                totalBudget += project.getBudget();
                                      ^
  符号:   方法 getBudget()
  位置: 类型为Project的变量 project
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample10\src\FJC.java:149: 错误: 找不到符号
            totalBudget += project.getBudget();
                                  ^
  符号:   方法 getBudget()
  位置: 类型为Project的变量 project
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample10\src\FJC.java:163: 错误: 找不到符号
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
                                                      ^
  符号:   方法 getFundingGroup()
  位置: 类型为CommunityProject的变量 communityProject
4 个错误
=== END COMPILE LOG ===*/
