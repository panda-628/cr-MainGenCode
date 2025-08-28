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
     * Deletes a department from the company along with its offices and employees.
     * @param department The department to be deleted.
     * @return true if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Office office : department.getOffices()) {
                department.deleteOffice(office);
            }
            if (department.getManager() != null) {
                department.deleteEmployee(department.getManager());
            }
            return true;
        }
        return false;
    }

    /**
     * Lists departments without a manager assigned.
     * @return List of departments without a manager, or null if all have managers.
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
     * @param department The department to which the employee will be assigned.
     * @return true if the assignment was successful, false if the department already has a manager or the employee doesn't exist.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && !department.hasManager()) {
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
     * @param office The office to be assigned as headquarter.
     * @return true if the assignment was successful, false if the office doesn't exist in the department or the department already has a headquarter.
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
     * @return true if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager == employee) {
            manager = null; // Clear manager reference
            return true;
        }
        return false;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return true if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }
}

/**
 * Represents an office of the company.
 */
class Office {
    // Implement office properties and methods as needed
}

/**
 * Represents an employee of the company.
 */
class Employee {
    // Implement employee properties and methods as needed
}
/*=== COMPILE LOG ===
2025-06-30 14:35:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
