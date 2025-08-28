import java.util.ArrayList;
import java.util.List;

/**
 * The Company class represents a company that contains multiple departments and employees.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return true if the department is added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        if (department != null && !departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department and its offices and employees from the company.
     * @param department The department to be deleted.
     * @return true if the department is deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Office office : department.getOffices()) {
                department.deleteOffice(office);
            }
            if (department.getManager() != null) {
                employees.remove(department.getManager());
            }
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all departments have managers.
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
     * @param employee The employee to be assigned as manager.
     * @param department The department for which the manager is to be assigned.
     * @return true if the employee is assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && department.hasManager() == false) {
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
 * The Department class represents a department within a company.
 */
class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to be assigned as the headquarters.
     * @return true if the office is assigned successfully, false otherwise.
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
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return true if the employee is deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // This would typically require a reference to the employees in the department.
        // For now, we will assume that the employee is managed and can be removed.
        // Actual implementation should check if the employee is in the department.
        return false; // Placeholder, as we need more detail on the employee management.
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return true if the office is deleted successfully, false otherwise.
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
     * Sets the manager for the department.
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
     * @return The assigned manager.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * The Office class represents an office associated with a department.
 */
class Office {
    // Implementation details for Office can be added here.
}

/**
 * The Employee class represents an employee in the company.
 */
class Employee {
    // Implementation details for Employee can be added here.
}
/*=== COMPILE LOG ===
2025-06-30 14:30:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
