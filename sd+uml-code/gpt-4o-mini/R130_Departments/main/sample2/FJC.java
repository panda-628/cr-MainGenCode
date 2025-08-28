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
     * @param department The department to add.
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
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            List<Employee> deptEmployees = department.getEmployees();
            for (Employee employee : deptEmployees) {
                employees.remove(employee);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists departments without a manager assigned.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                withoutManager.add(dept);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    /**
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns a manager to a specified department.
     * @param employee The employee to assign as manager.
     * @param department The department for which the manager is being assigned.
     * @return true if the manager was assigned successfully, false if already has a manager or employee is invalid.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && department != null && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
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
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for the department.
     * @param office The office to assign as the headquarter.
     * @return true if the office was successfully assigned as headquarter, false otherwise.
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
     * @return true if there is a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if the employee was removed, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return offices.stream().anyMatch(office -> office.removeEmployee(employee));
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if the office was removed, false otherwise.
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
     * @param manager The employee to assign as manager.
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
     * @return The manager employee.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Gets the list of employees in the department.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        // Assuming there is a way to get employees from offices.
        List<Employee> allEmployees = new ArrayList<>();
        for (Office office : offices) {
            allEmployees.addAll(office.getEmployees());
        }
        return allEmployees;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private List<Employee> employees;

    public Office() {
        this.employees = new ArrayList<>();
    }

    /**
     * Removes an employee from the office.
     * @param employee The employee to remove.
     * @return true if the employee was removed, false otherwise.
     */
    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Gets the list of employees in the office.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds an employee to the office.
     * @param employee The employee to add.
     * @return true if the employee was added, false otherwise.
     */
    public boolean addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            return true;
        }
        return false;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The new name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 14:22:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
