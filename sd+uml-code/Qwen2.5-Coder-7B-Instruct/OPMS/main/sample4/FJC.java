import java.util.*;

/**
 * Represents a company comprised of departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Retrieves a list of all departments in the company.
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
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in all departments of the company.
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the total number of employees working on production projects across all departments in the company.
     * @return Total number of employees in production projects.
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
 * Represents a department in the company.
 */
 class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Retrieves the ID of the department.
     * @return The ID of the department.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the department.
     * @param id The ID to set.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Retrieves the email of the department.
     * @return The email of the department.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the department.
     * @param email The email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves a list of employees in the department.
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
     * Retrieves a list of projects in the department.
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
     * @return Average budget of all projects.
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
     * Retrieves a list of funding group types for all community projects in the department.
     * @return List of funding group types.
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
     * @return Total budget of all projects.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return totalBudget;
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
     * Retrieves the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee.
     * @param type The type to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Retrieves the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the email of the employee.
     * @return The email of the employee.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the employee.
     * @param email The email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the ID of the employee.
     * @return The ID of the employee.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the employee.
     * @param id The ID to set.
     */
    public void setID(String id) {
        this.ID = id;
    }

    /**
     * Retrieves the number of the employee.
     * @return The number of the employee.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the number of the employee.
     * @param number The number to set.
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

/**
 * Represents a project in a department.
 */
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;

    /**
     * Retrieves the title of the project.
     * @return The title of the project.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the project.
     * @param title The title to set.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the description of the project.
     * @return The description of the project.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the project.
     * @param description The description to set.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the budget of the project.
     * @return The budget of the project.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the budget of the project.
     * @param budget The budget to set.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Retrieves the deadline of the project.
     * @return The deadline of the project.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the deadline of the project.
     * @param deadline The deadline to set.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}

/**
 * Represents a production project in a department.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Retrieves the site code of the production project.
     * @return The site code of the production project.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the site code of the production project.
     * @param siteCode The site code to set.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a research project in a department.
 */
 class ResearchProject extends Project {}

/**
 * Represents an education project in a department.
 */
 class EducationProject extends Project {}

/**
 * Represents a community project in a department.
 */
 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Retrieves the funding group of the community project.
     * @return The funding group of the community project.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group of the community project.
     * @param fundingGroup The funding group to set.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents the type of funding group.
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
     * Retrieves the name of the funding group.
     * @return The name of the funding group.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the funding group.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the type of the funding group.
     * @return The type of the funding group.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the type of the funding group.
     * @param type The type to set.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:169: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:179: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:187: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample4\src\FJC.java:44: 错误: 找不到符号
            count += department.countEmployeesInProductionProjects();
                               ^
  符号:   方法 countEmployeesInProductionProjects()
  位置: 类型为Department的变量 department
4 个错误
=== END COMPILE LOG ===*/
