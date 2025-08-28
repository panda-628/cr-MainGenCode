import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a company containing multiple departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Retrieves the list of departments in the company.
     * @return List of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        if (departments.size() < 8) {
            departments.add(department);
        } else {
            throw new IllegalStateException("Cannot add more than 8 departments.");
        }
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateAverageBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the total number of employees working on production projects across all departments.
     * @return Number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesInProductionProjects();
        }
        return count;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public String getID() {
        return ID;
    }

    public void setID(String id) {
        this.ID = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the list of employees in the department.
     * @return List of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Retrieves the list of projects in the department.
     * @return List of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Adds a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return Average budget of projects.
     */
    public double calculateAverageBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return projects.isEmpty() ? 0 : totalBudget / projects.size();
    }

    /**
     * Counts the number of employees working on production projects.
     * @return Number of employees on production projects.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getWorkingEmployees().size(); // Assuming this method exists
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects within the department.
     * @return List of funding group types for community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroupTypes.add(communityProject.getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }
}

/**
 * Represents an employee in a department.
 */
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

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

    public void setID(String id) {
        this.ID = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Abstract base class for projects.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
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

    /**
     * Retrieves the list of employees working on this project.
     * @return List of working employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

/**
 * Represents a production project.
 */
class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
class ResearchProject extends Project {}

/**
 * Represents an education project.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents types of funding groups.
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Represents a funding group.
 */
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

/**
 * Represents the different types of employees.
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}
/*=== COMPILE LOG ===
2025-06-30 12:48:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
