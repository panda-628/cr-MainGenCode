import java.util.ArrayList;
import java.util.List;

/**
 * Manages departments and their relationships with employees and offices.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;
    private List<Office> companyOffices;

    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
        companyOffices = new ArrayList<>();
    }

    /**
     * Adds a new department to the company.
     * @param department the department to add
     * @return true if added successfully, false otherwise
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        for (Office office : department.getOffices()) {
            companyOffices.add(office);
        }
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department the department to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        for (Office office : department.getOffices()) {
            companyOffices.remove(office);
        }
        return true;
    }

    /**
     * Returns a list of departments without a manager.
     * @return list of departments without a manager or null if none exist
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Returns the list of employees.
     * @return the list of employees
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as a manager of a department.
     * @param employee the employee to assign as manager
     * @param department the department to assign the manager to
     * @return true if assigned successfully, false otherwise
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns the list of departments.
     * @return the list of departments
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

/**
 * Manages the offices within a department.
 */
 class Office {
    private Office office;

    public Office(Office office) {
        this.office = office;
    }

    /**
     * Sets the office as the headquarter of the department.
     * @param office the office to set as HQ
     * @return true if set successfully
     */
    public boolean assignOfficeAsHeadquarters(Office office) {
        if (offices.contains(office)) {
            headquarter = office;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns the headquarter office.
     * @return the headquarter office or null
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Removes the office from the department.
     * @param office the office to remove
     * @return true if removed successfully
     */
    public boolean deleteOffice(Office office) {
        if (offices.contains(office)) {
            offices.remove(office);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets the office as the headquarter of the department.
     * @param office the office to set as HQ
     * @return true if set successfully
     */
    public boolean assignOfficeAsHeadquarters(Office office) {
        if (offices.contains(office)) {
            headquarter = office;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns the headquarter office.
     * @return the headquarter office or null
     */
    public Office getHeadquarter() {
        return headquarter;
    }
}

/**
 * Manages employees within a company.
 */
 class Employee {
    private Employee employee;

    public Employee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Sets the employee as manager of a department.
     * @param manager the employee to set as manager
     * @param department the department to assign the manager to
     * @return true if assigned successfully
     */
    public boolean setManager(Employee manager, Department department) {
        if (employees.contains(manager)) {
            manager.setDepartment(department);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Gets the manager of the employee.
     * @param manager the employee
     * @return the manager or null
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Removes the employee from the department.
     * @param employee the employee to remove
     * @return true if removed successfully
     */
    public boolean deleteEmployee(Employee employee) {
        if (employees.contains(employee)) {
            employees.remove(employee);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets the manager of the employee.
     * @param manager the employee to set as manager
     * @return true if assigned successfully
     */
    public boolean setManager(Employee manager, Department department) {
        if (employees.contains(manager)) {
            manager.setDepartment(department);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Gets the manager of the employee.
     * @param manager the employee
     * @return the manager or null
     */
    public Employee getManager() {
        return manager;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:8: 错误: 找不到符号
    private List<Department> departments;
                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:23: 错误: 找不到符号
    public boolean addDepartment(Department department) {
                                 ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:39: 错误: 找不到符号
    public boolean deleteDepartment(Department department) {
                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:54: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:78: 错误: 找不到符号
    public boolean assignManager(Employee employee, Department department) {
                                                    ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:93: 错误: 找不到符号
    public List<Department> getDepartments() {
                ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:149: 错误: 已在类 Office中定义了方法 assignOfficeAsHeadquarters(Office)
    public boolean assignOfficeAsHeadquarters(Office office) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:162: 错误: 已在类 Office中定义了方法 getHeadquarter()
    public Office getHeadquarter() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:183: 错误: 找不到符号
    public boolean setManager(Employee manager, Department department) {
                                                ^
  符号:   类 Department
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:220: 错误: 找不到符号
    public boolean setManager(Employee manager, Department department) {
                                                ^
  符号:   类 Department
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:234: 错误: 已在类 Employee中定义了方法 getManager()
    public Employee getManager() {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:55: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:56: 错误: 找不到符号
        for (Department department : departments) {
             ^
  符号:   类 Department
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:184: 错误: 找不到符号
        if (employees.contains(manager)) {
            ^
  符号:   变量 employees
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:198: 错误: 找不到符号
        return manager;
               ^
  符号:   变量 manager
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:207: 错误: 找不到符号
        if (employees.contains(employee)) {
            ^
  符号:   变量 employees
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:208: 错误: 找不到符号
            employees.remove(employee);
            ^
  符号:   变量 employees
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:221: 错误: 找不到符号
        if (employees.contains(manager)) {
            ^
  符号:   变量 employees
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:235: 错误: 找不到符号
        return manager;
               ^
  符号:   变量 manager
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:114: 错误: 找不到符号
        if (offices.contains(office)) {
            ^
  符号:   变量 offices
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:115: 错误: 找不到符号
            headquarter = office;
            ^
  符号:   变量 headquarter
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:127: 错误: 找不到符号
        return headquarter;
               ^
  符号:   变量 headquarter
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:136: 错误: 找不到符号
        if (offices.contains(office)) {
            ^
  符号:   变量 offices
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:137: 错误: 找不到符号
            offices.remove(office);
            ^
  符号:   变量 offices
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:150: 错误: 找不到符号
        if (offices.contains(office)) {
            ^
  符号:   变量 offices
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:151: 错误: 找不到符号
            headquarter = office;
            ^
  符号:   变量 headquarter
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample9\src\FJC.java:163: 错误: 找不到符号
        return headquarter;
               ^
  符号:   变量 headquarter
  位置: 类 Office
27 个错误
=== END COMPILE LOG ===*/
