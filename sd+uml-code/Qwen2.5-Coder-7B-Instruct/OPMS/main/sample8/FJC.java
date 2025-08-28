import java.util.*;
import java.util.stream.Collectors;

 class Company {
    private List<Department> departments = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects in all departments of the company.
     * @return The total budget of all projects.
     */
    public double calculateTotalBudget() {
        return departments.stream()
                           .flatMap(department -> department.getProjects().stream())
                           .mapToDouble(Project::getBudget)
                           .sum();
    }

    /**
     * Counts the total number of employees working on production projects across all departments.
     * @return The total number of employees working on production projects.
     */
    public int countEmployeesInProductionProjects() {
        return departments.stream()
                           .flatMap(department -> department.getProjects().stream())
                           .filter(project -> project instanceof ProductionProject)
                           .flatMapToInt(project -> ((ProductionProject) project).getWorkingEmployees().stream().mapToInt(e -> 1))
                           .sum();
    }

    /**
     * Gets the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }
}

 class Department {
    private String ID;
    private String email;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    /**
     * Gets the ID of the department.
     * @return The ID of the department.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the department.
     * @param id The ID of the department.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Gets the email of the department.
     * @return The email of the department.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the department.
     * @param email The email of the department.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the list of employees in the department.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Gets the list of projects in the department.
     * @return The list of projects.
     */
    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    /**
     * Adds a project to the department.
     * @param project The project to be added.
     */
    public void addProject(Project project) {
        projects.add(project);
    }

    /**
     * Calculates the average budget amount of all projects in the department.
     * @return The average budget amount.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return projects.stream()
                       .mapToDouble(Project::getBudget)
                       .average()
                       .orElse(0.0);
    }

    /**
     * Retrieves the funding group type of all community projects within the department.
     * @return The list of funding group types.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        return projects.stream()
                       .filter(project -> project instanceof CommunityProject)
                       .map(project -> ((CommunityProject) project).getFundingGroup().getType())
                       .collect(Collectors.toList());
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
     * Gets the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee.
     * @param type The type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email of the employee.
     * @return The email of the employee.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the employee.
     * @param email The email of the employee.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the ID of the employee.
     * @return The ID of the employee.
     */
    public String getID() {
        return ID;
    }

    /**
     * Sets the ID of the employee.
     * @param id The ID of the employee.
     */
    public void setID(String id) {
        ID = id;
    }

    /**
     * Gets the number of the employee.
     * @return The number of the employee.
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the number of the employee.
     * @param number The number of the employee.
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
     * Gets the title of the project.
     * @return The title of the project.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the project.
     * @param title The title of the project.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the project.
     * @return The description of the project.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the project.
     * @param description The description of the project.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the budget of the project.
     * @return The budget of the project.
     */
    public double getBudget() {
        return budget;
    }

    /**
     * Sets the budget of the project.
     * @param budget The budget of the project.
     */
    public void setBudget(double budget) {
        this.budget = budget;
    }

    /**
     * Gets the deadline of the project.
     * @return The deadline of the project.
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * Sets the deadline of the project.
     * @param deadline The deadline of the project.
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * Gets the list of employees working on the project.
     * @return The list of employees.
     */
    public List<Employee> getWorkingEmployees() {
        return Collections.unmodifiableList(workingEmployees);
    }

    /**
     * Adds an employee to the project.
     * @param employee The employee to be added.
     */
    public void addWorkingEmployee(Employee employee) {
        workingEmployees.add(employee);
    }

    /**
     * Checks if a given employee is working on the project.
     * @param employee The employee to check.
     * @return True if the employee is working on the project, false otherwise.
     */
    public boolean isEmployeeWorkingOnProject(Employee employee) {
        return workingEmployees.contains(employee);
    }
}

 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Gets the site code of the production project.
     * @return The site code of the production project.
     */
    public String getSiteCode() {
        return siteCode;
    }

    /**
     * Sets the site code of the production project.
     * @param siteCode The site code of the production project.
     */
    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

 class ResearchProject extends Project {}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Gets the funding group associated with the education project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group associated with the education project.
     * @param fundingGroup The funding group.
     */
    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    /**
     * Gets the funding group associated with the community project.
     * @return The funding group.
     */
    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    /**
     * Sets the funding group associated with the community project.
     * @param fundingGroup The funding group.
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
     * Gets the name of the funding group.
     * @return The name of the funding group.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the funding group.
     * @param name The name of the funding group.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the funding group.
     * @return The type of the funding group.
     */
    public FundingGroupType getType() {
        return type;
    }

    /**
     * Sets the type of the funding group.
     * @param type The type of the funding group.
     */
    public void setType(FundingGroupType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:11:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
