import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents an Employee in the company.
 */
 class Employee {
    private String employeeId;
    private String name;
    private Department department;

    // Getters and Setters
public Employee() {
    }
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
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

/**
 * Represents an Office in the company.
 */
 class Office {
    private String officeId;
    private String location;
    private Department department;

    // Getters and Setters
public Office() {
    }
    public String getOfficeId() {
        return officeId;
    }

    public void setOfficeId(String officeId) {
        this.officeId = officeId;
    }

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
 * Represents a Department in the company.
 */
 class Department {
    private String departmentId;
    private String name;
    private List<Office> officeList;
    private Employee manager;

    public Department(String departmentId, String name) {
        this.departmentId = departmentId;
        this.name = name;
        this.officeList = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarters of the department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Office office) {
        if (!officeList.contains(office) || manager != null) {
            return false;
        }
        office.setDepartment(this);
        return true;
    }

    /**
     * Assigns an employee as the manager of the department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager != null || !employee.getDepartment().equals(this)) {
            return false;
        }
        manager = employee;
        employee.setDepartment(this);
        return true;
    }

    /**
     * Deletes the department, its offices, and employees.
     */
    public void deleteDepartment() {
        officeList.clear();
        if (manager != null) {
            manager.setDepartment(null);
            manager = null;
        }
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Lists departments without managers.
     * @return A list of departments without managers, or null if all departments have managers.
     */
    public static List<Department> listDepartmentsWithoutManagers(List<Department> departments) {
        List<Department> withoutManagers = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                withoutManagers.add(department);
            }
        }
        return withoutManagers.isEmpty() ? null : withoutManagers;
    }

    // Getters and Setters
    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Office> getOfficeList() {
        return officeList;
    }
}

/**
 * Represents a Company.
 */
 class Company {
    private List<Employee> employeeList;
    private List<Department> departmentList;

    public Company() {
        this.employeeList = new ArrayList<>();
        this.departmentList = new ArrayList<>();
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departmentList.add(department);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        employeeList.remove(employee);
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }
    }

    /**
     * Removes a department from the company.
     * @param department The department to be removed.
     */
    public void removeDepartment(Department department) {
        departmentList.remove(department);
        department.deleteDepartment();
    }

    // Getters and Setters
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public List<Department> getDepartmentList() {
        return departmentList;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample10\src\FJC.java:205: 错误: 找不到符号
            employee.getDepartment().removeEmployee(employee);
                                    ^
  符号:   方法 removeEmployee(Employee)
  位置: 类 Department
1 个错误
=== END COMPILE LOG ===*/
