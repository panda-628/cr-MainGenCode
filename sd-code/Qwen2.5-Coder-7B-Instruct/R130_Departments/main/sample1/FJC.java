import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Office with departments.
 */
 class Office {
    private String name;
    private List<Department> departments = new ArrayList<>();

    /**
     * Constructs an Office with the specified name.
     * @param name The name of the office.
     */
public Office() {
    }
    public Office(String name) {
        this.name = name;
    }

    /**
     * Adds a department to this office.
     * @param department The department to add.
     * @return true if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Removes a department from this office.
     * @param department The department to remove.
     * @return true if the department was removed successfully, false otherwise.
     */
    public boolean removeDepartment(Department department) {
        return departments.remove(department);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

/**
 * Represents a Department with employees and offices.
 */
 class Department {
    private String name;
    private Office headquarters;
    private Employee manager;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Constructs a Department with the specified name.
     * @param name The name of the department.
     */
    public Department(String name) {
        this.name = name;
    }

    /**
     * Assigns an office as the headquarters for this department.
     * @param office The office to assign as headquarters.
     * @return true if the office was assigned as headquarters successfully, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (headquarters != null) {
            return false;
        }
        if (!office.getDepartments().contains(this)) {
            return false;
        }
        this.headquarters = office;
        return true;
    }

    /**
     * Assigns an employee as the manager for this department.
     * @param employee The employee to assign as manager.
     * @return true if the employee was assigned as manager successfully, false otherwise.
     */
    public boolean assignManager(Employee employee) {
        if (manager != null) {
            return false;
        }
        if (!employee.getDepartments().contains(this)) {
            return false;
        }
        this.manager = employee;
        return true;
    }

    /**
     * Deletes this department and removes it from the company.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment() {
        if (headquarters != null) {
            headquarters.removeDepartment(this);
        }
        for (Employee employee : employees) {
            employee.leaveDepartment();
        }
        return true;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents an Employee with a department.
 */
 class Employee {
    private String name;
    private String email;
    private Department department;

    /**
     * Constructs an Employee with the specified name and email.
     * @param name The name of the employee.
     * @param email The email of the employee.
     */
public Employee() {
    }
    public Employee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /**
     * Joins this employee to the specified department.
     * @param department The department to join.
     * @return true if the employee was joined to the department successfully, false otherwise.
     */
    public boolean joinDepartment(Department department) {
        if (this.department != null) {
            return false;
        }
        if (!department.getEmployees().contains(this)) {
            department.getEmployees().add(this);
            this.department = department;
            return true;
        }
        return false;
    }

    /**
     * Leaves the current department.
     * @return true if the employee was removed from the department successfully, false otherwise.
     */
    public boolean leaveDepartment() {
        if (department != null) {
            department.getEmployees().remove(this);
            this.department = null;
            return true;
        }
        return false;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample1\src\FJC.java:97: 错误: 找不到符号
        if (!employee.getDepartments().contains(this)) {
                     ^
  符号:   方法 getDepartments()
  位置: 类型为Employee的变量 employee
1 个错误
=== END COMPILE LOG ===*/
