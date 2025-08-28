package {{ PackageName }};

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments, employees, and projects.
 */
 class Company {
    private final List<Department> departments;

    /**
     * Constructs a company with departments.
     */
    public Company() {
        this_departures();
    }

    /**
     * Constructs a company with departments.
     */
    private void this_departures() {
        // Initialize departments as needed
    }

    /**
     * Returns the list of departments in the company.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Calculates the total budget of all projects in the company.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    /**
     * Calculates the average budget of all projects in the company.
     */
    public double calculateAverageBudget() {
        if (departments.isEmpty()) {
            return 0.0;
        }
        double total = calculateTotalBudget();
        int projectCount = 0;
        for (Department department : departments) {
            projectCount += department.getProjects().size();
        }
        return total / projectCount;
    }

    /**
     * Counts the number of employees working on production projects in the company.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Employee employee : department.getEmployees()) {
                for (Project project : employee.getProjects()) {
                    if (project instanceof ProductionProject) {
                        count++;
                        break;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects in the department.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects(final Department department) {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project project : department.getProjects()) {
            if (project instanceof CommunityProject) {
                types.add(((CommunityProject) project).getFundingGroupType());
            }
        }
        return types;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private final String id;
    private final String email;

    /**
     * Constructs a department with id and email.
     */
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    /**
     * Retrieves the department's id.
     */
    public String getID() {
        return id;
    }

    /**
     * Sets the department's id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the department's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the list of projects in the department.
     */
    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Adds a project to the department.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Retrieves the funding group type of all community projects in the department.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return this.getFundingGroupTypeCommunityProjects();
    }

    private List<Project> projects = new ArrayList<>();
}

/**
 * Represents an employee with their personal information and work details.
 */
 class Employee {
    private final String id;
    private final String name;
    private final String email;
    private final String number;
    private final EmployeeType type;

    /**
     * Constructs an employee with id, name, email, number, and type.
     */
    public Employee(String id, String name, String email, String number, EmployeeType type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.number = number;
        this.type = type;
    }

    /**
     * Retrieves the employee's id.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the employee's id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the employee's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the employee's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee's email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the employee's number.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the employee's number.
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * Retrieves the employee's type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the employee's type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Represents a project with its details.
 */
 class Project extends AbstractClass {
    private final String title;
    private final String description;
    private final double budget;
    private final Date deadline;

    /**
     * Constructs a project with title, description, budget, and deadline.
     */
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
    }

    /**
     * Retrieves the project's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project's title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the project's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project's description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the project's budget.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the project's budget.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Retrieves the project's deadline.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the project's deadline.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Adds an employee to the project.
     */
    public void addEmployee(Employee employee) {
        // Implementation to add the employee to the project
    }

    /**
     * Removes an employee from the project.
     */
    public void removeEmployee(Employee employee) {
        // Implementation to remove the employee from the project
    }
}

/**
 * Represents a funding group with a name and type.
 */
 enum FundingGroupType {
    PRIVATE;
    GOVERNMENT;
   _MIXED;

    private final String type;

    /**
     * Constructs a funding group with a type.
     */
    public FundingGroupType(String type) {
        this.type = type;
    }

    /**
     * Retrieves the funding group's type.
     */
    public String getType() {
        return type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:02:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample9\src\FJC.java:1: 错误: 需要<标识符>
package {{ PackageName }};
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample9\src\FJC.java:347: 错误: 此处不需要枚举常量
    GOVERNMENT;
    ^
2 个错误
=== END COMPILE LOG ===*/
