import java.util.ArrayList;
import java.util.List;

 class Employee {
    private int id;
    private String name;
    private String email;
    private int idNumber;
    private boolean type;
    private String number;

public Employee() {
    }
    public Employee(int id, String name, String email, int idNumber, boolean type, String number) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.idNumber = idNumber;
        this.type = type;
        this.number = number;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getIdNumber() { return idNumber; }
    public boolean.getType() { return type; }
    public String toString() { return "Employee(" + id + "," + name + "," + email + "," + idNumber + "," + type + "," + number + ")"; }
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
    public Project(String title, String description, double budget, String deadline, String type, FundingGroup fundingGroup) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.fundingGroup = fundingGroup;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getBudget() { return budget; }
    public String getDeadline() { return deadline; }
    public String getType() { return type; }
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public String toString() { return "Project(" + title + "," + description + "," + budget + "," + deadline + "," + type + "," + fundingGroup + ")"; }
}

 class FundingGroup {
    private String type;

public FundingGroup() {
    }
    public FundingGroup(String type) { this.type = type; }

    public String getType() { return type; }
    public String toString() { return "FundingGroup(" + type + ")"; }
}

 class EmployeeProjectLink {
    private Employee employee;
    private Project project;

public EmployeeProjectLink() {
    }
    public EmployeeProjectLink(Employee employee, Project project) {
        this.mployee = employee;
        this.project = project;
    }

    public Employee getEmployee() { return employee; }
    public Project getProject() { return project; }
    public String toString() { return "EmployeeProjectLink(" + employee + "," + project + ")"; }
}

 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getEmail() { return email; }
    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee employee) { employees.add(employee); }
    public void removeEmployee(Employee employee) { employees.remove(employee); }
    public List<Project> getProjects() { return projects; }
    public void addProject(Project project) { projects.add(project); }
    public void removeProject(Project project) { projects.remove(project); }
    public int getEmployeeCount() { return employees.size(); }
    public void addDepartment(Department department) { this.employees.add(department); }
    public void removeDepartment(Department department) { this.employees.remove(department); }
    public String toString() { return "Department(" + id + "," + email + "," + getEmployeeCount() + ")"; }
}

 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) { departments.add(department); }
    public Department[] getDepartments() { return departments.toArray(new Department[0]); }
    public int getDepartmentsCount() { return departments.size(); }
    public void removeDepartment(Department department) { departments.remove(department); }
    public int getEmployeeCount() { return departments.stream().mapToInt(Department::getEmployeeCount).sum(); }
    public void addEmployee(Employee employee) {
        for (Department department : departments) {
            if (department.getEmployees().contains(employee)) {
                department.addEmployee(employee);
                break;
            }
        }
    }
    public int getActiveProductionEmployeeCount() {
        Set<Employee> activeEmployees = new HashSet<>();
        for (Department department : getDepartments()) {
            for (Employee employee : department.getEmployees()) {
                if (employee.getProjects().stream().anyMatch(p -> p.getType().equals("Production"))) {
                    activeEmployees.add(employee);
                }
            }
        }
        return activeEmployees.size();
    }
    public Set<FundingGroup> getCommunityProjectFundingGroups(Department department) {
        Set<FundingGroup> groups = new HashSet<>();
        for (Project project : department.getProjects()) {
            if (project.getType().equals("Community")) {
                groups.add(project.getFundingGroup().getType());
            }
        }
        return groups;
    }
    public double getTotalProjectBudget() {
        double sum = 0.0;
        for (Department department : getDepartments()) {
            for (Project project : department.getProjects()) {
                sum += project.getBudget();
            }
        }
        return sum;
    }
    public double getAverageProjectBudget(Department department) {
        double sum = 0.0;
        int count = 0;
        for (Project project : department.getProjects()) {
            sum += project.getBudget();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }
    public int countActiveProductionEmployees() {
        Set<Employee> activeEmployees = new HashSet<>();
        for (Department department : getDepartments()) {
            for (Employee employee : department.getEmployees()) {
                if (employee.getProjects().stream().anyMatch(p -> p.getType().equals("Production"))) {
                    activeEmployees.add(employee);
                }
            }
        }
        return activeEmployees.size();
    }
    public Set<FundingGroup> getCommunityProjectFundingGroups(Department department) {
        Set<FundingGroup> groups = new HashSet<>();
        for (Project project : department.getProjects()) {
            if (project.getType().equals("Community")) {
                groups.add(project.getFundingGroup().getType());
            }
        }
        return groups;
    }
}

// Example usage and testing code would go here
/*=== COMPILE LOG ===
2025-06-29 17:17:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:25: 错误: 需要<标识符>
    public boolean.getType() { return type; }
                          ^
1 个错误
=== END COMPILE LOG ===*/
