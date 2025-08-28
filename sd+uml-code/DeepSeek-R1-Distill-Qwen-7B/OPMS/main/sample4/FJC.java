package {{ Package }}; // Replace {{ Package }} with the actual package name

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments, employees, and projects.
 */
 class Company {
    private List<Department> departments;

    /**
     * Retrieves a list of departments.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds a new department.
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
        double total = 0;
        for (Department department : getDepartments()) {
            for (Project project : department.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    /**
     * Calculates the average budget of all projects in a department.
     * @param department The department to calculate for.
     * @return The average budget.
     */
    public double calculateAverageBudget(Department department) {
        int count = department.getProjects().size();
        if (count == 0) {
            return 0;
        }
        double sum = 0;
        for (Project project : department.getProjects()) {
            sum += project.getBudget();
        }
        return sum / count;
    }

    /**
     * Counts the number of employees working on production projects across all departments.
     * @return The count of employees.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : getDepartments()) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    for (Employee employee : project.getEmployees()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects in a department.
     * @param department The department to query.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects(Department department) {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project project : department.getProjects()) {
            if (project instanceof CommunityProject) {
                CommunityProject cp = (CommunityProject) project;
                types.add(cp.getFundingGroup().getType());
            }
        }
        return types;
    }
}

/**
 * Represents a department with its ID, email, and employees.
 */
 class Department {
    private String id;
    private String email;

    /**
     * Retrieves the department's ID.
     * @return The department's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the department's ID.
     * @param id The new ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the department's email.
     * @return The department's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department's email.
     * @param email The new email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        getEmployees().add(employee);
    }

    /**
     * Retrieves a list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        getProjects().add(project);
    }

    /**
     * Retrieves a list of projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return projects;
    }
}

/**
 * Represents an employee with their type, name, email, ID, and number.
 */
 class Employee {
    private String type;
    private String name;
    private String email;
    private String id;
    private String number;

    /**
     * Retrieves the employee's type.
     * @return The employee's type.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the employee's type.
     * @param type The new type.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Retrieves the employee's name.
     * @return The employee's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee's name.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the employee's email.
     * @return The employee's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee's email.
     * @param email The new email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the employee's ID.
     * @return The employee's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the employee's ID.
     * @param id The new ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the employee's number.
     * @return The employee's number.
     */
    public String.getNumber() {
        return number;
    }

    /**
     * Sets the employee's number.
     * @param number The new number.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Represents a project with a title, description, budget, and deadline.
 */
public abstract class Project {
    private double budget;
    private Date deadline;
    private String title;
    private String description;

    /**
     * Retrieves the project's budget.
     * @return The project's budget.
     */
    public abstract double getBudget();

    /**
     * Sets the project's budget.
     * @param budget The new budget.
     */
    public abstract void setBudget(double budget);

    /**
     * Retrieves the project's deadline.
     * @return The project's deadline.
     */
    public abstract Date getDeadline();

    /**
     * Sets the project's deadline.
     * @param deadline The new deadline.
     */
    public abstract void setDeadline(Date deadline);

    /**
     * Retrieves the project's title.
     * @return The project's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project's title.
     * @param title The new title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the project's description.
     * @return The project's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project's description.
     * @param description The new description.
     */
    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Represents a production project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Retrieves the project's site code.
     * @return The project's site code.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the project's site code.
     * @param siteCode The new site code.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project with no specific site code.
 */
 class ResearchProject extends Project {
    // No specific fields beyond what's in Project
}

/**
 * Represents an education project.
 */
 class EducationProject extends Project {
    // No specific fields beyond what's in Project
}

/**
 * Represents a community project.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Retrieves the project's funding group.
     * @return The project's funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the project's funding group.
     * @param fundingGroup The new funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a funding group with a name and type.
 */
public abstract class FundingGroup {
    private String name;
    private enum FundingGroupType {
        PRIVATE, GOVERNMENT,_MIXED;
    }
    private FundingGroupType type;

    /**
     * Retrieves the funding group's name.
     * @return The funding group's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the funding group's name.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the funding group's type.
     * @return The funding group's type.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the funding group's type.
     * @param type The new type.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:02:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample4\src\FJC.java:1: 错误: 需要<标识符>
package {{ Package }}; // Replace {{ Package }} with the actual package name
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample4\src\FJC.java:244: 错误: 需要<标识符>
    public String.getNumber() {
                           ^
2 个错误
=== END COMPILE LOG ===*/
