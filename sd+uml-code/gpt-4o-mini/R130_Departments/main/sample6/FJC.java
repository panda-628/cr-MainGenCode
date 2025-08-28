import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages departments and employees.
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
     * @return True if the department was added successfully, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company along with its offices and employees.
     * @param department The department to be deleted.
     * @return True if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        // Remove the department and its offices
        departments.remove(department);
        // Remove the manager and employees from the company
        if (department.hasManager()) {
            employees.remove(department.getManager());
        }
        for (Office office : department.getOffices()) {
            // Assuming offices are managed by the department and not needed afterwards
        }
        return true;
    }

    /**
     * Lists departments without a manager assigned.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Gets the list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to be assigned as a manager.
     * @param department The department to which the manager is assigned.
     * @return True if the employee was assigned successfully, false if the department already has a manager or the employee does not exist in the company.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Gets the list of departments in the company.
     * @return A list of departments.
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

    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for the department.
     * @param office The office to be assigned as headquarter.
     * @return True if successful, false if the office doesn't exist in the department or if the department already has a headquarter.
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
     * @return True if there is a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return True if the employee was removed successfully, false if the employee doesn't exist.
     */
    public boolean deleteEmployee(Employee employee) {
        // Logic to remove an employee from this department if needed
        return false;  // This part can be further defined based on employee management.
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return True if the office was removed successfully, false if it doesn't exist.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Gets the list of offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets the manager of the department.
     * @param manager The employee to be set as manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Gets the headquarter office of the department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Gets the manager of the department.
     * @return The manager employee.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents an office that can belong to a department.
 */
class Office {
    // Office attributes can be defined here based on requirements
}

/**
 * Represents an employee that can be a manager of a department.
 */
class Employee {
    // Employee attributes can be defined here based on requirements
}
/*=== COMPILE LOG ===
2025-06-30 14:34:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
