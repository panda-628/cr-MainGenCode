import java.util.*;

 class Main {
    public static void main(String[] args) {
        // Example usage can be added here if needed
    }
}

class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            department.setCompany(this);
        }
    }

    /**
     * Retrieves all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget amount.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                totalBudget += project.getBudget();
            }
        }
        return totalBudget;
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The total number of employees working on production projects.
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

class Department {
    private String ID;
    private String email;
    private Company company;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Sets the ID of the department.
     * @param ID The department ID.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Retrieves the ID of the department.
     * @return The department ID.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the email of the department.
     * @param email The department email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retrieves the email of the department.
     * @return The department email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Retrieves all employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    /**
     * Retrieves all projects in the department.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Calculates the average budget of all projects in the department.
     * @return The average budget amount.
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
     * Retrieves the funding group types of all community projects in the department.
     * @return A list of funding group types.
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

    // Back-reference to the company
    void setCompany(Company company) {
        this.company = company;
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
    private Department department;
    private List<Project> projects = new ArrayList<>();

    // Getters and setters for all fields
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    /**
     * Adds a project to the employee's list of projects.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.addWorkingEmployee(this);
        }
    }

    /**
     * Retrieves all projects the employee is working on.
     * @return A list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    // Back-reference to the department
    void setDepartment(Department department) {
        this.department = department;
    }
}

abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private Department department;
    private List<Employee> workingEmployees = new ArrayList<>();

    // Getters and setters for all fields
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    /**
     * Adds an employee to the project's list of working employees.
     * @param employee The employee to add.
     */
    public void addWorkingEmployee(Employee employee) {
        if (!workingEmployees.contains(employee)) {
            workingEmployees.add(employee);
            employee.addProject(this);
        }
    }

    /**
     * Retrieves all employees working on the project.
     * @return A list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    // Back-reference to the department
    void setDepartment(Department department) {
        this.department = department;
    }
}

class ProductionProject extends Project {
    private String siteCode;

    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

class ResearchProject extends Project {}

class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

class FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-07-02 15:28:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
