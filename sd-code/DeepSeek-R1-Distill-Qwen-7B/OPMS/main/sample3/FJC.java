import java.util.ArrayList;
import java.util.List;

 enum ProjectType {
    PRODUCTION("production"),
    RESEARCH("research"),
    EDUCATION("education"),
    COMMUNITY("community");
}

 class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private ProjectType type;
    private List<Employee> employees;
    private FundingGroup fundingGroup;

    public Project(String title, String description, double budget, String deadline, ProjectType type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.employees = new ArrayList<>();
        this.fundingGroup = null;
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

    public ProjectType getType() {
        return type;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public boolean isCommunityProject() {
        return type == ProjectType.COMMUNITY;
    }

    public void setFundingGroup(FundingGroup group) {
        fundingGroup = group;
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
    private String id;
    private int number;
    private boolean isTemporary;

public Employee() {
    }
    public Employee(String name, String email, String id, int number, boolean isTemporary) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.isTemporary = isTemporary;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public boolean isTemporary() {
        return isTemporary;
    }
}

 class Department {
    private final String id;
    private final String email;
    private List<Employee> employees;

public Department() {
        this.employees = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        // This method is not used directly; departments don't manage funding groups
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project, Department department) {
        projects.add(project);
        project.setDepartment(department);
    }

    public void removeProject(Project project) {
        projects.remove(project);
        project.setDepartment(null);
    }
}

 class Company {
    private final List<Department> departments;

public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public int totalBudget() {
        int total = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                total += project.getBudget();
            }
        }
        return total;
    }

    public double averageBudget(Department department) {
        double sum = 0;
        for (Project project : department.getProjects()) {
            sum += project.getBudget();
        }
        int count = department.getProjects().size();
        return count == 0 ? 0 : sum / count;
    }

    public int numberOfEmployeesOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project.getType() == ProjectType.PRODUCTION) {
                    count += project.getEmployees().size();
                }
            }
        }
        return count;
    }

    public List<FundingGroup> getFundingGroupTypes(Department department) {
        List<FundingGroup> types = new ArrayList<>();
        for (Project project : department.getProjects()) {
            if (project.getType() == ProjectType.COMMUNITY) {
                types.add(project.getFundingGroup());
            }
        }
        return types;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:17:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:5: 错误: 无法将枚举 ProjectType中的构造器 ProjectType应用到给定类型;
    PRODUCTION("production"),
              ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:6: 错误: 无法将枚举 ProjectType中的构造器 ProjectType应用到给定类型;
    RESEARCH("research"),
            ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:7: 错误: 无法将枚举 ProjectType中的构造器 ProjectType应用到给定类型;
    EDUCATION("education"),
             ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:8: 错误: 无法将枚举 ProjectType中的构造器 ProjectType应用到给定类型;
    COMMUNITY("community");
             ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:147: 错误: 找不到符号
        return projects;
               ^
  符号:   变量 projects
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:151: 错误: 找不到符号
        projects.add(project);
        ^
  符号:   变量 projects
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:152: 错误: 找不到符号
        project.setDepartment(department);
               ^
  符号:   方法 setDepartment(Department)
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:156: 错误: 找不到符号
        projects.remove(project);
        ^
  符号:   变量 projects
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:157: 错误: 找不到符号
        project.setDepartment(null);
               ^
  符号:   方法 setDepartment(<空值>)
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample3\src\FJC.java:207: 错误: 找不到符号
                types.add(project.getFundingGroup());
                                 ^
  符号:   方法 getFundingGroup()
  位置: 类型为Project的变量 project
10 个错误
=== END COMPILE LOG ===*/
