class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return True if successful, false if the department is null or already exists.
     */
    public boolean addDepartment(Department department) {
        if (department != null && !departments.contains(department)) {
            return departments.add(department);
        }
        return false;
    }

    /**
     * Removes a department from the company and cleans up related data.
     * @param department The department to delete.
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            // Remove the department's manager from employees
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Gets all employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as manager of a department.
     * @param employee The employee to assign.
     * @param department The department to assign the manager to.
     * @return True if successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employee != null && employees.contains(employee)) {
            if (department != null && !department.hasManager()) {
                department.setManager(employee);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets all departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter of this department.
     * @param office The office to assign.
     * @return True if successful, false if the office doesn't belong to the department or a headquarter is already set.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (office != null && offices.contains(office) && headquarter == null) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee was the manager and removed, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from the department.
     * @param office The office to remove.
     * @return True if the office was removed, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Gets all offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (office != null && !offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Gets the headquarter office.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Gets the manager of the department.
     * @return The manager, or null if not assigned.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The new manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

class Office {
    public Office() {
    }
}

class Employee {
    public Employee() {
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:09:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:2: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:3: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:43: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:57: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:81: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:87: 错误: 找不到符号
    private List<Office> offices;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:142: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:6: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:7: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:44: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:44: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:92: 错误: 找不到符号
        this.offices = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Department
12 个错误
=== END COMPILE LOG ===*/
