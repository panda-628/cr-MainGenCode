import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for project types
class ProjectType {
    public static final String PRODUCTION = "PRODUCTION";
    public static final String RESEARCH = "RESEARCH";
    public static final String EDUCATION = "EDUCATION";
    public static final String COMMUNITY = "COMMUNITY";
public ProjectType() {
    }
}

// Enum for funding group types
class FundingType {
    public static final String PRIVATE = "PRIVATE";
    public static final String GOVERNMENT = "GOVERNMENT";
    public static final String MIXED = "MIXED";
public FundingType() {
    }
}

class FundingGroup {
    private String type;

public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public abstract String getType();
}

class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    @Override
    public String getType() {
        return ProjectType.PRODUCTION;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    @Override
    public String getType() {
        return ProjectType.COMMUNITY;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    @Override
    public String getType() {
        return ProjectType.EDUCATION;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }

    @Override
    public String getType() {
        return ProjectType.RESEARCH;
    }
}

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

    public void addProject(Project project) {
        this.projects.add(project);
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget of all projects.
     */
    public double averageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Project project : projects) {
            sum += project.getBudget();
        }
        return sum / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects in this department.
     * @return A list of funding group types as strings.
     */
    public List<String> getFundingGroupTypes() {
        List<String> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project.getType().equals(ProjectType.COMMUNITY)) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingTypes.add(communityProject.getFundingGroup().getType());
            }
        }
        return fundingTypes;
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

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    protected double totalBudget() {
        double sum = 0.0;
        for (Project project : projects) {
            sum += project.getBudget();
        }
        return sum;
    }
}

class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget across all departments.
     */
    public double totalBudget() {
        double sum = 0.0;
        for (Department dept : departments) {
            sum += dept.totalBudget();
        }
        return sum;
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The total number of employees in production projects.
     */
    public int countProductionEmployees() {
        int count = 0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project.getType().equals(ProjectType.PRODUCTION)) {
                    count += project.getEmployees().size();
                }
            }
        }
        return count;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:32:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
