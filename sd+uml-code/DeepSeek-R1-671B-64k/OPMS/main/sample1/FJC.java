import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

 enum EmployeeType {
    TEMPORARY, PERMANENT
}

 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

 class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}

public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public List<Employee> getWorkingEmployees() { return workingEmployees; }

    public void addWorkingEmployee(Employee employee) {
        if (department != null && !department.getEmployees().contains(employee)) {
            throw new IllegalArgumentException("Employee not part of department");
        }
        workingEmployees.add(employee);
    }

    public void removeWorkingEmployee(Employee employee) {
        workingEmployees.remove(employee);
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

 class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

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
}

 class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee employee) { employees.add(employee); }

    public void removeEmployee(Employee employee) { employees.remove(employee); }

    public List<Project> getProjects() { return projects; }

    public void addProject(Project project) {
        projects.add(project);
        project.setDepartment(this);
    }

    public void removeProject(Project project) {
        projects.remove(project);
        project.setDepartment(null);
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return Average budget as double. Returns 0.0 if no projects exist.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream().mapToDouble(Project::getBudget).sum() / projects.size();
    }

    /**
     * Retrieve funding group types of all community projects in this department.
     * @return List of FundingGroupType for valid community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(p -> p instanceof CommunityProject)
                .map(p -> (CommunityProject) p)
                .map(CommunityProject::getFundingGroup)
                .filter(Objects::nonNull)
                .map(FundingGroup::getType)
                .collect(Collectors.toList());
    }
}

 class Company {
    private List<Department> departments = new ArrayList<>();

    public List<Department> getDepartments() { return departments; }

    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Maximum 8 departments allowed");
        }
        departments.add(department);
    }

    /**
     * Calculate total budget of all projects across all departments.
     * @return Sum of all project budgets as double.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count distinct employees working on production projects company-wide.
     * @return Total number of unique employees.
     */
    public int countEmployeesInProductionProjects() {
        return (int) departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .filter(p -> p instanceof ProductionProject)
                .flatMap(p -> p.getWorkingEmployees().stream())
                .distinct()
                .count();
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:34:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:26: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
1 个错误
=== END COMPILE LOG ===*/
