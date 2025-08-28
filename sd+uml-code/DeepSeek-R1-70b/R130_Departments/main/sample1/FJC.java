/**
 * Represents a company with departments and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department the department to add
     * @return true if the department was added successfully, false otherwise
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Removes a department from the company, including its manager and offices.
     * @param department the department to delete
     * @return true if the department was deleted successfully, false otherwise
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all departments without a manager.
     * @return a list of departments without a manager, or null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Gets the list of employees in the company.
     * @return an unmodifiable list of employees
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee the employee to assign
     * @param department the department to assign the manager to
     * @return true if the assignment was successful, false otherwise
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee)) {
            return false;
        }
        if (!departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Gets the list of departments in the company.
     * @return an unmodifiable list of departments
     */
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    /**
     * Adds an employee to the company.
     * @param employee the employee to add
     * @return true if the employee was added successfully
     */
    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarter of this department.
     * @param office the office to assign
     * @return true if successful, false otherwise
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            if (headquarter == null) {
                headquarter = office;
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Removes an employee from this department.
     * @param employee the employee to remove
     * @return true if the employee was removed, false otherwise
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from this department.
     * @param office the office to remove
     * @return true if the office was removed, false otherwise
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Gets the list of offices in this department.
     * @return an unmodifiable list of offices
     */
    public List<Office> getOffices() {
        return Collections.unmodifiableList(offices);
    }

    /**
     * Adds an office to this department.
     * @param office the office to add
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Gets the headquarter office of this department.
     * @return the headquarter office, or null if not set
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Gets the manager of this department.
     * @return the manager, or null if not assigned
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of this department.
     * @param manager the manager to assign
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents an office location.
 */
class Office {
    private String name;

    /**
     * Constructs a new Office with the given name.
     * @param name the name of the office
     */
    public Office(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the office.
     * @return the office name
     */
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Office office = (Office) obj;
        return Objects.equals(name, office.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

    /**
     * Constructs a new Employee with the given name.
     * @param name the name of the employee
     */
    public Employee(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the employee.
     * @return the employee's name
     */
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:10:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:5: 错误: 找不到符号
    private List<Department> departments = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:37: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:51: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:79: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:97: 错误: 找不到符号
    private List<Office> offices = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:150: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:5: 错误: 找不到符号
    private List<Department> departments = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:38: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:38: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:52: 错误: 找不到符号
        return Collections.unmodifiableList(employees);
               ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:80: 错误: 找不到符号
        return Collections.unmodifiableList(departments);
               ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:97: 错误: 找不到符号
    private List<Office> offices = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:151: 错误: 找不到符号
        return Collections.unmodifiableList(offices);
               ^
  符号:   变量 Collections
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:252: 错误: 找不到符号
        return Objects.equals(name, employee.name);
               ^
  符号:   变量 Objects
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:257: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:216: 错误: 找不到符号
        return Objects.equals(name, office.name);
               ^
  符号:   变量 Objects
  位置: 类 Office
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample1\src\FJC.java:221: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Office
19 个错误
=== END COMPILE LOG ===*/
