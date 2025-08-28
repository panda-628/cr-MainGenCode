import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages departments and employees.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return true if the department was added successfully, false otherwise.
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
     * @param department The department to be deleted.
     * @return true if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            // Assuming we will also remove the employees and offices related to this department
            for (Employee emp : department.getEmployees()) {
                employees.remove(emp);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department dep : departments) {
            if (!dep.hasManager()) {
                withoutManager.add(dep);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    /**
     * Assigns an employee as a manager for a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department to which the manager is assigned.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    /**
     * Returns the list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Returns the list of departments in the company.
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
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarter for the department.
     * @param office The office to be assigned as headquarters.
     * @return true if the office was assigned successfully, false otherwise.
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
     * Sets the manager for the department.
     * @param employee The employee to be set as manager.
     */
    public void setManager(Employee employee) {
        this.manager = employee;
    }

    /**
     * Returns the list of offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Returns the headquarter office of the department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the manager of the department.
     * @return The manager employee.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Adds an office to the department.
     * @param office The office to be added.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return true if the office was deleted, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return true if the employee was deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Assuming we manage employees directly in the department
        return false; // Placeholder, as no employee is directly managed here.
    }

    /**
     * Returns the list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(); // Placeholder, as we need a way to manage employees.
    }
}

/**
 * Represents an office in a department.
 */
class Office {
    // Office properties can be added here
}

/**
 * Represents an employee in the company.
 */
class Employee {
    // Employee properties can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:31:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
