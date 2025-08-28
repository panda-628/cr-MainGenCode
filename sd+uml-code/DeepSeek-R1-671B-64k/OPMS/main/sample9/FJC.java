import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Department> departments = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company by summing the budgets of all projects across all departments.
     * @return The total budget as a double value.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    /**
     * Counts the total number of distinct employees working on production projects across all departments in the company.
     * @return The total number of employees.
     */
    public int countEmployeesInProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    employees.addAll(project.getWorkingEmployees());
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public void addEmployee(Employee employee) {
        if (employee.getDepartment() != null) {
            employee.getDepartment().getEmployees().remove(employee);
        }
        employees.add(employee);
        employee.setDepartment(this);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public void addProject(Project project) {
        if (project.getDepartment() != null) {
            project.getDepartment().getProjects().remove(project);
        }
        projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Calculates the average budget of all projects in this department.
     * If there are no projects, returns 0.0.
     * @return The average budget of the department's projects.
     */
    public double calculateAverageBudget() {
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
     * Retrieves the funding group types of all community projects within this department.
     * @return A list of funding group types, which may be empty if there are no community projects or if they lack funding groups.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject cp = (CommunityProject) project;
                FundingGroup fundingGroup = cp.getFundingGroup();
                if (fundingGroup != null) {
                    types.add(fundingGroup.getType());
                }
            }
        }
        return types;
    }
}

enum EmployeeType {
    TEMPORARY, PERMANENT
}

class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;
    private Department department;
    private List<Project> projects = new ArrayList<>();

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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.getWorkingEmployees().add(this);
        }
    }

    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.getWorkingEmployees().remove(this);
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    public void setWorkingEmployees(List<Employee> workingEmployees) {
        this.workingEmployees = workingEmployees;
    }

    public void addEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.getProjects().add(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (workingEmployees.remove(employee)) {
            employee.getProjects().remove(this);
        }
    }
}

class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class ResearchProject extends Project {
    // No additional fields beyond Project
}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        if (this.fundingGroup != null) {
            this.fundingGroup.getProjects().remove(this);
        }
        this.fundingGroup = fundingGroup;
        if (fundingGroup != null) {
            fundingGroup.getProjects().add(this);
        }
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        if (this.fundingGroup != null) {
            this.fundingGroup.getProjects().remove(this);
        }
        this.fundingGroup = fundingGroup;
        if (fundingGroup != null) {
            fundingGroup.getProjects().add(this);
        }
    }
}

enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

class FundingGroup {
    private String name;
    private FundingGroupType type;
    private List<Project> projects = new ArrayList<>();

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

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
        }
    }

    public void removeProject(Project project) {
        projects.remove(project);
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:37:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
