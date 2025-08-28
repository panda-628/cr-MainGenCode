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
        departments.add(department);
        department.setCompany(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Deletes a department, its offices, and employees.
     * @param department The department to delete.
     * @return True if the department was deleted successfully, false if it doesn't exist.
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
            department.deleteEmployee(manager); // Remove manager
        }
        department.setCompany(null); // Break bidirectional relationship
        return true;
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
     * @return True if the assignment was successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee); // Set manager in department
        employee.setDepartment(department); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Gets the list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Gets the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     * @return True if the employee was added successfully, false if it already exists.
     */
    public boolean addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            return false;
        }
        employees.add(employee);
        employee.setCompany(this); // Maintain bidirectional relationship
        return true;
    }
}

/**
 * Represents a department within a company.
 */
 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;
    private Company company;

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to assign as headquarters.
     * @return True if the assignment was successful, false if the office doesn't belong to the department or if a headquarters already exists.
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
     * @return True if the employee was deleted successfully, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (!company.getEmployees().contains(employee)) {
            return false;
        }
        company.getEmployees().remove(employee);
        employee.setDepartment(null); // Break bidirectional relationship
        if (employee.equals(manager)) {
            manager = null; // Remove manager if the employee is the manager
        }
        return true;
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return True if the office was deleted successfully, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        offices.remove(office);
        if (office.equals(headquarter)) {
            headquarter = null; // Remove headquarters if the office is the headquarters
        }
        return true;
    }

    /**
     * Gets the list of offices in the department.
     * @return A list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets the company associated with the department.
     * @param company The company to associate with the department.
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Gets the headquarters of the department.
     * @return The headquarters office, or null if no headquarters is assigned.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Sets the manager of the department.
     * @param manager The employee to set as manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Gets the manager of the department.
     * @return The manager, or null if no manager is assigned.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     * @return True if the office was added successfully, false if it already exists.
     */
    public boolean addOffice(Office office) {
        if (offices.contains(office)) {
            return false;
        }
        offices.add(office);
        return true;
    }
}

/**
 * Represents an office within a department.
 */
 class Office {}

/**
 * Represents an employee within a company.
 */
 class Employee {
    private Company company;
    private Department department;

    /**
     * Sets the company associated with the employee.
     * @param company The company to associate with the employee.
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Sets the department associated with the employee.
     * @param department The department to associate with the employee.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Gets the company associated with the employee.
     * @return The company, or null if no company is associated.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Gets the department associated with the employee.
     * @return The department, or null if no department is associated.
     */
    public Department getDepartment() {
        return department;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:33:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
