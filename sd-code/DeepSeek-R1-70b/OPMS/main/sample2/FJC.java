import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// ProjectType enumeration
enum ProjectType {
    PRODUCTION, RESEARCH, EDUCATION, COMMUNITY
}

// FundingGroup class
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

// Project class
class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private ProjectType projectType;
    private String siteCode;
    private FundingGroup fundingGroup;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, Date deadline, ProjectType projectType) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.projectType = projectType;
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

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public ProjectType getProjectType() {
        return projectType;
    }

    public void setProjectType(ProjectType projectType) {
        this.projectType = projectType;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public boolean isProduction() {
        return projectType == ProjectType.PRODUCTION;
    }

    public boolean isCommunity() {
        return projectType == ProjectType.COMMUNITY;
    }
}

// Employee abstract class with subclasses
abstract class Employee {
    private String name;
    private String email;
    private String id;
    private String employeeNumber;

public Employee() {
    }
    public Employee(String name, String email, String id, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.id = id;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }
}

class TemporaryEmployee extends Employee {
public TemporaryEmployee() {
    }
    public TemporaryEmployee(String name, String email, String id, String employeeNumber) {
        super(name, email, id, employeeNumber);
    }
}

class PermanentEmployee extends Employee {
public PermanentEmployee() {
    }
    public PermanentEmployee(String name, String email, String id, String employeeNumber) {
        super(name, email, id, employeeNumber);
    }
}

// Department class
class Department {
    private String id;
    private String email;
    private List<Project> projects;

public Department() {
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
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

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget, or 0 if there are no projects.
     */
    public double getAverageBudget() {
        List<Project> projects = getProjects();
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
     * Retrieve the funding group types of all community projects in this department.
     * @return A list of funding group types (Strings) for community projects.
     */
    public List<String> getCommunityFundingTypes() {
        List<String> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project.isCommunity()) {
                FundingGroup fg = project.getFundingGroup();
                if (fg != null) {
                    fundingTypes.add(fg.getType());
                }
            }
        }
        return fundingTypes;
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

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget as a double.
     */
    public double getTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                total += proj.getBudget();
            }
        }
        return total;
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The number of employees as an int.
     */
    public int countProductionEmployees() {
        int count = 0;
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                if (proj.isProduction()) {
                    count += proj.getEmployees().size();
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // Example usage:
        Company company = new Company();
        Department dept = new Department("D1", "dept1@company.com");
        Project project = new Project("Project1", "Description1", 100000.0, new Date(), ProjectType.PRODUCTION);
        project.setSiteCode("SC1");
        Employee emp = new PermanentEmployee("John Doe", "john@company.com", "E1", "1234");
        project.addEmployee(emp);
        dept.addProject(project);
        company.addDepartment(dept);
        
        System.out.println("Total Budget: " + company.getTotalBudget());
        System.out.println("Average Budget: " + dept.getAverageBudget());
        System.out.println("Production Employees: " + company.countProductionEmployees());
        System.out.println("Community Funding Types: " + dept.getCommunityFundingTypes());
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:28:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
