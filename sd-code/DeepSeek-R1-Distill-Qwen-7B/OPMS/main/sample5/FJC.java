import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

    public double getTotalBudget() {
        double total = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    public List<Double> getDepartmentBudgets() {
        List<Double> budgets = new ArrayList<>();
        for (Department department : departments) {
            double sum = 0;
            for (Project project : department.getProjects()) {
                sum += project.getBudget();
            }
            budgets.add(sum);
        }
        return budgets;
    }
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

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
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
    private int id;
    private int number;
    private boolean isTemporary;

    public Employee() {
        this.name = "";
        this.email = "";
        this.id = 0;
        this.number = 0;
        this.isTemporary = false;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setIsTemporary(boolean isTemporary) {
        this.isTemporary = isTemporary;
    }

    public int getNumber() {
        return number;
    }
}

 class Project {
    private String type;
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private FundingGroup fundingGroup;
    private List<Employee> employees;

public Project() {
    }
    public Project(String type, String title, String description, double budget, String deadline, FundingGroup fundingGroup, List<Employee> employees) {
        this.type = type;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.fundingGroup = fundingGroup;
        this.employees = employees;
    }

    public String getType() {
        return type;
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

    public String getDeadline() {
        return deadline;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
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

 class Employee {
    private String name;
    private String email;
    private int id;
    private int number;
    private boolean isTemporary;

    public Employee() {
        this.name = "";
        this.email = "";
        this.id = 0;
        this.number = 0;
        this.isTemporary = false;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setIsTemporary(boolean isTemporary) {
        this.isTemporary = isTemporary;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public boolean isTemporary() {
        return isTemporary;
    }
}

 interface ComputationalRequirements {
    public double getTotalBudget();
    public List<Double> getDepartmentBudgets();
    public int getEmployeesOnProductionProjects();
    public String getFundingGroupTypeOfCommunityProjectsInDepartment(Department department);
}

 class Company implements ComputationalRequirements {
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

    @Override
    public double getTotalBudget() {
        double total = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    @Override
    public List<Double> getDepartmentBudgets() {
        List<Double> budgets = new ArrayList<>();
        for (Department department : departments) {
            double sum = 0;
            for (Project project : department.getProjects()) {
                sum += project.getBudget();
            }
            budgets.add(sum);
        }
        return budgets;
    }

    public int getEmployeesOnProductionProjects() {
        int count = 0;
        for (Project project : getProjects()) {
            if (project.getType().equals("production")) {
                count += project.getEmployees().size();
            }
        }
        return count;
    }

    public String getFundingGroupTypeOfCommunityProjectsInDepartment(Department department) {
        List<Project> communityProjects = department.getProjects().stream()
                .filter(p -> p.getType().equals("community"))
                .collect(Collectors.toList());
        if (communityProjects.isEmpty()) {
            return null;
        }
        String firstType = communityProjects.get(0).getFundingGroup().getType();
        for (Project project : communityProjects) {
            if (project.getFundingGroup().getType() != firstType) {
                return null;
            }
        }
        return firstType;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample5\src\FJC.java:182: 错误: 类重复: Employee
 class Employee {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample5\src\FJC.java:245: 错误: 类重复: Company
 class Company implements ComputationalRequirements {
 ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Company() {
}
