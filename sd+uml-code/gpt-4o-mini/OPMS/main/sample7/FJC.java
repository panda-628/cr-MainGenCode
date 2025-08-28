import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a company containing multiple departments.
 */
class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Retrieve all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (departments.size() < 8) {
            departments.add(department);
        }
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget as a double.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateAverageBudget() * department.getProjects().size();
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The count of employees working on production projects.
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
     * Get the department ID.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the department ID.
     * @param id The department ID.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Get the email of the department.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the department.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Get the list of projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Add a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        projects.add(project);
        project.addDepartment(this); // Ensure back-reference
    }

    /**
     * Calculate the average budget amount of all projects in this department.
     * @return The average budget as a double.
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
     * Retrieve the funding group type of all community projects within this department.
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
 * Represents an employee in a department.
 */
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Get the type of employee.
     * @return The employee type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the type of employee.
     * @param type The employee type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the name of the employee.
     * @return The employee name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The employee name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the email of the employee.
     * @return The employee email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email of the employee.
     * @param email The employee email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the employee ID.
     * @return The employee ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Set the employee ID.
     * @param id The employee ID.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Get the employee number.
     * @return The employee number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Set the employee number.
     * @param number The employee number.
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
    private List<Employee> workingEmployees = new ArrayList<>();

    /**
     * Get the title of the project.
     * @return The project title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title of the project.
     * @param title The project title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the description of the project.
     * @return The project description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the description of the project.
     * @param description The project description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the budget of the project.
     * @return The project budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Set the budget of the project.
     * @param budget The project budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Get the deadline of the project.
     * @return The project deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Set the deadline of the project.
     * @param deadline The project deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Get the employees working on this project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    /**
     * Add an employee to the project.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

/**
 * Represents a production project with a site code.
 */
class ProductionProject extends Project {
    private String siteCode;

    /**
     * Get the site code of the production project.
     * @return The site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Set the site code of the production project.
     * @param siteCode The site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project.
 */
class ResearchProject extends Project {
    // Additional properties and methods specific to research projects can be added here.
}

/**
 * Represents an education project.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Get the funding group for the education project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group for the education project.
     * @param fundingGroup The funding group.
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
     * Get the funding group for the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Set the funding group for the community project.
     * @param fundingGroup The funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents the funding group type.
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
     * Get the name of the funding group.
     * @return The funding group name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the funding group.
     * @param name The funding group name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the type of funding group.
     * @return The funding group type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Set the type of funding group.
     * @param type The funding group type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing the type of employee.
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}
/*=== COMPILE LOG ===
2025-06-30 12:37:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\OPMS_sample7\src\FJC.java:129: 错误: 找不到符号
        project.addDepartment(this); // Ensure back-reference
               ^
  符号:   方法 addDepartment(Department)
  位置: 类型为Project的变量 project
1 个错误
=== END COMPILE LOG ===*/
