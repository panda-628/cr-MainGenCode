import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a company with departments, employees, and projects.
 */
 class Company {
    private List<Department> departments;

    /**
     * Initializes a new instance of the Company class.
     */
    public Company() {
        this.departments = new ArrayList<>();
    }

    /**
     * Gets the list of departments.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The count of employees.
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
    private List<Employee> employees;
    private List<Project> projects;

    /**
     * Initializes a new instance of the Department class.
     */
    public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Gets the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the department ID.
     * @param id The department ID.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Gets the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department email.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the list of employees.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Gets the list of projects.
     * @return The list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieves the funding group type of all community projects within the department.
     * @return The list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingGroupTypes;
    }

    /**
     * Calculates the total budget of all projects in the department.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the number of employees working on production projects in the department.
     * @return The count of employees.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Project project : projects) {
            if (project instanceof ProductionProject) {
                count += project.getWorkingEmployees().size();
            }
        }
        return count;
    }
}

/**
 * Represents an employee with different types.
 */
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Initializes a new instance of the Employee class.
     */
    public Employee() {
    }

    /**
     * Gets the employee type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the employee type.
     * @param type The employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the employee name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee name.
     * @param name The employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the employee email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee email.
     * @param email The employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the employee ID.
     * @param id The employee ID.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Gets the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the employee number.
     * @param number The employee number.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Represents a project with different types.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees;

    /**
     * Initializes a new instance of the Project class.
     */
    public Project() {
        this.workingEmployees = new ArrayList<>();
    }

    /**
     * Gets the project title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project title.
     * @param title The project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the project description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project description.
     * @param description The project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the project budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the project budget.
     * @param budget The project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Gets the project deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the project deadline.
     * @param deadline The project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Gets the list of employees working on the project.
     * @return The list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

/**
 * Represents a production project with a site code.
 */
class ProductionProject extends Project {
    private String siteCode;

    /**
     * Initializes a new instance of the ProductionProject class.
     */
    public ProductionProject() {
    }

    /**
     * Gets the site code of the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the site code of the production project.
     * @param siteCode The site code.
     */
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
class EducationProject extends Project {}

/**
 * Represents a community project with a funding group.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Initializes a new instance of the CommunityProject class.
     */
    public CommunityProject() {
    }

    /**
     * Gets the funding group of the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group of the community project.
     * @param fundingGroup The funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group with a type.
 */
class FundingGroup {
    private String name;
    private FundingGroupType type;

    /**
     * Initializes a new instance of the FundingGroup class.
     */
    public FundingGroup() {
    }

    /**
     * Gets the name of the funding group.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the funding group.
     * @param name The name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the funding group.
     * @return The type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the type of the funding group.
     * @param type The type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-06-28 21:19:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
