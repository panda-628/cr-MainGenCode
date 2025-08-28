import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

// Enum for EmployeeType
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

// Enum for FundingGroupType
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

// FundingGroup class
class FundingGroup {
    private String name;
    private FundingGroupType type;

    public FundingGroup(String name, FundingGroupType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

// Abstract Project class
abstract class Project {
    protected String title;
    protected String description;
    protected double budget;
    protected Date deadline;
    protected List<Employee> workingEmployees;

    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.workingEmployees = new ArrayList<>();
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

    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    public void addEmployee(Employee employee) {
        this.workingEmployees.add(employee);
        employee.addProject(this);
    }
}

// ProductionProject class extending Project
class ProductionProject extends Project {
    private String siteCode;

    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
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

// ResearchProject class extending Project
class ResearchProject extends Project {
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }
}

// EducationProject class extending Project
class EducationProject extends Project {
    private FundingGroup fundingGroup;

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

// CommunityProject class extending Project
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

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

// Employee class
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String id;
    private String number;
    private List<Project> projects;

    public Employee(EmployeeType type, String name, String email, String id, String number) {
        this.type = type;
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.projects = new ArrayList<>();
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }
}

// Department class
class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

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

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget as a double.
     */
    public double calculateAverageBudget() {
        if (this.projects.isEmpty()) {
            return 0.0;
        }
        double total = this.projects.stream().mapToDouble(Project::getBudget).sum();
        return total / this.projects.size();
    }

    /**
     * Retrieve the funding group types of all community projects in this department.
     * @return A list of FundingGroupType for community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return this.projects.stream()
                .filter(project -> project instanceof CommunityProject)
                .map(project -> {
                    CommunityProject cp = (CommunityProject) project;
                    return cp.getFundingGroup().getType();
                })
                .collect(Collectors.toList());
    }
}

// Company class
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget as a double.
     */
    public double calculateTotalBudget() {
        return this.departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The total number of employees as an int.
     */
    public int countEmployeesInProductionProjects() {
        return (int) this.departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .filter(project -> project instanceof ProductionProject)
                .flatMap(project -> ((ProductionProject) project).getWorkingEmployees().stream())
                .distinct()
                .count();
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:32:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
