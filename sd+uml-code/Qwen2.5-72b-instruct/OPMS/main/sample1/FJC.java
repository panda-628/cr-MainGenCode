import java.util.*;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("A company cannot have more than 8 departments.");
        }
        departments.add(department);
        department.setCompany(this);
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
     * @return The sum of the budget amounts of all projects.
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
     * Counts the total number of employees working on production projects across all departments.
     * @return The total number of employees working on production projects.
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
     * Sets the unique ID of the department.
     * @param ID The department's ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the unique ID of the department.
     * @return The department's ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the email of the department.
     * @param email The department's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the email of the department.
     * @return The department's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the company to which the department belongs.
     * @param company The company.
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setDepartment(this);
    }

    /**
     * Retrieves all employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Adds a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Retrieves all projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget amount of all projects.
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
     * Retrieves the funding group types of all community projects in the department.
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
}

/**
 * Represents an employee working in a department.
 */
 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
    private Department department;

    // Getters and setters for all fields
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    /**
     * Sets the department to which the employee belongs.
     * @param department The department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Abstract base class for all types of projects.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    // Getters and setters for all fields
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    /**
     * Sets the department to which the project belongs.
     * @param department The department.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Retrieves the department to which the project belongs.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Retrieves all employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to be added.
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }

    /**
     * Removes an employee from the project.
     * @param employee The employee to be removed.
     */
    public void removeWorkingEmployee(Employee employee) {
        workingEmployees.remove(employee);
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}

/**
 * Enum representing the type of funding group.
 */
 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

/**
 * Enum representing the type of employee.
 */
 enum EmployeeType {
    TEMPORARY, PERMANENT
}
/*=== COMPILE LOG ===
2025-07-02 15:28:26
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample6\src\FJC.java:210: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
