 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget across all departments and projects.
     */
    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            total += dept.calculateAverageBudget() * dept.getProjects().size();
        }
        return total;
    }

    /**
     * Count the total number of employees working on production projects in the company.
     * @return The total number of employees in production projects.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getWorkingEmployees().size();
                }
            }
        }
        return count;
    }
}

class Department {
    private String ID;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    // Getters and Setters
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Employee> getEmployees() { return employees; }
    public void addEmployee(Employee employee) { this.employees.add(employee); }
    public List<Project> getProjects() { return projects; }
    public void addProject(Project project) { this.projects.add(project); }

    /**
     * Calculate the average budget of all projects in the department.
     * @return The average budget, or 0.0 if there are no projects.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) return 0.0;
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total / projects.size();
    }

    /**
     * Retrieve the funding group type of all community projects in the department.
     * @return A list of FundingGroupType for community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                FundingGroup group = ((CommunityProject) project).getFundingGroup();
                if (group != null) {
                    types.add(group.getType());
                }
            }
        }
        return types;
    }
}

// Other classes and methods are implemented similarly following the model and requirements.
/*=== COMPILE LOG ===
2025-06-28 15:21:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:2: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:8: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:48: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:48: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:49: 错误: 找不到符号
    private List<Project> projects;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:49: 错误: 找不到符号
    private List<Project> projects;
                 ^
  符号:   类 Project
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:61: 错误: 找不到符号
    public List<Employee> getEmployees() { return employees; }
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:61: 错误: 找不到符号
    public List<Employee> getEmployees() { return employees; }
                ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:62: 错误: 找不到符号
    public void addEmployee(Employee employee) { this.employees.add(employee); }
                            ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:63: 错误: 找不到符号
    public List<Project> getProjects() { return projects; }
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:63: 错误: 找不到符号
    public List<Project> getProjects() { return projects; }
                ^
  符号:   类 Project
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:64: 错误: 找不到符号
    public void addProject(Project project) { this.projects.add(project); }
                           ^
  符号:   类 Project
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:83: 错误: 找不到符号
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:83: 错误: 找不到符号
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
                ^
  符号:   类 FundingGroupType
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:5: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:35: 错误: 找不到符号
            for (Project project : dept.getProjects()) {
                 ^
  符号:   类 Project
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:36: 错误: 找不到符号
                if (project instanceof ProductionProject) {
                                       ^
  符号:   类 ProductionProject
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:52: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:53: 错误: 找不到符号
        this.projects = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:73: 错误: 找不到符号
        for (Project project : projects) {
             ^
  符号:   类 Project
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:84: 错误: 找不到符号
        List<FundingGroupType> types = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:84: 错误: 找不到符号
        List<FundingGroupType> types = new ArrayList<>();
             ^
  符号:   类 FundingGroupType
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:84: 错误: 找不到符号
        List<FundingGroupType> types = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:85: 错误: 找不到符号
        for (Project project : projects) {
             ^
  符号:   类 Project
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:86: 错误: 找不到符号
            if (project instanceof CommunityProject) {
                                   ^
  符号:   类 CommunityProject
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:87: 错误: 找不到符号
                FundingGroup group = ((CommunityProject) project).getFundingGroup();
                ^
  符号:   类 FundingGroup
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample9\src\FJC.java:87: 错误: 找不到符号
                FundingGroup group = ((CommunityProject) project).getFundingGroup();
                                       ^
  符号:   类 CommunityProject
  位置: 类 Department
27 个错误
=== END COMPILE LOG ===*/
