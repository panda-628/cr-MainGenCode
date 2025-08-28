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
     * Adds a department to the company.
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
     * Deletes a department from the company along with its offices and employees.
     * @param department The department to be deleted.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Office office : department.getOffices()) {
                department.deleteOffice(office);
            }
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all departments without an assigned manager.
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
     * Assigns an employee as the manager of a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department where the employee will be the manager.
     * @return true if the employee was assigned as manager successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && department != null && department.getManager() == null) {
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
     * Assigns an office as the headquarter for this department.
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
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return true if the employee was deleted, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Implement logic as needed
        return false; // Placeholder, actual implementation can vary
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return true if the office was deleted, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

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
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    // Office fields can be defined here
}

/**
 * Represents an employee of the company.
 */
class Employee {
    // Employee fields can be defined here
}
/*=== COMPILE LOG ===
2025-06-30 14:28:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
