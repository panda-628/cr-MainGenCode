import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that consists of multiple departments and employees.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return True if the department was successfully added, false otherwise.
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
     * @return True if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove the manager from employees if exists
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
            // Remove all offices associated with the department
            List<Office> offices = new ArrayList<>(department.getOffices());
            for (Office office : offices) {
                department.deleteOffice(office);
            }
            // Finally remove the department
            departments.remove(department);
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
     * Assigns a manager to a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department to which the manager will be assigned.
     * @return True if the manager was successfully assigned, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department) && !department.hasManager()) {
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
     * Assigns an office as the headquarter of the department.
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
     * Checks if the department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Returns a list of offices in the department.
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
     * @return The manager.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return True if the office was successfully deleted, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Sets the manager of the department.
     * @param manager The employee to be set as manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents an office in a company.
 */
class Office {
    // Properties of Office can be added here
}

/**
 * Represents an employee in a company.
 */
class Employee {
    // Properties of Employee can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:29:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
