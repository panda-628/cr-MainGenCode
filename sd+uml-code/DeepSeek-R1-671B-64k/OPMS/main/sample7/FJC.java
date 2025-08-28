import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum EmployeeType {
    TEMPORARY, PERMANENT
}

 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

 class Company {
    private final List<Department> departments = new ArrayList<>();

    /**
     * Retrieves all departments in the company.
     * @return List of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds a department to the company and establishes bidirectional relationship.
     * @param department Department to add.
     */
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Calculates the total budget of all projects across all departments.
     * @return Sum of all project budgets in the company.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts employees working on production projects across all departments.
     * @return Total count of employees in production projects.
     */
    public int countEmployeesInProductionProjects() {
        return (int) departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .filter(p -> p instanceof ProductionProject)
                .flatMap(p -> p.getWorkingEmployees().stream())
                .count();
    }
}

 class Department {
    private String ID;
    private String email;
    private Company company;
    private final List<Employee> employees = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }

    /**
     * Retrieves all employees in the department.
     * @return List of employees.
     */
    public List<Employee> getEmployees() { return employees; }

    /**
     * Adds an employee and establishes bidirectional relationship.
     * @param employee Employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Retrieves all projects in the department.
     * @return List of projects.
     */
    public List<Project> getProjects() { return projects; }

    /**
     * Adds a project and establishes bidirectional relationship.
     * @param project Project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Calculates average budget of department projects.
     * @return Average budget or 0.0 if no projects exist.
     */
    public double calculateAverageBudget() {
        return projects.isEmpty() ? 0.0 : 
            projects.stream().mapToDouble(Project::getBudget).average().getAsDouble();
    }

    /**
     * Retrieves funding types of all community projects in the department.
     * @return List of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(p -> p instanceof CommunityProject)
                .map(p -> ((CommunityProject) p).getFundingGroup().getType())
                .toList();
    }
}

 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
    private Department department;
    private final List<Project> projects = new ArrayList<>();

    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public Department getDepartment() { return department; }

    /**
     * Sets department and maintains bidirectional integrity.
     * @param department New department association.
     */
    public void setDepartment(Department department) {
        if (this.department != null) this.department.getEmployees().remove(this);
        this.department = department;
        if (department != null && !department.getEmployees().contains(this)) 
            department.getEmployees().add(this);
    }

    /**
     * Retrieves projects the employee is working on.
     * @return List of associated projects.
     */
    public List<Project> getProjects() { return projects; }

    /**
     * Joins a project and maintains bidirectional relationship.
     * @param project Project to join.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addWorkingEmployee(this);
        }
    }
}

public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private final List<Employee> workingEmployees = new ArrayList<>();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public Department getDepartment() { return department; }

    /**
     * Sets department and maintains bidirectional integrity.
     * @param department New department association.
     */
    public void setDepartment(Department department) {
        if (this.department != null) this.department.getProjects().remove(this);
        this.department = department;
        if (department != null && !department.getProjects().contains(this)) 
            department.getProjects().add(this);
    }

    /**
     * Retrieves employees working on this project.
     * @return List of associated employees.
     */
    public List<Employee> getWorkingEmployees() { return workingEmployees; }

    /**
     * Adds an employee worker and maintains bidirectional relationship.
     * @param employee Employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }
}

 class ProductionProject extends Project {
    private String siteCode;
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

 class ResearchProject extends Project {}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

 class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-27 12:33:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample7\src\FJC.java:185: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
