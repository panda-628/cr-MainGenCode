import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

 class Company {
    private List<Department> departments = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("A company can have at most 8 departments.");
        }
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The sum of the budget amounts of all projects in all departments.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                .flatMap(d -> d.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts the number of unique employees working on production projects across all departments in the company.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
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

    public List<Project> getProjects() {
        return projects;
    }

    public void addEmployee(Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment() != this) {
            employee.getDepartment().removeEmployee(employee);
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setDepartment(null);
    }

    public void addProject(Project project) {
        if (project.getDepartment() != null && project.getDepartment() != this) {
            project.getDepartment().removeProject(project);
        }
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    public void removeProject(Project project) {
        projects.remove(project);
        project.setDepartment(null);
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget of projects, or 0.0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double sum = projects.stream().mapToDouble(Project::getBudget).sum();
        return sum / projects.size();
    }

    /**
     * Retrieves the funding group types of all community projects in this department.
     * @return A list of funding group types from all community projects in the department.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                .filter(p -> p instanceof CommunityProject)
                .map(p -> (CommunityProject) p)
                .map(CommunityProject::getFundingGroup)
                .map(FundingGroup::getType)
                .collect(Collectors.toList());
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
    private List<Project> workingProjects = new ArrayList<>();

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
        if (this.department != null) {
            this.department.getEmployees().remove(this);
        }
        this.department = department;
        if (department != null && !department.getEmployees().contains(this)) {
            department.getEmployees().add(this);
        }
    }

    public List<Project> getWorkingProjects() {
        return workingProjects;
    }

    public void addProject(Project project) {
        if (!workingProjects.contains(project)) {
            workingProjects.add(project);
            project.addWorkingEmployee(this);
        }
    }

    public void removeProject(Project project) {
        workingProjects.remove(project);
        project.removeWorkingEmployee(this);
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
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }

    public void removeWorkingEmployee(Employee employee) {
        workingEmployees.remove(employee);
        employee.removeProject(this);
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
}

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
2025-06-27 12:37:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
