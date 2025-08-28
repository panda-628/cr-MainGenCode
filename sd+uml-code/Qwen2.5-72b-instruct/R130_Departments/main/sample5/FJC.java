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
     * @return true if the department was successfully added, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        department.setCompany(this); // Maintain back-reference
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return true if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        for (Office office : department.getOffices()) {
            department.deleteOffice(office); // Remove all offices
        }
        Employee manager = department.getManager();
        if (manager != null) {
            employees.remove(manager); // Remove the manager
        }
        department.setCompany(null); // Clear back-reference
        return true;
    }

    /**
     * Lists departments that have not been assigned a manager.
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
     * @return true if successful, false if the department already has a manager or the employee doesn't exist.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee); // Set manager and maintain back-reference
        return true;
    }

    /**
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Gets the list of departments in the company.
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
    private Company company;
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarter of the department.
     * @param office The office to assign as headquarter.
     * @return true if successful, false if the office doesn't belong to the department or if a headquarter already exists.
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
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if successful, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (!company.getEmployees().contains(employee)) {
            return false;
        }
        company.getEmployees().remove(employee);
        if (manager == employee) {
            manager = null; // Clear manager if the employee is the current manager
        }
        return true;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if successful, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        offices.remove(office);
        if (headquarter == office) {
            headquarter = null; // Clear headquarter if the office is the current headquarter
        }
        return true;
    }

    /**
     * Gets the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets the company reference for the department.
     * @param company The company to set.
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Gets the headquarter of the department.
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
     * Sets the manager of the department.
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        offices.add(office);
    }
}

/**
 * Represents an office within a department.
 */
 class Office {
    // Placeholder for additional properties if needed
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    // Placeholder for additional properties if needed
}
/*=== COMPILE LOG ===
2025-07-02 15:32:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
