import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Department> departments = new ArrayList<>();

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalArgumentException("Maximum of 8 departments allowed");
        }
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects across all departments in the company.
     * @return Sum of budgets of all projects in the company
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Count the number of distinct employees working on production projects across all departments.
     * @return Total count of employees in production projects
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
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public List<Employee> getEmployees() { return new ArrayList<>(employees); }
    
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }
    
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee.getDepartment() == this) {
            employee.setDepartment(null);
        }
    }
    
    public List<Project> getProjects() { return new ArrayList<>(projects); }
    
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }
    
    public void removeProject(Project project) {
        projects.remove(project);
        if (project.getDepartment() == this) {
            project.setDepartment(null);
        }
    }

    /**
     * Calculate the average budget of projects in the department.
     * @return Average budget or 0.0 if no projects exist
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
                .mapToDouble(Project::getBudget)
                .average()
                .orElse(0.0);
    }

    /**
     * Get funding group types of all community projects in the department.
     * @return List of funding group types
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        projects.stream()
                .filter(p -> p instanceof CommunityProject)
                .map(p -> ((CommunityProject) p).getFundingGroup().getType())
                .forEach(types::add);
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
    private Department department;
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
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        if (this.department == department) return;
        Department previous = this.department;
        this.department = department;
        if (previous != null) previous.getEmployees().remove(this);
        if (department != null && !department.getEmployees().contains(this)) 
            department.getEmployees().add(this);
    }
    
    public List<Project> getProjects() { return new ArrayList<>(projects); }
    
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addEmployee(this);
        }
    }
    
    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.removeEmployee(this);
        }
    }
}

abstract class Project {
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
    public void setDepartment(Department department) {
        if (this.department == department) return;
        Department previous = this.department;
        this.department = department;
        if (previous != null) previous.getProjects().remove(this);
        if (department != null && !department.getProjects().contains(this)) 
            department.getProjects().add(this);
    }
    
    public List<Employee> getWorkingEmployees() { return new ArrayList<>(workingEmployees); }
    
    public void addEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }
    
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
2025-06-27 12:37:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
