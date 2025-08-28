import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private String email;
    private int id;
    private int number;
    private boolean isTemporary; // Temporary or Permanent

public Employee() {
    }
    public Employee(String name, String email, int id, int number) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.isTemporary = true; // Default to temporary
    }

    public void setIsTemporary(boolean isTemporary) {
        this.isTemporary = isTemporary;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getId() { return id; }
    public int getNumber() { return number; }
    public boolean setIsTemporary(boolean isTemporary) { return this.isTemporary = isTemporary; }
}

 class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private String type;
    private FundingGroup fundingGroup;

public Project() {
    }
    public Project(String title, String description, double budget, String deadline, String type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.fundingGroup = new FundingGroup(type);
    }

    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getBudget() { return budget; }
    public String getDeadline() { return deadline; }
    public String getType() { return type; }
    public FundingGroup getFundingGroup() { return fundingGroup; }
}

 class FundingGroup {
    private String type;
    private String name;

public FundingGroup() {
    }
    public FundingGroup(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public String getType() { return type; }
    public String getName() { return name; }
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

    public void setId(String id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public List<Employee> getEmployees() { return employees; }
    public List<Project> getProjects() { return projects; }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public void removeProject(Project project) {
        projects.remove(project);
    }
}

 class Company {
    private List<Department> departments;

public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Department> getDepartments() { return departments; }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (Department department : departments) {
            employees.addAll(department.getEmployees());
        }
        return employees;
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        for (Department department : departments) {
            projects.addAll(department.getProjects());
        }
        return projects;
    }
}

 class Company {
    private List<Department> departments;

public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Department> getDepartments() { return departments; }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (Department department : departments) {
            employees.addAll(department.getEmployees());
        }
        return employees;
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        for (Department department : departments) {
            projects.addAll(department.getProjects());
        }
        return projects;
    }
}

 class Company {
    private List<Department> departments;

public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Department> getDepartments() { return departments; }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (Department department : departments) {
            employees.addAll(department.getEmployees());
        }
        return employees;
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        for (Department department : departments) {
            projects.addAll(department.getProjects());
        }
        return projects;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample10\src\FJC.java:144: 错误: 类重复: Company
 class Company {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample10\src\FJC.java:180: 错误: 类重复: Company
 class Company {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample10\src\FJC.java:27: 错误: 已在类 Employee中定义了方法 setIsTemporary(boolean)
public Company() {
    }
    public boolean setIsTemporary(boolean isTemporary) { return this.isTemporary = isTemporary; }
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample10\src\FJC.java:44: 错误: 无法将类 FundingGroup中的构造器 FundingGroup应用到给定类型;
        this.fundingGroup = new FundingGroup(type);
                            ^
  需要: String,String
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
4 个错误
=== END COMPILE LOG ===*/
== END COMPILE LOG ===*/
