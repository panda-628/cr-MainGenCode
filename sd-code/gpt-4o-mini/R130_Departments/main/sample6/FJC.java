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

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return true if the department is added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> unassignedDepartments = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                unassignedDepartments.add(dept);
            }
        }
        return unassignedDepartments.isEmpty() ? null : unassignedDepartments;
    }

    /**
     * Deletes a department from the company.
     * @param department The department to be deleted.
     * @return true if the department is successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Employee employee : department.getEmployees()) {
                employees.remove(employee);
            }
            return true;
        }
        return false;
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private String name;
    private List<Office> offices;
    private Employee manager;

public Department() {
        this.offices = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
    }

    public String getName() {
        return name;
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
     * Assigns an office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return true if the office is assigned successfully, false otherwise.
     */
    public boolean assignHeadquarter(Office office) {
        if (offices.contains(office) && manager == null) {
            office.setHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Adds an office to this department.
     * @param office The office to be added.
     * @return true if the office is added successfully.
     */
    public boolean addOffice(Office office) {
        return offices.add(office);
    }

    /**
     * Assigns an employee as the manager of this department.
     * @param employee The employee to be assigned as manager.
     * @return true if the employee is assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee != null) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Gets the list of employees in this department.
     * @return List of employees associated with this department.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(); // Assuming the employees are managed elsewhere
    }
}

/**
 * Represents an office where a department can operate.
 */
class Office {
    private String address;
    private boolean isHeadquarter;

public Office() {
        this.isHeadquarter = false;
    }
    public Office(String address) {
        this.address = address;
        this.isHeadquarter = false;
    }

    public String getAddress() {
        return address;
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
}
/*=== COMPILE LOG ===
2025-06-30 09:36:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
