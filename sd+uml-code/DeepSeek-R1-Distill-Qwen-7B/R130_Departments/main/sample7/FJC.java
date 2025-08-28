import java.util.ArrayList;
import java.util.List;

 interface ComputationalRequirements {
    // No methods specified in the model
}

 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            return true;
        } else {
            return false;
        }
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                withoutManager.add(department);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public boolean assignOfficeAsHeadquarters(Office office) {
        for (Department department : departments) {
            if (department.getOffices().contains(office)) {
                department.setHeadquarter(office);
                return true;
            }
        }
        return false;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public boolean deleteOffice(Office office) {
        for (Department department : departments) {
            if (department.getOffices().contains(office)) {
                department.deleteOffice(office);
                return true;
            }
        }
        return false;
    }

    public Department getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void assignManager(Employee employee, Department department) {
        if (employees.contains(employee)) {
            manager = employee;
            return true;
        } else {
            return false;
        }
    }

    public boolean deleteManager(Employee employee, Department department) {
        if (employees.contains(employee)) {
            employees.remove(employee);
            if (department.getManager() == employee) {
                department.setManager(null);
            }
            if (department.getManager() == null) {
                List<Department> withoutManager = company.listDepartmentsWithoutManager();
                withoutManager.add(department);
                return true;
            }
            return true;
        } else {
            return false;
        }
    }

    public Office getHeadquarter() {
        return headquarter != null ? headquarter.getId() : -1;
    }

    public int getManagerId() {
        return manager != null ? manager.getId() : -1;
    }

    public int getHeadquarterOfficeId() {
        return headquarter != null ? headquarter.getOffices().size() > 0 ? headquarter.getOffices().get(0).getId() : -1 : -1;
    }

    public int getManagerOfficeId() {
        return manager != null ? manager.getOffice().getId() : -1;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:9: 错误: 找不到符号
    private List<Department> departments;
                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:10: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:17: 错误: 找不到符号
    public boolean addDepartment(Department department) {
                                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:25: 错误: 找不到符号
    public boolean deleteDepartment(Department department) {
                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:34: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:44: 错误: 找不到符号
    public List<Department> getDepartments() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:48: 错误: 找不到符号
    public boolean assignOfficeAsHeadquarters(Office office) {
                                              ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:62: 错误: 找不到符号
    public boolean deleteOffice(Office office) {
                                ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:72: 错误: 找不到符号
    public Department getHeadquarter() {
           ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:76: 错误: 找不到符号
    public Employee getManager() {
           ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:80: 错误: 找不到符号
    public void assignManager(Employee employee, Department department) {
                              ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:80: 错误: 找不到符号
    public void assignManager(Employee employee, Department department) {
                                                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:89: 错误: 找不到符号
    public boolean deleteManager(Employee employee, Department department) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:89: 错误: 找不到符号
    public boolean deleteManager(Employee employee, Department department) {
                                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:106: 错误: 找不到符号
    public Office getHeadquarter() {
           ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:35: 错误: 找不到符号
        List<Department> withoutManager = new ArrayList<>();
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:36: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:49: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:59: 错误: 找不到符号
        return manager != null;
               ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:63: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:73: 错误: 找不到符号
        return headquarter;
               ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:77: 错误: 找不到符号
        return manager;
               ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:82: 错误: 找不到符号
            manager = employee;
            ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:83: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:85: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:96: 错误: 找不到符号
                List<Department> withoutManager = company.listDepartmentsWithoutManager();
                     ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:96: 错误: 找不到符号
                List<Department> withoutManager = company.listDepartmentsWithoutManager();
                                                  ^
  符号:   变量 company
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:107: 错误: 找不到符号
        return headquarter != null ? headquarter.getId() : -1;
               ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:107: 错误: 找不到符号
        return headquarter != null ? headquarter.getId() : -1;
                                     ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:111: 错误: 找不到符号
        return manager != null ? manager.getId() : -1;
               ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:111: 错误: 找不到符号
        return manager != null ? manager.getId() : -1;
                                 ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:115: 错误: 找不到符号
        return headquarter != null ? headquarter.getOffices().size() > 0 ? headquarter.getOffices().get(0).getId() : -1 : -1;
               ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:115: 错误: 找不到符号
        return headquarter != null ? headquarter.getOffices().size() > 0 ? headquarter.getOffices().get(0).getId() : -1 : -1;
                                     ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:115: 错误: 找不到符号
        return headquarter != null ? headquarter.getOffices().size() > 0 ? headquarter.getOffices().get(0).getId() : -1 : -1;
                                                                           ^
  符号:   变量 headquarter
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:119: 错误: 找不到符号
        return manager != null ? manager.getOffice().getId() : -1;
               ^
  符号:   变量 manager
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:119: 错误: 找不到符号
        return manager != null ? manager.getOffice().getId() : -1;
                                 ^
  符号:   变量 manager
  位置: 类 Company
36 个错误
=== END COMPILE LOG ===*/
