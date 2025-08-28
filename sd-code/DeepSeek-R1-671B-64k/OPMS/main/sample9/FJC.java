import java.time.LocalDate;
import java.util.*;

 class Company {
    private List<Department> departments = new ArrayList<>();

public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Cannot exceed 8 departments");
        }
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Minimum 2 departments required");
        }
        departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects across all departments.
     * @return Sum of all project budgets in the company
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(dept -> dept.getProjects().stream())
                .mapToDouble(Project::getBudgetAmount)
                .sum();
    }

    /**
     * Counts distinct employees working on production projects company-wide.
     * @return Number of employees working on production projects
     */
    public int countProductionProjectEmployees() {
        Set<Employee> employees = new HashSet<>();
        departments.stream()
                .flatMap(dept -> dept.getProjects().stream())
                .filter(ProductionProject.class::isInstance)
                .forEach(project -> employees.addAll(project.getEmployees()));
        return employees.size();
    }

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { 
        this.departments = departments; 
    }
}

 class Department {
    private String id;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

public Department() {
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) return;
        employees.add(employee);
        employee.setDepartment(this);
    }

    public void removeEmployee(Employee employee) {
        if (!employees.contains(employee)) return;
        employees.remove(employee);
        new ArrayList<>(projects).forEach(project -> project.removeEmployee(employee));
    }

    public void addProject(Project project) {
        if (projects.contains(project)) return;
        projects.add(project);
        project.setDepartment(this);
    }

    public void removeProject(Project project) {
        if (!projects.contains(project)) return;
        projects.remove(project);
        new ArrayList<>(project.getEmployees()).forEach(project::removeEmployee);
    }

    /**
     * Calculates average budget of projects in this department.
     * @return Average budget (0 if no projects)
     */
    public double calculateAverageProjectBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
                .mapToDouble(Project::getBudgetAmount)
                .average()
                .getAsDouble();
    }

    /**
     * Gets funding group types for community projects.
     * @return List of funding groups (empty if none)
     */
    public List<FundingGroup> getCommunityProjectFundingGroups() {
        return projects.stream()
                .filter(CommunityProject.class::isInstance)
                .map(p -> ((CommunityProject) p).getFundingGroup())
                .toList();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { 
        this.employees = employees; 
    }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { 
        this.projects = projects; 
    }
}

 class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private EmploymentType employmentType;
    private Department department;
    private List<Project> projects = new ArrayList<>();

    public Employee(String name, String email, String employeeId, 
                   String employeeNumber, EmploymentType employmentType) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.employmentType = employmentType;
    }

public Employee() {
    }
    public void addProject(Project project) {
        if (projects.contains(project)) return;
        if (department == null || project.getDepartment() != department) {
            throw new IllegalArgumentException("Employee/project department mismatch");
        }
        projects.add(project);
        project.internalAddEmployee(this);
    }

    public void removeProject(Project project) {
        if (!projects.contains(project)) return;
        projects.remove(project);
        project.internalRemoveEmployee(this);
    }

    // Internal bidirectional helpers
    void internalAddProject(Project project) {
        if (!projects.contains(project)) projects.add(project);
    }
    void internalRemoveProject(Project project) {
        projects.remove(project);
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    public EmploymentType getEmploymentType() { return employmentType; }
    public void setEmploymentType(EmploymentType employmentType) { this.employmentType = employmentType; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
}

public abstract class Project {
    private String title;
    private String description;
    private double budgetAmount;
    private LocalDate deadline;
    private Department department;
    private List<Employee> employees = new ArrayList<>();

public Project() {
    }
    public Project(String title, String description, double budgetAmount, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.budgetAmount = budgetAmount;
        this.deadline = deadline;
    }

    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) return;
        if (department == null || employee.getDepartment() != department) {
            throw new IllegalArgumentException("Project/employee department mismatch");
        }
        employees.add(employee);
        employee.internalAddProject(this);
    }

    public void removeEmployee(Employee employee) {
        if (!employees.contains(employee)) return;
        employees.remove(employee);
        employee.internalRemoveProject(this);
    }

    // Internal bidirectional helpers
    void internalAddEmployee(Employee employee) {
        if (!employees.contains(employee)) employees.add(employee);
    }
    void internalRemoveEmployee(Employee employee) {
        employees.remove(employee);
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudgetAmount() { return budgetAmount; }
    public void setBudgetAmount(double budgetAmount) { this.budgetAmount = budgetAmount; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
}

 class ProductionProject extends Project {
    private String siteCode;

    public ProductionProject(String title, String description, 
                            double budgetAmount, LocalDate deadline, String siteCode) {
        super(title, description, budgetAmount, deadline);
        this.siteCode = siteCode;
    }

    // Getters and Setters
public ProductionProject() {
    }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

 class ResearchProject extends Project {
    public ResearchProject(String title, String description, 
                          double budgetAmount, LocalDate deadline) {
        super(title, description, budgetAmount, deadline);
public ResearchProject() {
        }
    }
}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public EducationProject(String title, String description, 
                           double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getters and Setters
public EducationProject() {
    }
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public CommunityProject(String title, String description, 
                           double budgetAmount, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budgetAmount, deadline);
        this.fundingGroup = fundingGroup;
    }

    // Getters and Setters
public CommunityProject() {
    }
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

 enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}

 enum EmploymentType {
    TEMPORARY, PERMANENT
}
/*=== COMPILE LOG ===
2025-06-30 20:14:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample9\src\FJC.java:183: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Project() {
}
