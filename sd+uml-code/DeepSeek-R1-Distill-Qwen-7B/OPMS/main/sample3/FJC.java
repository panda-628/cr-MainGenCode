import java.util.ArrayList;
import java.util.List;

enum EmployeeType {
    TEMPORARY, PERMANENT;
}

enum FundingGroupType {
    PRIVATE, GOVERNMENT,_MIXED;
}

class Employee {
    private String name;
    private String email;
    private String ID;
    private String number;
    private EmployeeType type;

    public Employee(String name, String email, String ID, String number, String type) {
        this.name = name;
        this.email = email;
        this.ID = ID;
        this.number = number;
        this.type = type;
    }

    public String getName() { return name; }
    public StringsetName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public String setEmail(String email) { this.email = email; }
    public String.getID() { return ID; }
    public StringgetID() { return ID; }
    public String.getNumber() { return number; }
    public String setNumber(String number) { this.number = number; }
    public EmployeeType getType() { return type; }
    public setType(EmployeeType type) { this.type = type; }
}

abstract class Project {
    private String title;
    private String description;
    private String budget;
    private String deadline;
    private Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public String getTitle() { return title; }
    public String setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public String setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public abstract void setBudget(double budget);
}

class ProductionProject extends Project {
    private String siteCode;
    public ProductionProject(String title, String description, String budget, String deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

class ResearchProject extends Project {}

class EducationProject extends Project {}

class CommunityProject extends Project {}

class Department {
    private List<Employee> employees;
    private List<Project> projects;

    public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void addEmployee(Employee employee) { employees.add(employee); }
    public void removeEmployee(Employee employee) { employees.remove(employee); }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public void addProject(Project project) { projects.add(project); }
    public void removeProject(Project project) { projects.remove(project); }
    public List<Project> getProjects() { return projects; }
    public String getID() { return this.employees.size(); }
    public void setID(String id) { this.employees = (List<Employee>) id; }

    public int getNumEmployees() { return employees.size(); }
}

class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) { departments.add(department); }
    public void removeDepartment(Department department) { departments.remove(department); }
    public List<Department> getDepartments() { return departments; }

    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department dept : getDepartments()) {
            for (Project proj : dept.getProjects()) {
                total += proj.getBudget();
            }
        }
        return total;
    }

    public double calculateAverageBudget(Department department) {
        if (department == null || department.getProjects().isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Project proj : department.getProjects()) {
            sum += proj.getBudget();
        }
        return sum / department.getProjects().size();
    }

    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department dept : getDepartments()) {
            for (Project proj : dept.getProjects()) {
                if (proj instanceof ProductionProject) {
                    ProductionProject prodProj = (ProductionProject) proj;
                    count += prodProj.getEmployees().size();
                }
            }
        }
        return count;
    }

    public List<FundingGroupType> getFundingGroupTypeCommunityProjects(Department department) {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project proj : department.getProjects()) {
            if (proj instanceof CommunityProject) {
                CommunityProject cProj = (CommunityProject) proj;
                types.add(cProj.fundingGroup.getType());
            }
        }
        return types;
    }
}

enum FundingGroupType {
    PRIVATE, GOVERNMENT,_MIXED;
}

class FundingGroup {
    private String name;
    private FundingGroupType type;

    public FundingGroup(String name, FundingGroupType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() { return name; }
    public StringsetName(String name) { this.name = name; }
    public FundingGroupType getType() { return type; }
    public setType(FundingGroupType type) { this.type = type; }
}
/*=== COMPILE LOG ===
2025-06-29 03:02:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:28: 错误: 方法声明无效; 需要返回类型
    public StringsetName(String name) { this.name = name; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:31: 错误: 需要<标识符>
    public String.getID() { return ID; }
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:32: 错误: 方法声明无效; 需要返回类型
    public StringgetID() { return ID; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:33: 错误: 需要<标识符>
    public String.getNumber() { return number; }
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:36: 错误: 方法声明无效; 需要返回类型
    public setType(EmployeeType type) { this.type = type; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:168: 错误: 方法声明无效; 需要返回类型
    public StringsetName(String name) { this.name = name; }
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:170: 错误: 方法声明无效; 需要返回类型
    public setType(FundingGroupType type) { this.type = type; }
           ^
7 个错误
=== END COMPILE LOG ===*/
