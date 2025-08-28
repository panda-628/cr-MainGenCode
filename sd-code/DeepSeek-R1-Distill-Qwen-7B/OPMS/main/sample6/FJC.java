import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

 class Department {
    private int id;
    private String email;

public Department() {
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

 class Employee {
    private String name;
    private String email;
    private Integer id;
    private String number;
    private String type;

public Employee() {
    }
    public Employee(String name, String email, Integer id, String number, String type) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.type = type;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}

 class Project {
    private String type;
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private String fundingGroup;
    private Department department;

public Project() {
    }
    public Project(String type, String title, String description, double budget, String deadline, String fundingGroup, Department department) {
        this.type = type;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.fundingGroup = fundingGroup;
        this.department = department;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public String getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(String fundingGroup) { this.fundingGroup = fundingGroup; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}

 class Company {
    private List<Department> departments;
    private List<Employee> employees;
    private List<Project> projects;

public Company() {
    }
    public Company(List<Department> departments, List<Employee> employees, List<Project> projects) {
        this.departments = departments;
        this.employees = employees;
        this.projects = projects;
    }

    public int getNumDepartments() { return departments.size(); }
    public int getNumEmployees() { return employees.size(); }
    public int getNumProjects() { return projects.size(); }

    public Department getDepartment(int departmentId) {
        for (Department dept : departments) {
            if (dept.getId() == departmentId) {
                return dept;
            }
        }
        throw new IllegalArgumentException("Department not found.");
    }

    public int getId() { return departments.size(); }
    public void setId(int id) { this.id = id; }

    public String getId() { return departments.size(); }
    public void setId(int id) { this.id = id; }

    public int getNumDepartments() { return departments.size(); }
    public int getNumEmployees() { return employees.size(); }
    public int getNumProjects() { return projects.size(); }

    public double calculateTotalBudget() {
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total;
    }

    public double calculateAverageBudget(int departmentId) {
        double sum = 0.0;
        int count = 0;
        for (Project project : projects) {
            if (project.getDepartment().getId() == departmentId) {
                sum += project.getBudget();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public int countProductionProjectEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            for (Project project : employee.getProjects()) {
                if (project.getType() == "production") {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    public Set<String> getCommunityProjectFundingGroups(int departmentId) {
        Set<String> groups = new HashSet<>();
        for (Project project : projects) {
            if (project.getType() == "community" && 
                project.getDepartment().getId() == departmentId) {
                groups.add(project.getFundingGroup());
            }
        }
        return groups;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:111: 错误: 已在类 Company中定义了方法 getId()
    public String getId() { return departments.size(); }
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:112: 错误: 已在类 Company中定义了方法 setId(int)
    public void setId(int id) { this.id = id; }
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:114: 错误: 已在类 Company中定义了方法 getNumDepartments()
    public int getNumDepartments() { return departments.size(); }
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:115: 错误: 已在类 Company中定义了方法 getNumEmployees()
    public int getNumEmployees() { return employees.size(); }
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:116: 错误: 已在类 Company中定义了方法 getNumProjects()
    public int getNumProjects() { return projects.size(); }
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:109: 错误: 找不到符号
    public void setId(int id) { this.id = id; }
                                    ^
  符号: 变量 id
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:111: 错误: 不兼容的类型: int无法转换为String
    public String getId() { return departments.size(); }
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:112: 错误: 找不到符号
    public void setId(int id) { this.id = id; }
                                    ^
  符号: 变量 id
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:144: 错误: 找不到符号
            for (Project project : employee.getProjects()) {
                                           ^
  符号:   方法 getProjects()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample6\src\FJC.java:155: 错误: 找不到符号
        Set<String> groups = new HashSet<>();
                                 ^
  符号:   类 HashSet
  位置: 类 Company
10 个错误
=== END COMPILE LOG ===*/
