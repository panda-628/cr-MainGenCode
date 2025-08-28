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
        if (departments.contains(department)) {
            return false;
        }
        return departments.add(department);
    }

    /**
     * Deletes a department and its associated resources.
     * @param department The department to delete.
     * @return True if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        // Remove all employees associated with the department
        for (Employee employee : new ArrayList<>(employees)) {
            department.deleteEmployee(employee);
        }
        // Remove all offices associated with the department
        for (Office office : new ArrayList<>(department.getOffices())) {
            department.deleteOffice(office);
        }
        // Remove the department itself
        return departments.remove(department);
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
        if (!employees.contains(employee) || !departments.contains(department) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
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
     * @param office The office to assign as headquarter.
     * @return True if the assignment was successful, false otherwise.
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
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return offices.stream().allMatch(office -> office.getEmployees().remove(employee));
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return True if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (office.equals(headquarter)) {
            headquarter = null;
        }
        return offices.remove(office);
    }

    // Getters and Setters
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
 * Represents an office associated with a department.
 */
 class Office {
    private List<Employee> employees = new ArrayList<>();

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }
}

/**
 * Represents an employee who can be assigned as a manager.
 */
 class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:32:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
