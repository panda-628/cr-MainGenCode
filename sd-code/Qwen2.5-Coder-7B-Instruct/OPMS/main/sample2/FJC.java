import java.util.*;

/**
 * Represents a Company which consists of multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructor to create a Company with a list of departments.
     * @param departments List of departments in the company.
     */
public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculates the total budget of all projects in the company.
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
     * Calculates the average budget of all projects within a specific department.
     * @param departmentId ID of the department.
     * @return Average budget of projects in the department.
     */
    public double calculateAverageBudget(int departmentId) {
        Department department = findDepartmentById(departmentId);
        if (department == null) {
            return 0;
        }
        return department.calculateAverageBudget();
    }

    /**
     * Counts the total number of employees working on production projects across all departments.
     * @return Total number of employees on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.countEmployeesOnProductionProjects();
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects within a specific department.
     * @param departmentId ID of the department.
     * @return List of funding group types for community projects.
     */
    public List<String> getFundingGroupTypesForCommunityProjects(int departmentId) {
        Department department = findDepartmentById(departmentId);
        if (department == null) {
            return Collections.emptyList();
        }
        return department.getFundingGroupTypesForCommunityProjects();
    }

    /**
     * Finds a department by its ID.
     * @param departmentId ID of the department.
     * @return The department if found, otherwise null.
     */
    private Department findDepartmentById(int departmentId) {
        for (Department department : departments) {
            if (department.getId() == departmentId) {
                return department;
            }
        }
        return null;
    }

    // Getters and Setters for departments
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

/**
 * Represents a Department within a company.
 */
 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    /**
     * Constructor to create a Department with an ID, email, list of employees, and list of projects.
     * @param id ID of the department.
     * @param email Email of the department.
     * @param employees List of employees working in the department.
     * @param projects List of projects handled by the department.
     */
public Department() {
    }
    public Department(int id, String email, List<Employee> employees, List<Project> projects) {
        this.id = id;
        this.email = email;
        this.employees = employees;
        this.projects = projects;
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

    /**
     * Calculates the average budget of all projects within the department.
     * @return Average budget of projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Counts the total number of employees working on production projects within the department.
     * @return Total number of employees on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        int count = 0;
        for (Employee employee : employees) {
            for (Project project : projects) {
                if (project instanceof ProductionProject && project.getEmployees().contains(employee)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects within the department.
     * @return List of funding group types for community projects.
     */
    public List<String> getFundingGroupTypesForCommunityProjects() {
        List<String> fundingGroupTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroupTypes.add(((CommunityProject) project).getFundingGroupType());
            }
        }
        return fundingGroupTypes;
    }

    // Getters and Setters for id, email, employees, and projects
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

/**
 * Represents an Employee working on projects.
 */
 class Employee {
    private String name;
    private String email;
    private int employeeId;
    private String employeeNumber;
    private List<Project> projects;

    /**
     * Constructor to create an Employee with name, email, ID, number, and list of projects.
     * @param name Name of the employee.
     * @param email Email of the employee.
     * @param employeeId ID of the employee.
     * @param employeeNumber Number of the employee.
     * @param projects List of projects the employee is working on.
     */
public Employee() {
    }
    public Employee(String name, String email, int employeeId, String employeeNumber, List<Project> projects) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.projects = projects;
    }

    // Getters and Setters for name, email, employeeId, employeeNumber, and projects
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

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

/**
 * Represents a Project that can be of different types.
 */
public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> employees;

    /**
     * Constructor to create a Project with title, description, budget, deadline, and list of employees.
     * @param title Title of the project.
     * @param description Description of the project.
     * @param budget Budget amount of the project.
     * @param deadline Deadline of the project.
     * @param employees List of employees working on the project.
     */
public Project() {
    }
    public Project(String title, String description, double budget, Date deadline, List<Employee> employees) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = employees;
    }

    // Getters and Setters for title, description, budget, deadline, and employees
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a Production Project with a site code.
 */
 class ProductionProject extends Project {
    private String siteCode;

    /**
     * Constructor to create a Production Project with title, description, budget, deadline, list of employees, and site code.
     * @param title Title of the project.
     * @param description Description of the project.
     * @param budget Budget amount of the project.
     * @param deadline Deadline of the project.
     * @param employees List of employees working on the project.
     * @param siteCode Site code of the production project.
     */
public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, List<Employee> employees, String siteCode) {
        super(title, description, budget, deadline, employees);
        this.siteCode = siteCode;
    }

    // Getter and Setter for siteCode
    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

/**
 * Represents a Research Project.
 */
 class ResearchProject extends Project {
    // No additional fields or methods specific to ResearchProject
public ResearchProject() {
    }
}

/**
 * Represents an Education Project associated with a funding group.
 */
 class EducationProject extends Project {
    private String fundingGroup;

    /**
     * Constructor to create an Education Project with title, description, budget, deadline, list of employees, and funding group.
     * @param title Title of the project.
     * @param description Description of the project.
     * @param budget Budget amount of the project.
     * @param deadline Deadline of the project.
     * @param employees List of employees working on the project.
     * @param fundingGroup Funding group type of the education project.
     */
public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, List<Employee> employees, String fundingGroup) {
        super(title, description, budget, deadline, employees);
        this.fundingGroup = fundingGroup;
    }

    // Getter and Setter for fundingGroup
    public String getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

/**
 * Represents a Community Project associated with a funding group.
 */
 class CommunityProject extends Project {
    private String fundingGroup;

    /**
     * Constructor to create a Community Project with title, description, budget, deadline, list of employees, and funding group.
     * @param title Title of the project.
     * @param description Description of the project.
     * @param budget Budget amount of the project.
     * @param deadline Deadline of the project.
     * @param employees List of employees working on the project.
     * @param fundingGroup Funding group type of the community project.
     */
public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, List<Employee> employees, String fundingGroup) {
        super(title, description, budget, deadline, employees);
        this.fundingGroup = fundingGroup;
    }

    // Getter and Setter for fundingGroup
    public String getFundingGroupType() {
        return fundingGroup;
    }

    public void setFundingGroupType(String fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample2\src\FJC.java:273: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample2\src\FJC.java:371: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
 class ResearchProject extends Project {
 ^
  需要: String,String,double,Date,List<Employee>
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
public ResearchProject() {
}
