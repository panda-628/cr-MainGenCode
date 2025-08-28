import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments;
    private List<Project> projects;

    public Company() {
        this.departments = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget as a double.
     */
    public double getTotalBudget() {
        double total = 0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total;
    }

    /**
     * Calculate the average budget of all production projects in a given department.
     * @param department The department to get projects from.
     * @return The average budget as a double.
     */
    public double getAverageBudget(Department department) {
        double sum = 0;
        int count = 0;
        for (Project project : department.getProjects()) {
            if (project.getType().equals("production")) {
                sum += project.getBudget();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    /**
     * Count the total number of employees working on production projects across all departments.
     * @return The total count of employees.
     */
    public int countProductionEmployees() {
        int count = 0;
        for (Project project : projects) {
            if (project.getType().equals("production")) {
                count += project.getEmployees().size();
            }
        }
        return count;
    }

    /**
     * Retrieve the funding group types of all community projects within a given department.
     * @param department The department to get projects from.
     * @return A list of funding group types.
     */
    public List<String> getCommunityFundingGroups(Department department) {
        List<FundingGroup> groups = new ArrayList<>();
        for (Project project : department.getProjects()) {
            if (project.getType().equals("community") && project.getFundingGroup() != null) {
                groups.add(project.getFundingGroup().getType());
            }
        }
        return groups;
    }
}

 class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    public Department() {
        this.id = "";
        this.email = "";
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setEmail(String email) {
        this.email = email;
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
    private String name;
    private String email;
    private int id;
    private int number;
    private boolean isPermanent;

    public Employee() {
        this.name = "";
        this.email = "";
        this.id = 0;
        this.number = 0;
        this.isPermanent = false;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setIsPermanent(boolean isPermanent) {
        this.isPermanent = isPermanent;
    }

    public boolean isPermanent() {
        return isPermanent;
    }
}

 class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private String type;
    private FundingGroup fundingGroup;

    public Project() {
        this.title = "";
        this.description = "";
        this.budget = 0.0;
        this.deadline = "";
        this.type = "";
        this.fundingGroup = null;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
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

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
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
        this.type = "";
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:16:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample7\src\FJC.java:69: 错误: 找不到符号
                count += project.getEmployees().size();
                                ^
  符号:   方法 getEmployees()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample7\src\FJC.java:84: 错误: 不兼容的类型: String无法转换为FundingGroup
                groups.add(project.getFundingGroup().getType());
                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample7\src\FJC.java:87: 错误: 不兼容的类型: List<FundingGroup>无法转换为List<String>
        return groups;
               ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
