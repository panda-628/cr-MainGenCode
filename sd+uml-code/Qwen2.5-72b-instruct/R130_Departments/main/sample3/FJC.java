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
     * @param department The department to be added.
     * @return True if the department was successfully added, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to be deleted.
     * @return True if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        // Remove all employees and offices associated with the department
        for (Office office : department.getOffices()) {
            department.deleteOffice(office);
        }
        if (department.getManager() != null) {
            employees.remove(department.getManager());
        }
        departments.remove(department);
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee The employee to be assigned as manager.
     * @param department The department to assign the manager to.
     * @return True if successful, false if the department already has a manager or the employee doesn't exist.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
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
     * @return True if successful, false if the office doesn't belong to the department or if a headquarter already exists.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Removes an employee from the department.
     * @param employee The employee to be removed.
     * @return True if successful, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from the department.
     * @param office The office to be removed.
     * @return True if successful, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        if (headquarter != null && headquarter.equals(office)) {
            headquarter = null;
        }
        return offices.remove(office);
    }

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
 * Represents an office within a department.
 */
 class Office {
    private String location;

    public Office(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

/**
 * Represents an employee within a company.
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
2025-07-02 15:33:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
