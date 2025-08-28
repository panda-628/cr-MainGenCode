import java.util.*;

/**
 * Represents a company.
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
     * @return The total budget of all projects.
     */
    public double getTotalBudgetOfAllProjects() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }
}

/**
 * Represents a department.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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
     * Calculate the average budget of all projects in the department.
     * @return The average budget of all projects.
     */
    public double getAverageBudgetOfAllProjects() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }
}

/**
 * Represents an employee.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private String employeeNumber;
    private List<Project> projects;

public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, int employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.projects = new ArrayList<>();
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

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    /**
     * Add a project to the employee.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            if (project instanceof ProductionProject) {
                // Assuming the project is a production project, add to the department's list
                Department department = ((ProductionProject) project).getDepartment();
                if (department != null) {
                    department.getEmployees().add(this);
                }
            }
        }
    }
}

/**
 * Represents a project.
 */
 class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;

public Project() {
    }
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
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

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}

/**
 * Represents a production project.
 */
 class ProductionProject extends Project {
    private String siteCode;
    private Department department;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode, Department department) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
        this.department = department;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a research project.
 */
 class ResearchProject extends Project {
    private String researchArea;

public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, Date deadline, String researchArea) {
        super(title, description, budget, deadline);
        this.researchArea = researchArea;
    }

    public String getResearchArea() {
        return researchArea;
    }

    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }
}

/**
 * Represents an education project.
 */
 class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group.
 */
 class FundingGroup {
    private String name;
    private FundingType type;

public FundingGroup() {
    }
    public FundingGroup(String name, FundingType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundingType getType() {
        return type;
    }

    public void setType(FundingType type) {
        this.type = type;
    }
}

/**
 * Represents the type of funding group.
 */
 enum FundingType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-06-29 22:58:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
