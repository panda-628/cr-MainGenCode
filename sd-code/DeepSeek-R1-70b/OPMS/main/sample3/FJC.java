import java.util.*;
import java.util.Date;

// Define enums
enum ProjectType {
    PRODUCTION, RESEARCH, EDUCATION, COMMUNITY
}

enum FundingType {
    PRIVATE, GOVERNMENT, MIXED
}

enum EmployeeType {
    TEMPORARY, PERMANENT
}

class FundingGroup {
    private FundingType type;

public FundingGroup() {
    }
    public FundingGroup(FundingType type) {
        this.type = type;
    }

    public FundingType getType() {
        return type;
    }

    public void setType(FundingType type) {
        this.type = type;
    }
}

class Employee {
    private String name;
    private String email;
    private String id;
    private String number;
    private EmployeeType type;
    private List<Project> projects;

public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, String id, String number, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.type = type;
        this.projects = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public void addProject(Project project) {
        if (!this.projects.contains(project)) {
            this.projects.add(project);
            project.addEmployee(this);
        }
    }

    public void removeProject(Project project) {
        if (this.projects.contains(project)) {
            this.projects.remove(project);
            project.removeEmployee(this);
        }
    }
}

class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private ProjectType type;
    private FundingGroup fundingGroup;
    private String siteCode;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
        this.fundingGroup = null;
        this.siteCode = null;
    }
    public Project(String title, String description, double budget, Date deadline, ProjectType type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.employees = new ArrayList<>();
        this.fundingGroup = null;
        this.siteCode = null;

        if (type == ProjectType.EDUCATION || type == ProjectType.COMMUNITY) {
            throw new IllegalArgumentException("Funding group must be provided for EDUCATION and COMMUNITY projects.");
        }
    }

    public Project(String title, String description, double budget, Date deadline, ProjectType type, FundingGroup fundingGroup) {
        this(title, description, budget, deadline, type);
        this.fundingGroup = fundingGroup;
    }

    public Project(String title, String description, double budget, Date deadline, ProjectType type, String siteCode) {
        this(title, description, budget, deadline, type);
        this.siteCode = siteCode;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public ProjectType getType() { return type; }
    public void setType(ProjectType type) { this.type = type; }
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            emp.addProject(this);
        }
    }

    public void removeEmployee(Employee emp) {
        if (this.employees.contains(emp)) {
            this.employees.remove(emp);
            emp.removeProject(this);
        }
    }
}

class Department {
    private String id;
    private String email;
    private List<Project> projects;
    private List<Employee> employees;

public Department() {
        this.projects = new ArrayList<>();
        this.employees = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.projects = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void addProject(Project project) {
        if (!this.projects.contains(project)) {
            this.projects.add(project);
        }
    }

    public void removeProject(Project project) {
        if (this.projects.contains(project)) {
            this.projects.remove(project);
        }
    }

    public void addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
        }
    }

    public void removeEmployee(Employee emp) {
        if (this.employees.contains(emp)) {
            this.employees.remove(emp);
        }
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget.
     */
    public double averageBudget() {
        List<Project> projects = getProjects();
        if (projects.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Project proj : projects) {
            sum += proj.getBudget();
        }
        return sum / projects.size();
    }

    /**
     * Retrieve the funding group types of all community projects in this department.
     * @return A list of FundingType for each community project.
     */
    public List<FundingType> fundingGroupTypes() {
        List<FundingType> types = new ArrayList<>();
        for (Project proj : getProjects()) {
            if (proj.getType() == ProjectType.COMMUNITY) {
                FundingGroup fg = proj.getFundingGroup();
                if (fg != null) {
                    types.add(fg.getType());
                }
            }
        }
        return types;
    }
}

class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    // Getters and setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public void addDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            this.departments.add(dept);
        }
    }

    public void removeDepartment(Department dept) {
        if (this.departments.contains(dept)) {
            this.departments.remove(dept);
        }
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget.
     */
    public double totalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                total += proj.getBudget();
            }
        }
        return total;
    }

    /**
     * Count the number of unique employees working on production projects across all departments.
     * @return The count of such employees.
     */
    public int countProductionEmployees() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                if (proj.getType() == ProjectType.PRODUCTION) {
                    employees.addAll(proj.getEmployees());
                }
            }
        }
        return employees.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:31:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
