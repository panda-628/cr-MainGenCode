import java.util.*;

 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public Department getDepartment(String id) {
        return departments.stream().filter(d -> d.getId().equals(id)).findFirst();
    }

    public String getDepartmentId() {
        return departments.stream().map(Department::getId).collect(Collectors.toList());
    }

    public String getDepartmentEmail() {
        return departments.stream().map(Department::getEmail).collect(Collectors.toList());
    }
}

 class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee getEmployee(String id) {
        return employees.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

 class Employee {
    private String name;
    private String email;
    private String id;
    private int number;
    private boolean status;
    private Set<Project> projects;

public Employee() {
        this.projects = new HashSet<>();
    }
    public Employee(String name, String email, String id, int number, boolean status) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.status = status;
        this.projects = new HashSet<>();
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public Set<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public void removeProject(Project project) {
        projects.remove(project);
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String.getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public boolean getStatus() {
        return status;
    }
}

 class Project {
    private String type;
    private String siteCode;
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private FundingGroup fundingGroup;

public Project() {
        this.fundingGroup = null;
    }
    public Project(String type, String siteCode, String title, String description, double budget, String deadline) {
        this.type = type;
        this.siteCode = siteCode;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.fundingGroup = null;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getBudget() {
        return budget;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }
}

 class FundingGroup {
    private String type;

public FundingGroup() {
    }
    public FundingGroup(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

/**
 * Retrieves the total budget of all projects in the company.
 * @return The sum of all project budgets.
 */
public double getTotalProjectBudgets() {
    double total = 0;
    for (Department department : getDepartments()) {
        for (Project project : department.getProjects()) {
            total += project.getBudget();
        }
    }
    return total;
}

/**
 * Retrieves the average budget of all projects in a department.
 * @param department The department to calculate the average for.
 * @return The average budget of the projects in the department.
 */
public double getAverageProjectBudget(Department department) {
    List<Project> projects = department.getProjects();
    if (projects.isEmpty()) {
        return 0.0;
    }
    double total = 0;
    for (Project project : projects) {
        total += project.getBudget();
    }
    return total / projects.size();
}

/**
 * Counts the number of employees working on production projects in the company.
 * @return The count of unique employees on production projects.
 */
public int countProductionEmployees() {
    Set<Employee> employees = new HashSet<>();
    for (Department department : getDepartments()) {
        for (Project project : department.getProjects()) {
            if (project.getType().equals("production")) {
                employees.addAll(project.getProjects());
            }
        }
    }
    return employees.size();
}

/**
 * Retrieves the funding group type of all community projects in a department.
 * @param department The department to calculate the funding groups for.
 * @return A list containing the funding group types of all community projects in the department.
 */
public List<String> getCommunityProjectFundingGroups(Department department) {
    List<String> groups = new ArrayList<>();
    for (Project project : department.getProjects()) {
        if (project.getType().equals("community")) {
            groups.add(project.getFundingGroup().getType());
        }
    }
    return groups;
}
/*=== COMPILE LOG ===
2025-06-29 17:16:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample9\src\FJC.java:122: 错误: 需要<标识符>
    public String.getId() {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample9\src\FJC.java:219: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public double getTotalProjectBudgets() {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
2 个错误
=== END COMPILE LOG ===*/
