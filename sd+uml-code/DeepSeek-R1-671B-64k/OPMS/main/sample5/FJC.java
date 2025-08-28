import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

 class Company {
    private List<Department> departments = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Cannot exceed maximum of 8 departments");
        }
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * @return Sum of budgets from all projects in all departments
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts unique employees working on production projects across all departments.
     * @return Total count of distinct employees in production projects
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

class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public String getID() { return ID; }
    public void setID(String id) { this.ID = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public List<Project> getProjects() { return projects; }
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates average budget of projects in this department.
     * @return Average budget, or 0.0 if no projects exist
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Retrieves funding group types of all community projects.
     * @return List of funding group types for community projects
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(p -> p instanceof CommunityProject)
                .map(p -> ((CommunityProject) p).getFundingGroup().getType())
                .collect(Collectors.toList());
    }
}

enum EmployeeType { TEMPORARY, PERMANENT }

class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
    private List<Project> projects = new ArrayList<>();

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
    
    public List<Project> getProjects() { return projects; }
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }
}

abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees = new ArrayList<>();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    
    public List<Employee> getWorkingEmployees() { return workingEmployees; }
    public void addEmployee(Employee employee) {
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
2025-06-27 12:39:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
