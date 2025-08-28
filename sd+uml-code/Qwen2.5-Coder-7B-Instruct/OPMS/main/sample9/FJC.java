import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Returns a list of departments.
     * @return List of departments
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    /**
     * Adds a department to the company.
     * @param department Department to add
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in all departments.
     * @return Total budget
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.calculateTotalBudget();
        }
        return totalBudget;
    }

    /**
     * Counts the total number of employees working on production projects across all departments.
     * @return Number of employees
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesInProductionProjects();
        }
        return count;
    }
}

class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Returns the department ID.
     * @return Department ID
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the department ID.
     * @param id Department ID
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Returns the department email.
     * @return Department email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the department email.
     * @param email Department email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a list of employees in the department.
     * @return List of employees
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Adds an employee to the department.
     * @param employee Employee to add
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Returns a list of projects in the department.
     * @return List of projects
     */
    public List<Project> getProjects() {
        return new ArrayList<>(projects);
    }

    /**
     * Adds a project to the department.
     * @param project Project to add
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return Average budget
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
     * @return List of funding group types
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
     * @return Total budget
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
     * @return Number of employees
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

enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String ID;
    private String number;

    /**
     * Returns the employee type.
     * @return Employee type
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the employee type.
     * @param type Employee type
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Returns the employee name.
     * @return Employee name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee name.
     * @param name Employee name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the employee email.
     * @return Employee email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the employee email.
     * @param email Employee email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the employee ID.
     * @return Employee ID
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the employee ID.
     * @param id Employee ID
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Returns the employee number.
     * @return Employee number
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the employee number.
     * @param number Employee number
     */
    public void setNumber(String number) {
        this.number = number;
    }
}

abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees = new ArrayList<>();

    /**
     * Returns the project title.
     * @return Project title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the project title.
     * @param title Project title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the project description.
     * @return Project description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the project description.
     * @param description Project description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the project budget.
     * @return Project budget
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the project budget.
     * @param budget Project budget
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Returns the project deadline.
     * @return Project deadline
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the project deadline.
     * @param deadline Project deadline
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Returns a list of employees working on the project.
     * @return List of employees
     */
    public List<Employee> getWorkingEmployees() {
        return new ArrayList<>(workingEmployees);
    }

    /**
     * Adds an employee to the project.
     * @param employee Employee to add
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }
}

class ProductionProject extends Project {
    private String siteCode;

    /**
     * Returns the production site code.
     * @return Production site code
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the production site code.
     * @param siteCode Production site code
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

class ResearchProject extends Project {}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Returns the funding group associated with the education project.
     * @return Funding group
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group associated with the education project.
     * @param fundingGroup Funding group
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Returns the funding group associated with the community project.
     * @return Funding group
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group associated with the community project.
     * @param fundingGroup Funding group
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

class FundingGroup {
    private String name;
    private FundingGroupType type;

    /**
     * Returns the funding group name.
     * @return Funding group name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the funding group name.
     * @param name Funding group name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the funding group type.
     * @return Funding group type
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the funding group type.
     * @param type Funding group type
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:10:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
