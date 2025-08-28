import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Department> departments = new ArrayList<>();

public Company() {
    }
    public void addDepartment(Department department) {
        if (departments.size() >= 8) {
            throw new IllegalStateException("Company cannot have more than 8 departments");
        }
        departments.add(department);
    }

    /**
     * Calculates the total budget of all projects across all departments in the company.
     * @return The sum of budget amounts for all projects in the company.
     */
    public double getTotalBudget() {
        double total = 0.0;
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                total += project.getBudgetAmount();
            }
        }
        return total;
    }

    /**
     * Counts the total number of distinct employees working on production projects.
     * @return Number of employees working on production projects across all departments.
     */
    public int getNumEmployeesOnProductionProjects() {
        Set<Employee> employeesSet = new HashSet<>();
        for (Department dept : departments) {
            for (Project project : dept.getProjects()) {
                if (project instanceof ProductionProject) {
                    employeesSet.addAll(project.getEmployees());
                }
            }
        }
        return employeesSet.size();
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        if (departments.size() < 2 || departments.size() > 8) {
            throw new IllegalArgumentException("Company must have 2-8 departments");
        }
        this.departments = departments;
    }
}
/*=== COMPILE LOG ===
2025-06-30 20:12:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:7: 错误: 找不到符号
    private List<Department> departments = new ArrayList<>();
                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:9: 错误: 找不到符号
    public void addDepartment(Department department) {
                              ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:47: 错误: 找不到符号
    public List<Department> getDepartments() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:51: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:22: 错误: 找不到符号
        for (Department dept : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:23: 错误: 找不到符号
            for (Project project : dept.getProjects()) {
                 ^
  符号:   类 Project
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:35: 错误: 找不到符号
        Set<Employee> employeesSet = new HashSet<>();
            ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:36: 错误: 找不到符号
        for (Department dept : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:37: 错误: 找不到符号
            for (Project project : dept.getProjects()) {
                 ^
  符号:   类 Project
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OPMS_sample1\src\FJC.java:38: 错误: 找不到符号
                if (project instanceof ProductionProject) {
                                       ^
  符号:   类 ProductionProject
  位置: 类 Company
10 个错误
=== END COMPILE LOG ===*/
