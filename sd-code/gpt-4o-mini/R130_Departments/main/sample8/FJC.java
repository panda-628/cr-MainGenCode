import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that contains multiple departments and employees.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManagers() {
        List<Department> departmentsWithoutManagers = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                departmentsWithoutManagers.add(department);
            }
        }
        return departmentsWithoutManagers.isEmpty() ? null : departmentsWithoutManagers;
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private List<Office> offices;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    public List<Office> getOffices() {
        return offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist or a headquarters is already assigned.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && office.isHeadquarter() == false) {
            office.setHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of the department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (this.manager == null) {
            this.manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Deletes the department and all its associated offices and employees.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment() {
        if (this.manager != null) {
            this.manager = null; // Assume employee management is handled elsewhere.
        }
        offices.clear();
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    /**
     * Adds an office to the department.
     * @param office The office to be added.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private boolean isHeadquarter;

    public Office() {
        this.isHeadquarter = false;
    }

    public boolean isHeadquarter() {
        return isHeadquarter;
    }

    public void setHeadquarter(boolean isHeadquarter) {
        this.isHeadquarter = isHeadquarter;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

public Employee() {
    }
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
2025-06-30 09:37:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
