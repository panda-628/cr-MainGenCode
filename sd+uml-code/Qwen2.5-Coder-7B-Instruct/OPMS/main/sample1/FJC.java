import java.util.*;

class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Get the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in all departments of the company.
     * @return The total budget of all projects.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count the total number of employees working on production projects across all departments in the company.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMap(project -> ((ProductionProject) project).getWorkingEmployees().stream())
                .distinct()
                .mapToInt(Employee::getNumber)
                .sum();
    }
}

class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Get the ID of the department.
     * @return The ID of the department.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the ID of the department.
     * @param id The ID to be set.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Get the email of the department.
     * @return The email of the department.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the department.
     * @param email The email to be set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Get the list of projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Add a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculate the average budget amount of all projects in the department.
     * @return The average budget amount of all projects.
     */
    public double calculateAverageBudget() {
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                .collect(Collectors.toList());
    }
}

enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Get the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the type of the employee.
     * @param type The type to be set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name to be set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the email of the employee.
     * @return The email of the employee.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the employee.
     * @param email The email to be set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the ID of the employee.
     * @return The ID of the employee.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the ID of the employee.
     * @param id The ID to be set.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Get the number of the employee.
     * @return The number of the employee.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Set the number of the employee.
     * @param number The number to be set.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees = new ArrayList<>();

    /**
     * Get the title of the project.
     * @return The title of the project.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the project.
     * @param title The title to be set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the description of the project.
     * @return The description of the project.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the description of the project.
     * @param description The description to be set.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the budget of the project.
     * @return The budget of the project.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Set the budget of the project.
     * @param budget The budget to be set.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Get the deadline of the project.
     * @return The deadline of the project.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Set the deadline of the project.
     * @param deadline The deadline to be set.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Get the list of employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Set the list of employees working on the project.
     * @param workingEmployees The list of employees to be set.
     */
    public void setWorkingEmployees(List<Employee> workingEmployees) {
        this.workingEmployees = workingEmployees;
    }
}

class ProductionProject extends Project {
    private String siteCode;

    /**
     * Get the site code of the production project.
     * @return The site code of the production project.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Set the site code of the production project.
     * @param siteCode The site code to be set.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class ResearchProject extends Project {}

class EducationProject extends Project {}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Get the funding group of the community project.
     * @return The funding group of the community project.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group of the community project.
     * @param fundingGroup The funding group to be set.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

class FundingGroup {
    private String name;
    private FundingGroupType type;

    /**
     * Get the name of the funding group.
     * @return The name of the funding group.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the funding group.
     * @param name The name to be set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the type of the funding group.
     * @return The type of the funding group.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Set the type of the funding group.
     * @param type The type to be set.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample1\src\FJC.java:43: 错误: 不兼容的类型: 方法引用中的返回类型错误
                .mapToInt(Employee::getNumber)
                          ^
    String无法转换为int
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample1\src\FJC.java:137: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Department
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
