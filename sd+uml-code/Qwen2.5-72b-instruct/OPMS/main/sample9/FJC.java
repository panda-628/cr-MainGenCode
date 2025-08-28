import java.util.*;
import java.util.stream.Collectors;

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
     * @return The sum of the budget amounts of all projects.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMap(project -> project.getWorkingEmployees().stream())
                .collect(Collectors.toSet()) // Avoid duplicate employees
                .size();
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
     * Sets the ID of the department.
     * @param ID The unique identifier for the department.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the ID of the department.
     * @return The department's ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the email of the department.
     * @param email The email address of the department.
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
     * Retrieves all employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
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
     * Retrieves all projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget amount of projects.
     * @throws ArithmeticException if there are no projects in the department.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            throw new ArithmeticException("No projects available in the department.");
        }
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElseThrow(() -> new ArithmeticException("Error calculating average budget."));
    }

    /**
     * Retrieves the funding group types of all community projects in the department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }

    /**
     * Sets the company to which the department belongs.
     * @param company The company object.
     */
    public void setCompany(Company company) {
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

    // Getters and setters for all fields...

    /**
     * Sets the department to which the employee belongs.
     * @param department The department object.
     */
    public void setDepartment(Department department) {
        this.department = department;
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
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    // Getters and setters for all fields...

    /**
     * Adds an employee to the project.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.getDepartment().addEmployee(employee); // Ensure employee is in the department
        }
    }

    /**
     * Retrieves all employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Sets the department to which the project belongs.
     * @param department The department object.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;

    // Getters and setters...
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Sets the funding group for the community project.
     * @param fundingGroup The funding group object.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    /**
     * Retrieves the funding group for the community project.
     * @return The funding group object.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String name;
    private FundingGroupType type;

    // Getters and setters...
}

/**
 * Enum representing the type of funding group.
 */
 enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-07-02 15:28:22
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:194: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:173: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:36: 错误: 方法引用无效
                .mapToDouble(Project::getBudget)
                             ^
  找不到符号
    符号:   方法 getBudget(T)
    位置: 类 Project
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:144: 错误: 方法引用无效
                .mapToDouble(Project::getBudget)
                             ^
  找不到符号
    符号:   方法 getBudget(T)
    位置: 类 Project
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:156: 错误: 找不到符号
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                                                                              ^
  符号:   方法 getType()
  位置: 类 FundingGroup
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:157: 错误: 不兼容的类型: 推论变量 T 具有不兼容的上限
                .collect(Collectors.toList());
                        ^
    等式约束条件：FundingGroupType
    下限：Object
  其中, T是类型变量:
    T扩展已在方法 <T>toList()中声明的Object
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OPMS_sample14\src\FJC.java:211: 错误: 找不到符号
            employee.getDepartment().addEmployee(employee); // Ensure employee is in the department
                    ^
  符号:   方法 getDepartment()
  位置: 类型为Employee的变量 employee
7 个错误
=== END COMPILE LOG ===*/
