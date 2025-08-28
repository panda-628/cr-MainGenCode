import java.util.ArrayList;
import java.util.List;

/**
 * Represents a FundingGroup with a type.
 */
 class FundingGroup {
    private String type;

    /**
     * Constructor to initialize the funding group type.
     * @param type The type of the funding group (Private, Government, Mixed).
     */
public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    /**
     * Getter for the funding group type.
     * @return The type of the funding group.
     */
    public String getType() {
        return type;
    }

    /**
     * Setter for the funding group type.
     * @param type The new type of the funding group.
     */
    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Represents a Project with a title, description, budget, deadline, and type.
 */
 class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private String type;

    /**
     * Constructor to initialize the project details.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget amount of the project.
     * @param deadline The deadline of the project.
     * @param type The type of the project (Production, Research, Education, Community).
     */
public Project() {
    }
    public Project(String title, String description, double budget, String deadline, String type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
    }

    /**
     * Getter for the project type.
     * @return The type of the project.
     */
    public String getType() {
        return type;
    }

    /**
     * Getter for the budget amount of the project.
     * @return The budget amount of the project.
     */
    public double getBudget() {
        return budget;
    }
}

/**
 * Represents an EducationProject with a funding group.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Constructor to initialize the education project details.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget amount of the project.
     * @param deadline The deadline of the project.
     * @param type The type of the project (Education).
     * @param fundingGroup The funding group associated with the project.
     */
public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, String type, FundingGroup fundingGroup) {
        super(title, description, budget, deadline, type);
        this.fundingGroup = fundingGroup;
    }

    /**
     * Getter for the funding group type.
     * @return The type of the funding group.
     */
    public String getFundingGroupType() {
        return fundingGroup.getType();
    }
}

/**
 * Represents a CommunityProject with a funding group.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Constructor to initialize the community project details.
     * @param title The title of the project.
     * @param description The description of the project.
     * @param budget The budget amount of the project.
     * @param deadline The deadline of the project.
     * @param type The type of the project (Community).
     * @param fundingGroup The funding group associated with the project.
     */
public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, String type, FundingGroup fundingGroup) {
        super(title, description, budget, deadline, type);
        this.fundingGroup = fundingGroup;
    }

    /**
     * Getter for the funding group type.
     * @return The type of the funding group.
     */
    public String getFundingGroupType() {
        return fundingGroup.getType();
    }
}

/**
 * Represents an Employee with a name, email, employee ID, and employee number.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private int employeeNumber;

    /**
     * Constructor to initialize the employee details.
     * @param name The name of the employee.
     * @param email The email of the employee.
     * @param employeeId The employee ID of the employee.
     * @param employeeNumber The employee number of the employee.
     */
public Employee() {
    }
    public Employee(String name, String email, String employeeId, int employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
    }

    /**
     * Getter for the employee ID.
     * @return The employee ID.
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * Getter for the employee number.
     * @return The employee number.
     */
    public int getEmployeeNumber() {
        return employeeNumber;
    }
}

/**
 * Represents a Department with an ID, email, employees, and projects.
 */
 class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    /**
     * Constructor to initialize the department details.
     * @param id The ID of the department.
     * @param email The email of the department.
     */
public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Removes a project from the department.
     * @param project The project to remove.
     */
    public void removeProject(Project project) {
        projects.remove(project);
    }
}

/**
 * Represents a Company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructor to initialize the company details.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Removes a department from the company.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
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
     * Calculates the average budget of all projects in a department.
     * @param departmentId The ID of the department.
     * @return The average budget amount.
     */
    public double calculateAverageBudget(String departmentId) {
        double totalBudget = 0;
        int projectCount = 0;
        for (Department department : departments) {
            if (department.getId().equals(departmentId)) {
                for (Project project : department.getProjects()) {
                    totalBudget += project.getBudget();
                    projectCount++;
                }
            }
        }
        return projectCount > 0 ? totalBudget / projectCount : 0;
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The count of employees.
     */
    public int countProductionProjectEmployees() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project.getType().equals("Production")) {
                    count += department.getEmployees().size();
                }
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects in a department.
     * @param departmentId The ID of the department.
     * @return A list of funding group types.
     */
    public List<String> getCommunityProjectFundingGroupTypes(String departmentId) {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Department department : departments) {
            if (department.getId().equals(departmentId)) {
                for (Project project : department.getProjects()) {
                    if (project.getType().equals("Community")) {
                        CommunityProject communityProject = (CommunityProject) project;
                        fundingGroupTypes.add(communityProject.getFundingGroupType());
                    }
                }
            }
        }
        return fundingGroupTypes;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:266: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:282: 错误: 找不到符号
            if (department.getId().equals(departmentId)) {
                          ^
  符号:   方法 getId()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:283: 错误: 找不到符号
                for (Project project : department.getProjects()) {
                                                 ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:299: 错误: 找不到符号
            for (Project project : department.getProjects()) {
                                             ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:301: 错误: 找不到符号
                    count += department.getEmployees().size();
                                       ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:316: 错误: 找不到符号
            if (department.getId().equals(departmentId)) {
                          ^
  符号:   方法 getId()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample7\src\FJC.java:317: 错误: 找不到符号
                for (Project project : department.getProjects()) {
                                                 ^
  符号:   方法 getProjects()
  位置: 类型为Department的变量 department
7 个错误
=== END COMPILE LOG ===*/
