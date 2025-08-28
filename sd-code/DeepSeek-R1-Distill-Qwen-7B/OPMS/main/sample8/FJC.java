import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

enum Type {
    PRODUCTION,
    RESEARCH,
    EDUCATION,
    COMMUNITY;
}

enum FundingGroup {
    PRIVATE,
    GOVERNMENT,
    MIXED;
}

enum Status {
    PERMANENT,
    TEMPORARY;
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

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

class Department {
    private final int id;
    private final String email;
    private final Company company;
    private final List<Employee> employees;

public Department() {
    }
    public Department(int id, String email, Company company, List<Employee> employees) {
        this.id = id;
        this.email = email;
        this.company = company;
        this.employees = employees;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public Company getCompany() {
        return company;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

class Employee {
    private final String name;
    private final String email;
    private final int id;
    private final int number;
    private final enum Status status;
    private final List<Project> projects;

public Employee() {
    }
    public Employee(String name, String email, int id, int number, enum Status status, List<Project> projects) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.status = status;
        this.projects = projects;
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

 enum Status {
        PERMANENT,
        TEMPORARY
    }

    public void setStatus(enum Status status) {
        this.status = status;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

class Project {
    private final String title;
    private final String description;
    private final double budget;
    private final int deadline;
    private final enum Type type;
    private final enum FundingGroup fundingGroup;
    private final String siteCode;

public Project() {
    }
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.fundingGroup = fundingGroup;
        this.siteCode = siteCode;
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

 enum Type {
        PRODUCTION,
        RESEARCH,
        EDUCATION,
        COMMUNITY
    }

 enum FundingGroup {
        PRIVATE,
        GOVERNMENT,
        MIXED
    }

    public void setType(enum Type type) {
        this.type = type;
    }

    public void setFundingGroup(enum FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public List<Projects> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

 class CompanyMethods {
public CompanyMethods() {
    }
    public static double totalProjectBudget() {
        double sum = 0;
        for (Project project : getAllProjects()) {
            sum += project.getBudget();
        }
        return sum;
    }

    public static List<Projects> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        for (Department department : getDepartments()) {
            projects.addAll(department.getProjects());
        }
        return projects;
    }

    public static double averageProjectBudget(Department department) {
        double sum = 0;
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

    public static int countEmployeesOnProductionProjects(Company company) {
        int count = 0;
        for (Employee employee : company.getEmployees()) {
            if (employee.getProjects().stream().anyMatch(project -> project.getType() == Project.Type.PRODUCTION)) {
                count++;
                break;
            }
        }
        return count;
    }

    public static List<FundingGroup> getCommunityProjectFundingGroups(Department department) {
        return department.getProjects().stream()
                .filter(project -> project.getType() == Project.Type.COMMUNITY)
                .map(project -> project.getFundingGroup())
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:91: 错误: 需要'{'
    private final enum Status status;
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:94: 错误: 方法声明无效; 需要返回类型
    public Employee(String name, String email, int id, int number, enum Status status, List<Project> projects) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:94: 错误: 此处不允许使用修饰符enum
    public Employee(String name, String email, int id, int number, enum Status status, List<Project> projects) {
                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:94: 错误: 需要',', ')'或'['
    public Employee(String name, String email, int id, int number, enum Status status, List<Project> projects) {
                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:94: 错误: 需要<标识符>
    public Employee(String name, String email, int id, int number, enum Status status, List<Project> projects) {
                                                                                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:124: 错误: 此处不允许使用修饰符enum
    public void setStatus(enum Status status) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:124: 错误: 需要',', ')'或'['
    public void setStatus(enum Status status) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:142: 错误: 需要'{'
    private final enum Type type;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:143: 错误: 需要'{'
    private final enum FundingGroup fundingGroup;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 方法声明无效; 需要返回类型
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 此处不允许使用修饰符enum
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 需要',', ')'或'['
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 需要'{'
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 需要',', '}'或';'
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 需要',', '}'或';'
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                                                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:146: 错误: 此处需要枚举常量
    public Project(String title, String description, double budget, int deadline, enum Type type, enum FundingGroup fundingGroup, String siteCode) {
                                                                                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:185: 错误: 此处不允许使用修饰符enum
    public void setType(enum Type type) {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:185: 错误: 需要',', ')'或'['
    public void setType(enum Type type) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:189: 错误: 此处不允许使用修饰符enum
    public void setFundingGroup(enum FundingGroup fundingGroup) {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:189: 错误: 需要',', ')'或'['
    public void setFundingGroup(enum FundingGroup fundingGroup) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample8\src\FJC.java:253: 错误: 进行语法分析时已到达文件结尾
}
 ^
21 个错误
=== END COMPILE LOG ===*/
