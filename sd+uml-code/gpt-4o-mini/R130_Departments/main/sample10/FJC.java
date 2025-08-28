import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that consists of departments and employees.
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
     * @param department The department to be added.
     * @return True if the department was successfully added, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department and its related offices and employees.
     * @param department The department to be deleted.
     * @return True if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove related employees and offices
            for (Employee emp : department.getEmployees()) {
                employees.remove(emp);
            }
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Lists all departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                withoutManager.add(dept);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    /**
     * Assigns an employee as a manager for the specified department.
     * @param employee The employee to assign as manager.
     * @param department The department to which the manager is assigned.
     * @return True if the manager was successfully assigned, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    // Additional methods to manage employees can be added here
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for this department.
     * @param office The office to be assigned as headquarter.
     * @return True if the office was successfully assigned, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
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

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return True if the employee was successfully deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Example logic for removing an employee (if exists)
        return offices.remove(employee);
    }

    /**
     * Gets the list of offices in this department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    // Additional methods can be added as needed
}

/**
 * Represents an office within a department.
 */
class Office {
    // Attributes related to office can be added here.
}

/**
 * Represents an employee within the company.
 */
class Employee {
    // Attributes related to employee can be added here.
}
/*=== COMPILE LOG ===
2025-06-30 14:01:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R130_Departments_sample10\src\FJC.java:37: 错误: 找不到符号
            for (Employee emp : department.getEmployees()) {
                                          ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
1 个错误
=== END COMPILE LOG ===*/
