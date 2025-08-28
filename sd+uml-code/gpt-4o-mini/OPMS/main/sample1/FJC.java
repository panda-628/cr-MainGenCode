import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a company that can consist of multiple departments.
 */
class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Get the list of departments in the company.
     * @return List of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget amount.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateAverageBudget() * department.getProjects().size();
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects in the company.
     * @return The count of employees.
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
     * Get the list of employees in this department.
     * @return List of employees.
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
     * Get the list of projects in this department.
     * @return List of projects.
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
        project.addDepartment(this); // Maintain bidirectional relationship
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget amount.
     */
    public double calculateAverageBudget() {
        double totalBudget = 0;
        for (Project project : projects) {
            totalBudget += project.getBudget();
        }
        return projects.isEmpty() ? 0 : totalBudget / projects.size();
    }

    /**
     * Get funding group types of all community projects in this department.
     * @return List of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                CommunityProject communityProject = (CommunityProject) project;
                fundingGroups.add(communityProject.getFundingGroup().getType());
            }
        }
        return fundingGroups;
    }
}

/**
 * Enum representing types of employees.
 */
enum EmployeeType {
    TEMPORARY, PERMANENT
}

/**
 * Represents an employee working in a department.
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

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNumber() {
        return number;
    }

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
     * Add an employee to the working employees list.
     * @param employee Employee to be added.
     */
    public void addEmployee(Employee employee) {
        workingEmployees.add(employee);
    }

    /**
     * Get the list of employees working on this project.
     * @return List of working employees.
     */
    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }
}

/**
 * Represents a production project with a site code.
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
 * Enum representing funding group types.
 */
enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED
}

/**
 * Represents a funding group associated with projects.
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
/*=== COMPILE LOG ===
2025-06-30 12:37:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\OPMS_sample1\src\FJC.java:111: 错误: 找不到符号
        project.addDepartment(this); // Maintain bidirectional relationship
               ^
  符号:   方法 addDepartment(Department)
  位置: 类型为Project的变量 project
1 个错误
=== END COMPILE LOG ===*/
