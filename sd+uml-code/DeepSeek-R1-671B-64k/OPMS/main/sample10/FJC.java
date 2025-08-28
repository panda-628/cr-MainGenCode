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
            throw new IllegalStateException("Maximum of 8 departments allowed");
        }
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * Iterates through all departments and sums budgets of their projects.
     * @return Sum of all project budgets in the company
     */
    public double calculateTotalBudget() {
        return departments.stream()
            .flatMap(d -> d.getProjects().stream())
            .mapToDouble(Project::getBudget)
            .sum();
    }

    /**
     * Count employees working on production projects across all departments.
     * @return Number of distinct employees working on production projects
     */
    public int countEmployeesInProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project p : dept.getProjects()) {
                if (p instanceof ProductionProject) {
                    employees.addAll(p.getWorkingEmployees());
                }
            }
        }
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
    public List<Project> getProjects() { return new ArrayList<>(projects); }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Calculate average budget of department's projects
     * @return Average budget or 0.0 if no projects
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        return projects.stream()
            .mapToDouble(Project::getBudget)
            .average()
            .orElse(0.0);
    }

    /**
     * Get funding group types of community projects in this department
     * @return List of funding group types
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project p : projects) {
            if (p instanceof CommunityProject) {
                FundingGroup fg = ((CommunityProject) p).getFundingGroup();
                if (fg != null) types.add(fg.getType());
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
    private Department department;

    // Getters and setters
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
    public void setDepartment(Department newDept) {
        if (department == newDept) return;
        Department old = department;
        department = newDept;
        if (old != null) old.getEmployees().remove(this);
        if (newDept != null && !newDept.getEmployees().contains(this)) {
            newDept.getEmployees().add(this);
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

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department newDept) {
        if (department == newDept) return;
        Department old = department;
        department = newDept;
        if (old != null) old.getProjects().remove(this);
        if (newDept != null && !newDept.getProjects().contains(this)) {
            newDept.getProjects().add(this);
        }
    }

    public List<Employee> getWorkingEmployees() { return new ArrayList<>(workingEmployees); }
    public void addWorkingEmployee(Employee e) {
        if (department == null) throw new IllegalStateException("Project not in department");
        if (!department.getEmployees().contains(e)) {
            throw new IllegalArgumentException("Employee not in project's department");
        }
        if (!workingEmployees.contains(e)) workingEmployees.add(e);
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
    public void setFundingGroup(FundingGroup fg) {
        if (fg == null) throw new IllegalArgumentException("Funding group required");
        this.fundingGroup = fg;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fg) {
        if (fg == null) throw new IllegalArgumentException("Funding group required");
        this.fundingGroup = fg;
    }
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
2025-06-27 12:38:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
