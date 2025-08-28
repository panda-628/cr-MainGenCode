import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company consisting of departments.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    /**
     * Adds a new department to the company.
     *
     * @param department The department to add.
     * @return True if the department is added successfully, false if the department already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company.
     *
     * @param department The department to delete.
     * @return True if the department is deleted successfully, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        return true;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
     *
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    /**
     * Returns the list of employees in the company.
     *
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     *
     * @param employee   The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the employee is assigned as manager successfully, false if the department already has a manager or the employee doesn't exist.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.hasManager() || !employees.contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns the list of departments in the company.
     *
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters for the department.
     *
     * @param office The office to assign as headquarters.
     * @return True if the office is assigned as headquarters successfully, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     *
     * @return True if the department has a manager assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     *
     * @param employee The employee to delete.
     * @return True if the employee is deleted successfully, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager.equals(employee)) {
            manager = null;
        }
        return offices.remove(employee);
    }

    /**
     * Deletes an office from the department.
     *
     * @param office The office to delete.
     * @return True if the office is deleted successfully, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (headquarter.equals(office)) {
            headquarter = null;
        }
        return offices.remove(office);
    }

    /**
     * Returns the list of offices in the department.
     *
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets the office list for the department.
     *
     * @param offices The list of offices to set.
     */
    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    /**
     * Returns the headquarters office of the department.
     *
     * @return The headquarters office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the manager of the department.
     *
     * @return The manager employee.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents an office within a company.
 */
class Office {
}

/**
 * Represents an employee of a company.
 */
class Employee {
}
/*=== COMPILE LOG ===
2025-06-29 04:05:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R130_Departments_sample2\src\FJC.java:74: 错误: 找不到符号
        department.setManager(employee);
                  ^
  符号:   方法 setManager(Employee)
  位置: 类型为Department的变量 department
1 个错误
=== END COMPILE LOG ===*/
