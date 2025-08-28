import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a company consisting of departments.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Gets the list of departments in the company.
     * @return List of departments
     */
public Company() {
    }
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Sets the list of departments in the company.
     * @param departments List of departments to set
     */
    public void setDepartments(List<Department> departments) {
        this.departments = Objects.requireNonNull(departments);
    }

    /**
     * Gets the list of all employees in the company.
     * @return List of employees
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of all employees in the company.
     * @param employees List of employees to set
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = Objects.requireNonNull(employees);
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * The employee must belong to the company and be part of the department.
     * 
     * @param department Department to assign manager to
     * @param employee Employee to be assigned as manager
     * @return true if assignment is successful, false if:
     *         - Department already has a manager
     *         - Employee does not exist in the company
     *         - Employee is not part of the department
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null) {
            return false; // Manager already assigned
        }
        if (!employees.contains(employee)) {
            return false; // Employee not in company
        }
        if (!department.getEmployees().contains(employee)) {
            return false; // Employee not in department
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department from the company.
     * Removes the department, its offices (including headquarters), 
     * and all its employees (including manager).
     * 
     * @param department Department to delete
     * @return true if deletion is successful, false if department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        employees.removeAll(department.getEmployees());
        return true;
    }

    /**
     * Lists departments without an assigned manager.
     * 
     * @return List of departments without a manager. 
     *         Returns null if all departments have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                result.add(d);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarters;
    private List<Employee> employees = new ArrayList<>();
    private Employee manager;

    /**
     * Gets the list of offices in this department.
     * @return List of offices
     */
public Department() {
    }
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets the list of offices for this department.
     * @param offices List of offices to set
     */
    public void setOffices(List<Office> offices) {
        this.offices = Objects.requireNonNull(offices);
    }

    /**
     * Gets the headquarters office of this department.
     * @return Headquarters office (may be null)
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Sets the headquarters office of this department.
     * @param headquarters Office to set as headquarters
     */
    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    /**
     * Gets the list of employees in this department.
     * @return List of employees
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees for this department.
     * @param employees List of employees to set
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = Objects.requireNonNull(employees);
    }

    /**
     * Gets the manager of this department.
     * @return Manager (may be null)
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of this department.
     * @param manager Employee to set as manager
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Assigns an office as the headquarters of this department.
     * The office must belong to the department.
     * 
     * @param office Office to be set as headquarters
     * @return true if assignment is successful, false if:
     *         - Office is not in the department
     *         - Department already has a headquarters
     */
    public boolean setHeadquarter(Office office) {
        if (headquarters != null) {
            return false; // Headquarters already assigned
        }
        if (!offices.contains(office)) {
            return false; // Office not in department
        }
        headquarters = office;
        return true;
    }

    /**
     * Checks if this department has a manager assigned.
     * 
     * @return true if manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents an office location.
 */
 class Office {
    // No specific fields defined; can be extended by tests
public Office() {
    }
}

/**
 * Represents an employee in the company.
 */
 class Employee {
    // No specific fields defined; can be extended by tests
public Employee() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:34:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
