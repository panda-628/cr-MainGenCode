import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private final List<Department> departments = new ArrayList<>();

    /**
     * Retrieves a copy of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    /**
     * Adds a department to the company if maximum capacity not reached.
     * @param department Department to add
     * @throws IllegalStateException if trying to exceed 8 departments
     */
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Maximum of 8 departments exceeded");
        }
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects across all departments.
     * @return Sum of budgets of all projects in the company.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts unique employees working on production projects company-wide.
     * @return Number of unique employees in production projects.
     */
    public int countEmployeesInProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        departments.forEach(d -> d.getProjects().stream()
                .filter(p -> p instanceof ProductionProject)
                .flatMap(p -> p.getWorkingEmployees().stream())
                .forEach(employees::add));
        return employees.size();
    }
}

 class Department {
    private String ID;
    private String email;
    private final List<Employee> employees = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    /**
     * Retrieves a copy of employees in the department.
     * @return List of employees.
     */
    public List<Employee> getEmployees() { return new ArrayList<>(employees); }

    /**
     * Adds an employee to the department.
     * @param employee Employee to add.
     */
    public void addEmployee(Employee employee) { employees.add(employee); }

    /**
     * Retrieves a copy of projects in the department.
     * @return List of projects.
     */
    public List<Project> getProjects() { return new ArrayList<>(projects); }

    /**
     * Adds a project to the department.
     * @param project Project to add.
     */
    public void addProject(Project project) { projects.add(project); }

    /**
     * Calculates average budget of projects in the department.
     * @return Average budget, or 0.0 if no projects exist.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Retrieves funding group types of all community projects in the department.
     * @return List of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project p : projects) {
            if (p instanceof CommunityProject) {
                types.add(((CommunityProject) p).getFundingGroup().getType());
            }
        }
        return types;
    }
}

 enum EmployeeType { TEMPORARY, PERMANENT }

 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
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

    /**
     * Retrieves projects associated with this employee.
     * @return List of projects.
     */
    public List<Project> getProjects() { return new ArrayList<>(projects); }

    /**
     * Adds a project to the employee and maintains bidirectional relationship.
     * @param project Project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }

    /**
     * Removes a project from the employee and updates bidirectional relationship.
     * @param project Project to remove.
     */
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.removeEmployee(this);
        }
    }
}

public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private final List<Employee> workingEmployees = new ArrayList<>();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    /**
     * Retrieves employees working on this project.
     * @return Unmodifiable list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Adds an employee to the project and maintains bidirectional relationship.
     * @param employee Employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }

    /**
     * Removes an employee from the project and updates bidirectional relationship.
     * @param employee Employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (workingEmployees.remove(employee)) {
            employee.removeProject(this);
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

 enum FundingGroupType { PRIVATE, GOVERNMENT, MIXED }

 class FundingGroup {
    private String name;
    private FundingGroupType type;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-27 12:33:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample2\src\FJC.java:167: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
