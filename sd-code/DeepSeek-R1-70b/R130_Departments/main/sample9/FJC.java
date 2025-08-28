 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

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

    /**
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department to which the manager is assigned.
     * @return True if assignment is successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!this.employees.contains(employee)) {
            return false;
        }
        if (!this.departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department, including its offices and employees.
     * @param department The department to be deleted.
     * @return True if deletion is successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!this.departments.contains(department)) {
            return false;
        }
        this.departments.remove(department);
        for (Employee emp : department.getEmployees()) {
            this.employees.remove(emp);
        }
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return List of departments without a manager, or null if none.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : this.departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

 class Department {
    private String name;
    private List<Office> offices;
    private Employee manager;
    private Company company;
    private List<Employee> employees;
    private Office headquarters;

public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.manager = null;
        this.headquarters = null;
    }
    public Department(String name, Company company) {
        this.name = name;
        this.company = company;
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.manager = null;
        this.headquarters = null;
    }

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

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    /**
     * Assigns an office as the headquarters of this department.
     * @param office The office to be assigned as headquarters.
     * @return True if assignment is successful, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (!this.offices.contains(office)) {
            return false;
        }
        if (this.headquarters != null) {
            return false;
        }
        this.headquarters = office;
        return true;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }
}

 class Office {
    private String name;
    private Department department;

public Office() {
        this.department = null;
    }
    public Office(String name) {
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

 class Employee {
    private String name;
    private Company company;

public Employee() {
        this.company = null;
    }
    public Employee(String name) {
        this.name = name;
        this.company = null;
    }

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
}
/*=== COMPILE LOG ===
2025-06-29 19:59:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:2: 错误: 找不到符号
    private List<Department> departments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:3: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:10: 错误: 找不到符号
    public List<Department> getDepartments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:14: 错误: 找不到符号
    public void setDepartments(List<Department> departments) {
                               ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:18: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:22: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:66: 错误: 找不到符号
    public List<Department> listDepartmentsWithoutManager() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:79: 错误: 找不到符号
    private List<Office> offices;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:82: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:102: 错误: 找不到符号
    public List<Office> getOffices() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:106: 错误: 找不到符号
    public void setOffices(List<Office> offices) {
                           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:126: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:130: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:6: 错误: 找不到符号
        this.departments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:7: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:67: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:67: 错误: 找不到符号
        List<Department> result = new ArrayList<>();
                                      ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:88: 错误: 找不到符号
        this.offices = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample9\src\FJC.java:89: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Department
19 个错误
=== END COMPILE LOG ===*/
