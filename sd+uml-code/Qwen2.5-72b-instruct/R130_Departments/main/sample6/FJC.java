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
     * @return True if the department was successfully added, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company, including its offices and employees.
     * @param department The department to delete.
     * @return True if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove all employees and offices associated with the department
            for (Employee employee : new ArrayList<>(employees)) {
                if (employee.getDepartment() == department) {
                    employees.remove(employee);
                }
            }
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Lists departments in the company that do not have a manager assigned.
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
     * @return True if the assignment was successful, false if the department already has a manager or the employee doesn't exist.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department)) {
            return department.assignManager(employee);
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

    /**
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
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
     * Assigns an office as the headquarters for the department.
     * @param office The office to assign as headquarters.
     * @return True if the assignment was successful, false if the office doesn't exist in the department or if a headquarters already exists.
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
     * Assigns an employee as the manager of the department.
     * @param employee The employee to assign as manager.
     * @return True if the assignment was successful, false if the department already has a manager.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return True if the employee was successfully deleted, false if the employee doesn't exist in the department.
     */
    public boolean deleteEmployee(Employee employee) {
        return offices.stream().anyMatch(office -> office.getEmployees().remove(employee));
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return True if the office was successfully deleted, false if the office doesn't exist in the department.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Gets the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Sets an office for the department.
     * @param office The office to add.
     */
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Gets the headquarters of the department.
     * @return The headquarters office.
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
}

/**
 * Represents an office within a department.
 */
 class Office {
    private List<Employee> employees = new ArrayList<>();

    /**
     * Gets the list of employees working in the office.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }
}

/**
 * Represents an employee in a company.
 */
 class Employee {
    private Department department;

    /**
     * Gets the department the employee belongs to.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department the employee belongs to.
     * @param department The department to assign.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:32:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
