import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a company consisting of multiple departments.
 */
class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Retrieve the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The sum of the budget amounts of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateAverageBudget() * department.getProjects().size();
        }
        return totalBudget;
    }

    /**
     * Count the number of employees working on production projects across all departments.
     * @return The total number of employees in production projects.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getWorkingEmployees().size();
                }
            }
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

    /**
     * Retrieve the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the department ID.
     * @param id The ID to set.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Retrieve the department email.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the department email.
     * @param email The email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieve the list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Retrieve the list of projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Add a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.setDepartment(this); // Maintain bidirectional relationship
    }

    /**
     * Calculate the average budget amount of all projects in the department.
     * @return The average budget of projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0;
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects within the department.
     * @return A list of funding group types for community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingTypes.add(((CommunityProject) project).getFundingGroup().getType());
            }
        }
        return fundingTypes;
    }
}

/**
 * Enum representing different types of employees.
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

/**
 * Represents an employee of the department.
 */
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Retrieve the employee type.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the employee type.
     * @param type The type to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Retrieve the employee name.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the employee name.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieve the employee email.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the employee email.
     * @param email The email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieve the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the employee ID.
     * @param id The ID to set.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Retrieve the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Set the employee number.
     * @param number The number to set.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Abstract class representing a project.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    protected Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    /**
     * Retrieve the project title.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the project title.
     * @param title The title to set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieve the project description.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the project description.
     * @param description The description to set.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieve the project budget.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Set the project budget.
     * @param budget The budget to set.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Retrieve the project deadline.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Set the project deadline.
     * @param deadline The deadline to set.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Retrieve the list of employees working on the project.
     * @return A list of employees working on this project.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Set the department this project belongs to.
     * @param department The department to set.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a production project with a site code.
 */
class ProductionProject extends Project {
    private String siteCode;

    /**
     * Retrieve the site code for the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Set the site code for the production project.
     * @param siteCode The site code to set.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
class ResearchProject extends Project {
}

/**
 * Represents an education project.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Retrieve the funding group associated with the education project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group for the education project.
     * @param fundingGroup The funding group to set.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a community project.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Retrieve the funding group associated with the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group for the community project.
     * @param fundingGroup The funding group to set.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Enum representing types of funding groups.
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

    /**
     * Retrieve the name of the funding group.
     * @return The name of the funding group.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the funding group.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieve the type of the funding group.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Set the type of the funding group.
     * @param type The type to set.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-30 12:48:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
