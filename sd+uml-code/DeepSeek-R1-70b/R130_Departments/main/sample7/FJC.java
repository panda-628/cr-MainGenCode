class Employee {
    private String name;
    private Department department;

    public Employee(String name) {
        this.name = name;
        this.department = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Office {
    private String name;

    public Office(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
        this.headquarter = null;
        this.manager = null;
    }

    public void addOffice(Office office) {
        this.offices.add(office);
    }

    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Assigns an office as the headquarter for this department.
     * @param office The office to be assigned as headquarter.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Office getHeadquarter() {
        return headquarter;
    }
}

class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return True if the department was added successfully, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company, including its employees and offices.
     * @param department The department to be deleted.
     * @return True if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            // Remove all employees belonging to this department
            employees.removeIf(employee -> employee.getDepartment() == department);
            return true;
        }
        return false;
    }

    /**
     * Lists all departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all departments have managers.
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
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department that needs a manager.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department)) {
            if (!department.hasManager()) {
                department.setManager(employee);
                employee.setDepartment(department);
                return true;
            }
        }
        return false;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:10:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:44: 错误: 找不到符号
    private List<Office> offices;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:58: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:97: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:98: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:136: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:163: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:167: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:49: 错误: 找不到符号
        this.offices = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:101: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:102: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:137: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample7\src\FJC.java:137: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 Company
12 个错误
=== END COMPILE LOG ===*/
