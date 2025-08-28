import java.util.*;

class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Get a list of departments.
     * @return List of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in all departments.
     * @return Total budget.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return Number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMapToInt(project -> project.getWorkingEmployees().stream().mapToInt(e -> 1))
                .sum();
    }
}

class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Get the department ID.
     * @return Department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the department ID.
     * @param id Department ID.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Get the department email.
     * @return Department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the department email.
     * @param email Department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get a list of employees in the department.
     * @return List of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Get a list of projects in the department.
     * @return List of projects.
     */
    public List<Project> getProjects() {
        return projects;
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
     * @return Average budget.
     */
    public double calculateAverageBudget() {
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return List of funding group types.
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
     * Get the employee type.
     * @return Employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the employee type.
     * @param type Employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the employee name.
     * @return Employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the employee name.
     * @param name Employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the employee email.
     * @return Employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the employee email.
     * @param email Employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the employee ID.
     * @return Employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the employee ID.
     * @param id Employee ID.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Get the employee number.
     * @return Employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Set the employee number.
     * @param number Employee number.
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
     * Get the project title.
     * @return Project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the project title.
     * @param title Project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the project description.
     * @return Project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the project description.
     * @param description Project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the project budget.
     * @return Project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Set the project budget.
     * @param budget Project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Get the project deadline.
     * @return Project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Set the project deadline.
     * @param deadline Project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Get a list of employees working on the project.
     * @return List of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Add an employee to the project.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

class ProductionProject extends Project {
    private String siteCode;

    /**
     * Get the site code.
     * @return Site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Set the site code.
     * @param siteCode Site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class ResearchProject extends Project {}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Get the funding group.
     * @return Funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group.
     * @param fundingGroup Funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Get the funding group.
     * @return Funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group.
     * @param fundingGroup Funding group.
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
     * Get the funding group name.
     * @return Funding group name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the funding group name.
     * @param name Funding group name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the funding group type.
     * @return Funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Set the funding group type.
     * @param type Funding group type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample3\src\FJC.java:135: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Department
1 个错误
=== END COMPILE LOG ===*/
