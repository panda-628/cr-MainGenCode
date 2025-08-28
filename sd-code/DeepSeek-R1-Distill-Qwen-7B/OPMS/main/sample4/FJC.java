import java.util.ArrayList;
import java.util.List;

enum ProductionProjectType {
    PRODUCTION;
}

enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
   _MIXED;
}

class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public List<Department> getDepartments() {
        return departments;
    }
}

class Department {
    private final String id;
    private final String email;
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

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public List<Project> getProjects() {
        return projects;
    }
}

class Employee {
    private final String name;
    private final String email;
    private final String id;
    private final int number;
    private List<Project> projects;

public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, String id, int number) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.projects = new ArrayList<>();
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

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public List<Project> getProjects() {
        return projects;
    }
}

class Project {
    private final String title;
    private final String description;
    private double budget;
    private int deadline;
    private ProjectType type;
    private FundingGroupType fundingGroup;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
        this.fundingGroup = FundingGroupType.PRIVATE;
        this.fundingGroup = null;
    }
    public Project(String title, String description, double budget, int deadline, ProjectType type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.employees = new ArrayList<>();
        if (type == ProjectType.COMMUNITY) {
            this.fundingGroup = FundingGroupType.PRIVATE;
        } else {
            this.fundingGroup = null;
        }
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public int getDeadline() {
        return deadline;
    }

    public ProjectType getType() {
        return type;
    }

    public FundingGroupType getFundingGroup() {
        return fundingGroup;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}

 class JavaCode {
public JavaCode() {
    }
    public static void main(String[] args) {
        // Example usage:

        // Create a company with departments
        Company company = new Company();
        company.addDepartment(new Department("DEPT1", "manager1"));
        company.addDepartment(new Department("DEPT2", "manager2"));

        // Create employees
        Employee emp1 = new Employee("John", "j1@example.com", "101", 1);
        Employee emp2 = new Employee("Jane", "j2@example.com", "102", 2);
        Employee emp3 = new Employee("Mike", "m1@example.com", "103", 3);

        // Create projects
        Project proj1 = new Project("Project1", "Budget1", 1000.0, 365, ProductionProjectType.PRODUCTION);
        Project proj2 = new Project("Project2", "Budget2", 2000.0, 365, ProductionProjectType.PRODUCTION);
        Project proj3 = new Project("Community Proj", "Community Budget", 1500.0, 365, ProjectType.COMMUNITY, FundingGroupType.PRIVATE);
        Project proj4 = new Project("Another Community Proj", "Another Budget", 1800.0, 365, ProjectType.COMMUNITY, FundingGroupType.Government);

        // Assign employees to projects
        proj1.addEmployee(emp1);
        proj1.addEmployee(emp2);
        proj2.addEmployee(emp3);
        proj3.addEmployee(emp1);
        proj3.addEmployee(emp2);
        proj4.addEmployee(emp3);

        // Add projects to departments
        emp1.addProject(proj1);
        emp1.addProject(proj2);
        emp2.addProject(proj1);
        emp3.addProject(proj3);
        emp3.addProject(proj4);

        // Compute metrics
        System.out.println("Total Budget: " + company.getTotalBudget());
        System.out.println("Average Budget (DEPT1): " + company.getAverageBudget("DEPT1"));
        System.out.println("Num Employees on Prod Proj: " + company.getNumProductionEmployees());
        String[] fundingGroups = company.getCommunityProjectFundingGroups("DEPT1");
        for (String group : fundingGroups) {
            System.out.println("Funding Group: " + group);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample4\src\FJC.java:91: 错误: 需要<标识符>
    public String.getId() {
                       ^
1 个错误
=== END COMPILE LOG ===*/
