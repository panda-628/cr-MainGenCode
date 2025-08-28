import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Calculate the average budget of all projects in a given department.
     * @param departmentId ID of the department.
     * @return Average budget of all projects in the department.
     * @throws IllegalArgumentException if departmentId is invalid.
     */
    public double calculateAverageBudget(String departmentId) {
        Department department = getDepartmentById(departmentId);
        if (department == null) {
            throw new IllegalArgumentException("Invalid department ID");
        }
        return department.calculateAverageBudget();
    }

    /**
     * Count the total number of employees working on production projects in the company.
     * @return Total number of employees working on production projects.
     */
    public int countProductionProjectEmployees() {
        int count = 0;
        for (Department department : departments) {
            count += department.countProductionProjectEmployees();
        }
        return count;
    }

    /**
     * Retrieve the funding group type of all community projects within a given department.
     * @param departmentId ID of the department.
     * @return List of funding group types of community projects.
     * @throws IllegalArgumentException if departmentId is invalid.
     */
    public List<String> getCommunityProjectFundingGroups(String departmentId) {
        Department department = getDepartmentById(departmentId);
        if (department == null) {
            throw new IllegalArgumentException("Invalid department ID");
        }
        return department.getCommunityProjectFundingGroups();
    }

    private Department getDepartmentById(String departmentId) {
        for (Department department : departments) {
            if (department.getId().equals(departmentId)) {
                return department;
            }
        }
        return null;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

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
     * Calculate the total budget of all projects in the department.
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
    }

    /**
     * Calculate the average budget of all projects in the department.
     * @return Average budget of all projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Count the total number of employees working on production projects in the department.
     * @return Total number of employees working on production projects.
     */
    public int countProductionProjectEmployees() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getEmployees().size();
            }
        }
        return count;
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return List of funding group types of community projects.
     */
    public List<String> getCommunityProjectFundingGroups() {
        List<String> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroups.add(communityProject.getFundingGroup());
            }
        }
        return fundingGroups;
    }
}

/**
 * Represents an employee working on a project.
 */
 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;

public Employee() {
    }
    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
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
}

/**
 * Represents a project with a title, description, budget, and deadline.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, String deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
 class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, String deadline) {
        super(title, description, budget, deadline);
    }
}

/**
 * Represents an education project associated with a funding group.
 */
 class EducationProject extends Project {
    private String fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project associated with a funding group.
 */
 class CommunityProject extends Project {
    private String fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, String deadline, String fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample1\src\FJC.java:239: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Project() {
}
