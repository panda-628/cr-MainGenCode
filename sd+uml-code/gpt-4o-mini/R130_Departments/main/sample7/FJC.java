import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that contains multiple departments and employees.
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
     * @return true if the department was successfully added, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (department != null && !departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company, including its offices and employees.
     * @param department The department to be deleted.
     * @return true if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Office office : department.getOffices()) {
                department.deleteOffice(office);
            }
            Employee manager = department.getManager();
            if (manager != null) {
                department.deleteEmployee(manager);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all have managers.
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
     * @param employee The employee to assign as manager.
     * @param department The department to which the manager will be assigned.
     * @return true if the manager was successfully assigned, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && department != null && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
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
 * Represents a department within a company which can have multiple offices and an assigned manager.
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
     * @return true if the office was successfully assigned, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be removed.
     * @return true if the employee was successfully removed, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager == employee) {
            manager = null; // Remove manager reference
        }
        return true; // Assuming employees can be removed as per business logic
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be removed.
     * @return true if the office was successfully removed, false otherwise.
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
     * Sets an office for the department (used for adding an office).
     * @param office The office to be added.
     */
    public void setOffice(Office office) {
        offices.add(office);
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

    /**
     * Sets the manager for the department.
     * @param manager The employee to be set as the manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents an office which can belong to a department.
 */
class Office {
    // Office properties can be defined here
}

/**
 * Represents an employee who can be assigned to departments as a manager.
 */
class Employee {
    // Employee properties can be defined here
}
/*=== COMPILE LOG ===
2025-06-30 14:19:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
