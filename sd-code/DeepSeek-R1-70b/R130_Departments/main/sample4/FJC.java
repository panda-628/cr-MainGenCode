/**
 * Represents a company with departments, employees, and their relationships.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param dept The department to add.
     */
    public void addDepartment(Department dept) {
        if (!departments.contains(dept)) {
            departments.add(dept);
            dept.setCompany(this);
        }
    }

    /**
     * Adds an employee to the company.
     * @param emp The employee to add.
     */
    public void addEmployee(Employee emp) {
        if (!employees.contains(emp)) {
            employees.add(emp);
            emp.setCompany(this);
        }
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee  The employee to be assigned as manager.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (this.employees.contains(employee) && department.getManager() == null) {
            department.setManager(employee);
            employee.setManagedDepartment(department);
            department.addEmployee(employee);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department and removes its associated employees and offices.
     * @param department The department to delete.
     * @return True if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            // Remove all employees in the department from the company
            List<Employee> deptEmployees = department.getEmployees();
            this.employees.removeAll(deptEmployees);
            deptEmployees.clear();
            // Remove all offices
            department.getOffices().clear();
            return true;
        }
        return false;
    }

    /**
     * Verifies whether a department has a manager assigned.
     * @param department The department to check.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean verifyDepartmentHasManager(Department department) {
        return department.hasManager();
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all have managers.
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

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents a department within a company, which may have offices and a manager.
 */
class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;
    private Company company;
    private List<Employee> employees;

public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }
    public Department(String name, Company company) {
        this.name = name;
        this.company = company;
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return True if successful, false if the office doesn't belong to the department or a headquarters is already assigned.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            this.headquarters = office;
            office.setDepartment(this);
            return true;
        }
        return false;
    }

    /**
     * Adds an office to this department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    /**
     * Adds an employee to this department.
     * @param emp The employee to add.
     */
    public void addEmployee(Employee emp) {
        if (!employees.contains(emp)) {
            employees.add(emp);
            emp.setCompany(this.getCompany());
            emp.setManagedDepartment(this);
        }
    }

    /**
     * Checks if this department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents an office located in a department.
 */
class Office {
    private String location;
    private Department department;

public Office() {
    }
    public Office(String location) {
        this.location = location;
    }

    // Getters and setters
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an employee who may be assigned as a manager of a department.
 */
class Employee {
    private String name;
    private Company company;
    private Department managedDepartment;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Department getManagedDepartment() {
        return managedDepartment;
    }

    public void setManagedDepartment(Department managedDepartment) {
        this.managedDepartment = managedDepartment;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:00:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:83: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:94: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:98: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                               ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:102: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:106: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:116: 错误: 找不到符号
    private List<Office> offices;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:120: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:183: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:187: 错误: 找不到符号
    public void setOffices(List<Office> offices) {
                           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:215: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:219: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:9: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:10: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:60: 错误: 找不到符号
            List<Employee> deptEmployees = department.getEmployees();
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:84: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:84: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:125: 错误: 找不到符号
        this.offices = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample4\src\FJC.java:126: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Department
20 个错误
=== END COMPILE LOG ===*/
