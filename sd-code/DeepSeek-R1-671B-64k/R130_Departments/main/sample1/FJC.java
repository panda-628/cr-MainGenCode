import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that consists of departments and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

public Company() {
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
     * Assigns an office as headquarters for a department. The office must belong to the department.
     *
     * @param dept   The department for which to assign the headquarters.
     * @param office The office to be assigned as headquarters.
     * @return true if assignment is successful, false if the office doesn't exist in the department 
     *         or if the department already has a headquarters.
     */
    public boolean assignHeadquarter(Department dept, Office office) {
        if (dept == null || office == null || !departments.contains(dept)) {
            return false;
        }
        return dept.setHeadquarter(office);
    }

    /**
     * Assigns an employee as manager of a specified department. The employee must belong to the company.
     *
     * @param dept    The department for which to assign the manager.
     * @param manager The employee to be assigned as manager.
     * @return true if assignment is successful, false if the department already has a manager 
     *         or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department dept, Employee manager) {
        if (dept == null || manager == null || !departments.contains(dept) || 
            !employees.contains(manager)) {
            return false;
        }
        return dept.setManager(manager);
    }

    /**
     * Deletes a department from the company. Removes the department, its offices, and its employees.
     *
     * @param dept The department to be deleted.
     * @return true if deletion is successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department dept) {
        if (dept == null || !departments.contains(dept)) {
            return false;
        }

        // Remove all employees in this department from the company
        for (Employee emp : new ArrayList<>(dept.getEmployees())) {
            employees.remove(emp);
            emp.setDepartment(null); // Break bidirectional link
        }

        // Clear department offices and break links
        for (Office office : new ArrayList<>(dept.getOffices())) {
            office.setDepartment(null);
        }
        dept.getOffices().clear();

        departments.remove(dept);
        return true;
    }

    /**
     * Verifies whether a department has a manager assigned.
     *
     * @param dept The department to check.
     * @return true if the department has a manager, false otherwise (including if department not found).
     */
    public boolean hasManager(Department dept) {
        return dept != null && departments.contains(dept) && dept.getManager() != null;
    }

    /**
     * Lists departments without a manager.
     *
     * @return List of departments without a manager, or null if all departments have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private List<Office> offices = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

public Department() {
    }
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office headquarter) {
        this.headquarter = headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Adds an office to the department and sets the back-reference.
     *
     * @param office The office to be added.
     */
    public void addOffice(Office office) {
        if (office != null && !offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    /**
     * Removes an office from the department and clears the headquarter if necessary.
     *
     * @param office The office to be removed.
     */
    public void removeOffice(Office office) {
        if (office != null && offices.remove(office)) {
            if (headquarter == office) {
                headquarter = null;
            }
            office.setDepartment(null);
        }
    }

    /**
     * Adds an employee to the department and sets the back-reference.
     *
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Removes an employee from the department and clears the manager if necessary.
     *
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        if (employee != null && employees.remove(employee)) {
            if (manager == employee) {
                manager = null;
            }
            employee.setDepartment(null);
        }
    }

    /**
     * Sets the headquarter office for this department.
     *
     * @param office The office to set as headquarter.
     * @return true if successful, false if office not in department or headquarter already exists.
     */
    public boolean setHeadquarter(Office office) {
        if (headquarter != null || office == null || !offices.contains(office)) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Sets the manager for this department.
     *
     * @param manager The employee to set as manager.
     * @return true if successful, false if manager already exists.
     */
    public boolean setManager(Employee manager) {
        if (this.manager != null || manager == null) {
            return false;
        }
        this.manager = manager;
        return true;
    }
}

/**
 * Represents an office location for a department.
 */
 class Office {
    private Department department;

public Office() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an employee in a company.
 */
 class Employee {
    private Department department;

public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:11:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample1\src\FJC.java:210: 错误: 已在类 Department中定义了方法 setHeadquarter(Office)
    public boolean setHeadquarter(Office office) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample1\src\FJC.java:224: 错误: 已在类 Department中定义了方法 setManager(Employee)
    public boolean setManager(Employee manager) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample1\src\FJC.java:39: 错误: 不兼容的类型: void无法转换为boolean
        return dept.setHeadquarter(office);
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample1\src\FJC.java:55: 错误: 不兼容的类型: void无法转换为boolean
        return dept.setManager(manager);
                              ^
4 个错误
=== END COMPILE LOG ===*/
