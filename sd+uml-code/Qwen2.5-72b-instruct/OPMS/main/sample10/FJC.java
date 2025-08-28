import java.util.*;

/**
 * Represents a company consisting of multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Get all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Calculate the total budget of all projects in the company.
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
     * Count the number of employees working on production projects in the company.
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
     * Get the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the department ID.
     * @param ID The department ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the department email.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get all employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Get all projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Add a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Calculate the average budget of all projects in the department.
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
     * Retrieve the funding group types of all community projects in the department.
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
     * Set the company to which this department belongs.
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

    /**
     * Get the employee type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the employee type.
     * @param type The employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the employee name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the employee name.
     * @param name The employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the employee email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the employee email.
     * @param email The employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the employee ID.
     * @param ID The employee ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Set the employee number.
     * @param number The employee number.
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * Set the department to which this employee belongs.
     * @param department The department.
     */
    protected void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Abstract class representing a project.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    /**
     * Get the project title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the project title.
     * @param title The project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the project description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the project description.
     * @param description The project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the project budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Set the project budget.
     * @param budget The project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Get the project deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Set the project deadline.
     * @param deadline The project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Get all employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Add an employee to the project.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.getDepartment().addEmployee(employee); // Ensure back-reference
        }
    }

    /**
     * Set the department to which this project belongs.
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
     * Get the site code of the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Set the site code of the production project.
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
     * Get the funding group of the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group of the community project.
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
     * Get the name of the funding group.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the funding group.
     * @param name The name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the type of the funding group.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Set the type of the funding group.
     * @param type The funding group type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing the type of an employee.
 */
 enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

/**
 * Enum representing the type of a funding group.
 */
 enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-07-02 15:28:24
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample15\src\FJC.java:281: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample15\src\FJC.java:368: 错误: 找不到符号
            employee.getDepartment().addEmployee(employee); // Ensure back-reference
                    ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 employee
2 个错误
=== END COMPILE LOG ===*/
