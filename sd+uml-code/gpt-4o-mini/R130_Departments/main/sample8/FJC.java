import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that consists of multiple departments and employees.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a new department to the company.
     * 
     * @param department The department to be added.
     * @return true if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (department != null && !departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a specified department and its associated offices and employees.
     * 
     * @param department The department to be deleted.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove associated offices and manager from the company
            department.getOffices().forEach(office -> department.deleteOffice(office));
            if (department.hasManager()) {
                Employee manager = department.getManager();
                department.deleteEmployee(manager);
            }
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Lists the departments that do not have an assigned manager.
     * 
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> noManagerDepartments = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                noManagerDepartments.add(department);
            }
        }
        return noManagerDepartments.isEmpty() ? null : noManagerDepartments;
    }

    /**
     * Assigns a manager to a specified department.
     * 
     * @param employee   The employee to be assigned as the manager.
     * @param department The department for which the manager is to be assigned.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department) && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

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
     * 
     * @param office The office to be assigned as headquarter.
     * @return true if the office was assigned successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * 
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * 
     * @param employee The employee to be deleted.
     * @return true if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Assuming we have a method to remove an employee from the department
        // Here we can handle it accordingly
        if (manager == employee) {
            manager = null; // Remove the manager
            return true; // Assume success for demonstration
        }
        return false;
    }

    /**
     * Deletes an office from the department.
     * 
     * @param office The office to be deleted.
     * @return true if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffice(Office office) {
        offices.add(office);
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
}

/**
 * Represents an office in a department.
 */
class Office {
    // Office properties can be defined here
}

/**
 * Represents an employee in the company.
 */
class Employee {
    // Employee properties can be defined here
}
/*=== COMPILE LOG ===
2025-06-30 14:29:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
