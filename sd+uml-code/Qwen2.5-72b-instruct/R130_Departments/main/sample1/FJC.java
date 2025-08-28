import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return True if the department was added successfully, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company.
     * @param department The department to delete.
     * @return True if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove all offices and employees associated with the department
            for (Office office : department.getOffices()) {
                department.deleteOffice(office);
            }
            if (department.getManager() != null) {
                employees.remove(department.getManager());
            }
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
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
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department)) {
            if (department.getManager() == null) {
                department.setManager(employee);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets all departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    /**
     * Gets all employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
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
     * Assigns an office as the headquarter for this department.
     * @param office The office to assign as headquarter.
     * @return True if the assignment was successful, false otherwise.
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
     * Deletes an employee from this department.
     * @param employee The employee to delete.
     * @return True if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager == employee) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Deletes an office from this department.
     * @param office The office to delete.
     * @return True if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (offices.contains(office)) {
            offices.remove(office);
            if (headquarter == office) {
                headquarter = null;
            }
            return true;
        }
        return false;
    }

    /**
     * Gets all offices in this department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets an office for this department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Gets the headquarter of this department.
     * @return The headquarter office, or null if none is assigned.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Gets the manager of this department.
     * @return The manager, or null if none is assigned.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of this department.
     * @param manager The manager to assign.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // Office-specific properties can be added here
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    // Employee-specific properties can be added here
}
/*=== COMPILE LOG ===
2025-07-02 15:33:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
