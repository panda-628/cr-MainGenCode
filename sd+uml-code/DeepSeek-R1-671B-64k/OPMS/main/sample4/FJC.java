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

    public void addDepartment(Department department) {
        if (department == null || departments.size() >= 8) return;
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * Sums the budget of each project in every department associated with this company.
     * 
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
     * Counts the number of distinct employees working on production projects across all departments.
     * Collects all employees from production projects and returns the count of unique employees.
     * 
     * @return The number of unique employees in production projects.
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
    private Company company;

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

    public void addEmployee(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        if (project != null && !projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Calculates the average budget of all projects in this department.
     * If there are no projects, returns 0.0.
     * 
     * @return The average budget of the department's projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Project project : projects) {
            sum += project.getBudget();
        }
        return sum / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in this department.
     * Iterates through all projects and collects the funding group type of each community project.
     * 
     * @return A list of FundingGroupType for each community project.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                FundingGroup fg = ((CommunityProject) project).getFundingGroup();
                if (fg != null) types.add(fg.getType());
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
        if (this.department == department) return;
        Department old = this.department;
        this.department = department;
        if (old != null) old.getEmployees().remove(this);
        if (department != null && !department.getEmployees().contains(this)) {
            department.getEmployees().add(this);
        }
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        if (project != null && !projects.contains(project)) {
            projects.add(project);
            project.addWorkingEmployee(this);
        }
    }

    public void removeProject(Project project) {
        if (projects.remove(project)) {
            project.removeWorkingEmployee(this);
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

    public void addWorkingEmployee(Employee employee) {
        if (employee != null && !workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }

    public void removeWorkingEmployee(Employee employee) {
        if (workingEmployees.remove(employee)) {
            employee.removeProject(this);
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

class ResearchProject extends Project {}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

class FundingGroup {
    private String name;
    private FundingGroupType type;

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
/*=== COMPILE LOG ===
2025-06-27 12:40:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
