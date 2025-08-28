import java.util.List;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    /**
     * Constructs a company with a list of departments.
     * @param departments List of departments in the company.
     */
public Company() {
    }
    public Company(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Calculates the total budget of all projects in all departments.
     * @return Total budget of all projects.
     */
    public double totalBudgetOfAllProjects() {
        double totalBudget = 0;
        for (Department department : departments) {
            totalBudget += department.totalBudgetOfAllProjects();
        }
        return totalBudget;
    }

    /**
     * Calculates the average budget of all projects in a given department.
     * @param departmentId ID of the department.
     * @return Average budget of all projects in the department.
     */
    public double averageBudgetOfAllProjects(int departmentId) {
        Department department = findDepartmentById(departmentId);
        if (department == null) {
            return 0;
        }
        return department.averageBudgetOfAllProjects();
    }

    /**
     * Counts the total number of employees working on production projects across all departments.
     * @return Total number of employees working on production projects.
     */
    public int numberOfEmployeesWorkingOnProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            count += department.numberOfEmployeesWorkingOnProductionProjects();
        }
        return count;
    }

    /**
     * Retrieves the funding group type of all community projects within a given department.
     * @param departmentId ID of the department.
     * @return List of funding group types of community projects.
     */
    public List<String> fundingGroupTypeOfAllCommunityProjects(int departmentId) {
        Department department = findDepartmentById(departmentId);
        if (department == null) {
            return List.of();
        }
        return department.fundingGroupTypeOfAllCommunityProjects();
    }

    /**
     * Finds a department by its ID.
     * @param departmentId ID of the department.
     * @return Department if found, otherwise null.
     */
    private Department findDepartmentById(int departmentId) {
        for (Department department : departments) {
            if (department.getId() == departmentId) {
                return department;
            }
        }
        return null;
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:7: 错误: 找不到符号
    private List<Department> departments;
                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:13: 错误: 找不到符号
    public Company(List<Department> departments) {
                        ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:72: 错误: 找不到符号
    private Department findDepartmentById(int departmentId) {
            ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:82: 错误: 找不到符号
    public List<Department> getDepartments() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:86: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:23: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:35: 错误: 找不到符号
        Department department = findDepartmentById(departmentId);
        ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:48: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:60: 错误: 找不到符号
        Department department = findDepartmentById(departmentId);
        ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OPMS_sample5\src\FJC.java:73: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
10 个错误
=== END COMPILE LOG ===*/
