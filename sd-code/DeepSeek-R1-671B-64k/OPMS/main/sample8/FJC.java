import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        if (departments.size() < 2 || departments.size() > 8) {
            throw new IllegalArgumentException("Company must have 2 to 8 departments");
        }
        this.departments = departments;
        for (Department dept : departments) {
            dept.setCompany(this);
        }
    }

    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Cannot add more than 8 departments");
        }
        departments.add(department);
        department.setCompany(this);
    }

    public boolean removeDepartment(Department department) {
        if (departments.size() <= 2) {
            throw new IllegalStateException("Company must have at least 2 departments");
        }
        boolean removed = departments.remove(department);
        if (removed) {
            department.setCompany(null);
        }
        return removed;
    }

    /**
     * Calculate the total budget of all projects across all departments in the company.
     * @return The sum of budget amounts for all projects in the company.
     */
    public double totalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            total += dept.getProjects().stream()
                    .mapToDouble(Project::getBudget)
                    .sum();
        }
        return total;
    }

    /**
     * Count the number of distinct employees working on production projects across all departments.
     * @return The number of unique employees working on production projects.
     */
    public int countEmployeesOnProductionProjects() {
        Set<Employee> productionEmployees = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    productionEmployees.addAll(project.getEmployees());
                }
            }
        }
        return productionEmployees.size();
    }
}

 class Department {
    private String id;
    private String email;
    private Company company;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public Department() {}

    public Department(String id, String email) {
        this.id = id;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
        for (Employee emp : employees) {
            emp.setDepartment(this);
        }
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
        for (Project proj : projects) {
            proj.setDepartment(this);
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public boolean removeEmployee(Employee employee) {
        boolean removed = employees.remove(employee);
        if (removed) {
            employee.setDepartment(null);
            // Remove employee from all projects in this department
            for (Project project : projects) {
                project.removeEmployee(employee);
            }
        }
        return removed;
    }

    public void addProject(Project project) {
        if (!projects.contains(project)) {
            projects.add(project);
            project.setDepartment(this);
        }
    }

    public boolean removeProject(Project project) {
        boolean removed = projects.remove(project);
        if (removed) {
            project.setDepartment(null);
            // Remove all employees from the project
            for (Employee emp : new ArrayList<>(project.getEmployees())) {
                project.removeEmployee(emp);
            }
        }
        return removed;
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget amount. Returns 0.0 if there are no projects.
     */
    public double averageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double total = projects.stream()
                .mapToDouble(Project::getBudget)
                .sum();
        return total / projects.size();
    }

    /**
     * Retrieve funding group types for all community projects in this department.
     * @return A list of funding group types for each community project.
     */
    public List<FundingGroup> getFundingGroupsForCommunityProjects() {
        List<FundingGroup> fundingGroups = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                fundingGroups.add(((CommunityProject) project).getFundingGroup());
            }
        }
        return fundingGroups;
    }
}

public abstract class Project {
    private String title;
    private String description;
    private double budget;
    private LocalDate deadline;
    private Department department;
    private Set<Employee> employees = new HashSet<>();

    public Project() {}

    public Project(String title, String description, double budget, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
    }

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

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
        for (Employee emp : employees) {
            if (!emp.getProjects().contains(this)) {
                emp.getProjects().add(this);
            }
        }
    }

    public void addEmployee(Employee employee) {
        if (department != null && employee.getDepartment() != department) {
            throw new IllegalArgumentException("Employee must belong to the project's department");
        }
        if (employees.add(employee)) {
            employee.getProjects().add(this);
        }
    }

    public boolean removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.getProjects().remove(this);
            return true;
        }
        return false;
    }
}

 class ProductionProject extends Project {
    private String siteCode;

    public ProductionProject() {}

    public ProductionProject(String title, String description, double budget, LocalDate deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

 class ResearchProject extends Project {
    public ResearchProject() {}

    public ResearchProject(String title, String description, double budget, LocalDate deadline) {
        super(title, description, budget, deadline);
    }
}

 class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public EducationProject() {}

    public EducationProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public CommunityProject() {}

    public CommunityProject(String title, String description, double budget, LocalDate deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 enum FundingGroup {
    PRIVATE, GOVERNMENT, MIXED
}

public abstract class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private Department department;
    private Set<Project> projects = new HashSet<>();

    public Employee() {}

    public Employee(String name, String email, String employeeId, String employeeNumber) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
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

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Set<Project> getProjects() {
        return projects;
    }

    public void setProjects(Set<Project> projects) {
        this.projects = projects;
        for (Project proj : projects) {
            if (!proj.getEmployees().contains(this)) {
                proj.getEmployees().add(this);
            }
        }
    }

    public void addProject(Project project) {
        if (department != null && project.getDepartment() != department) {
            throw new IllegalArgumentException("Project must belong to the employee's department");
        }
        if (projects.add(project)) {
            project.getEmployees().add(this);
        }
    }

    public boolean removeProject(Project project) {
        if (projects.remove(project)) {
            project.getEmployees().remove(this);
            return true;
        }
        return false;
    }
}

 class TemporaryEmployee extends Employee {
    public TemporaryEmployee() {}

    public TemporaryEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}

 class PermanentEmployee extends Employee {
    public PermanentEmployee() {}

    public PermanentEmployee(String name, String email, String employeeId, String employeeNumber) {
        super(name, email, employeeId, employeeNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:11:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample8\src\FJC.java:205: 错误: 类 Project 是公共的, 应在名为 Project.java 的文件中声明
public abstract class Project {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample8\src\FJC.java:362: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Project() {
}
public Employee() {
}
