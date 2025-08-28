import java.util.*;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Retrieves the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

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
     * Calculates the total budget of all projects in the company.
     * @return The sum of the budgets of all projects across all departments.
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
     * @return The total count of employees working on production projects.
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
     * Retrieves the department's ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the department's ID.
     * @param id The department ID.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Retrieves the department's email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department's email.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the list of employees in the department.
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
     * Retrieves the list of projects in the department.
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
     * @return The average budget amount of all projects in the department.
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
                if (communityProject.getFundingGroup() != null) {
                    fundingGroupTypes.add(communityProject.getFundingGroup().getType());
                }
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
 * Represents an employee working in a department.
 */
 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
    private Department department;

    /**
     * Retrieves the employee's type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the employee's type.
     * @param type The employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Retrieves the employee's name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee's name.
     * @param name The employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the employee's email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee's email.
     * @param email The employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the employee's ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the employee's ID.
     * @param ID The employee ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the employee's number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the employee's number.
     * @param number The employee number.
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * Sets the department associated with the employee.
     * @param department The department.
     */
    protected void setDepartment(Department department) {
        this.department = department;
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

    /**
     * Retrieves the project's title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project's title.
     * @param title The project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the project's description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project's description.
     * @param description The project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the project's budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the project's budget.
     * @param budget The project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Retrieves the project's deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the project's deadline.
     * @param deadline The project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Retrieves the list of employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
        }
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

    /**
     * Retrieves the production project's site code.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the production project's site code.
     * @param siteCode The site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Retrieves the funding group associated with the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group associated with the community project.
     * @param fundingGroup The funding group.
     */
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

    /**
     * Retrieves the funding group's name.
     * @return The funding group name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the funding group's name.
     * @param name The funding group name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the funding group's type.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the funding group's type.
     * @param type The funding group type.
     */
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
2025-07-02 15:28:29
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample8\src\FJC.java:283: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
