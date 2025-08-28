import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents an office in the company.
 */
 class Office {
    private Office headquarter;
    private Set<Department> departments = new HashSet<>();

    /**
     * Adds a department to the office.
     * @param department The department to add.
     * @return true if the department was added, false otherwise.
     */
public Office() {
    }
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Removes a department from the office.
     * @param department The department to remove.
     * @return true if the department was removed, false otherwise.
     */
    public boolean removeDepartment(Department department) {
        return departments.remove(department);
    }

    /**
     * Sets the headquarter for this office.
     * @param headquarter The office to set as headquarter.
     * @return true if the headquarter was set, false otherwise.
     */
    public boolean setHeadquarter(Office headquarter) {
        if (!departments.contains(headquarter)) {
            return false;
        }
        this.headquarter = headquarter;
        return true;
    }

    /**
     * Returns the headquarter of this office.
     * @return The headquarter office, or null if not set.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the set of departments in this office.
     * @return The set of departments.
     */
    public Set<Department> getDepartments() {
        return departments;
    }
}

/**
 * Represents an employee in the company.
 */
 class Employee {
    private Company company;
    private String name;

    /**
     * Constructs an employee with the given name.
     * @param name The employee's name.
     */
public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    /**
     * Adds the employee to the given company.
     * @param company The company to add the employee to.
     * @return true if the employee was added, false otherwise.
     */
    public boolean addCompany(Company company) {
        return company.addEmployee(this);
    }

    /**
     * Returns the name of the employee.
     * @return The employee's name.
     */
    public String getName() {
        return name;
    }
}

/**
 * Represents a department in the company.
 */
 class Department {
    private Office headquarter;
    private Employee manager;
    private Set<Office> offices = new HashSet<>();

    /**
     * Adds an office to the department.
     * @param office The office to add.
     * @return true if the office was added, false otherwise.
     */
public Department() {
    }
    public boolean addOffice(Office office) {
        return offices.add(office);
    }

    /**
     * Removes an office from the department.
     * @param office The office to remove.
     * @return true if the office was removed, false otherwise.
     */
    public boolean removeOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Sets the headquarter for this department.
     * @param office The office to set as headquarter.
     * @return true if the office was set, false otherwise.
     */
    public boolean setHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        this.headquarter = office;
        office.setHeadquarter(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of this department.
     * @param manager The employee to assign as manager.
     * @return true if the manager was assigned, false otherwise.
     */
    public boolean setManager(Employee manager) {
        if (this.manager != null) {
            return false;
        }
        this.manager = manager;
        return true;
    }

    /**
     * Checks if a manager is assigned to this department.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : Office.getAllDepartments()) {
            if (!department.hasManager()) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    /**
     * Returns the headquarter of this department.
     * @return The headquarter office, or null if not set.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the manager of this department.
     * @return The manager employee, or null if not set.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Returns the set of offices in this department.
     * @return The set of offices.
     */
    public Set<Office> getOffices() {
        return offices;
    }

    /**
     * Returns all departments in the company.
     * @return The set of all departments.
     */
    public static Set<Department> getAllDepartments() {
        // Assuming a static method to get all departments for demonstration purposes
        return new HashSet<>();
    }
}

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private Set<Department> departments = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department was added, false otherwise.
     */
public Company() {
    }
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Removes a department from the company.
     * @param department The department to remove.
     * @return true if the department was removed, false otherwise.
     */
    public boolean removeDepartment(Department department) {
        boolean removed = departments.remove(department);
        department.getOffices().forEach(office -> office.removeDepartment(department));
        return removed;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     * @return true if the employee was added, false otherwise.
     */
    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     * @return true if the employee was removed, false otherwise.
     */
    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Returns the set of departments in the company.
     * @return The set of departments.
     */
    public Set<Department> getDepartments() {
        return departments;
    }

    /**
     * Returns the set of employees in the company.
     * @return The set of employees.
     */
    public Set<Employee> getEmployees() {
        return employees;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:28:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample3\src\FJC.java:161: 错误: 找不到符号
        for (Department department : Office.getAllDepartments()) {
                                           ^
  符号:   方法 getAllDepartments()
  位置: 类 Office
1 个错误
=== END COMPILE LOG ===*/
