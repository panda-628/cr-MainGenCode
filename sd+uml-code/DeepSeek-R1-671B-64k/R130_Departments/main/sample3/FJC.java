import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department was added successfully, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company. Removes the department, its offices (including headquarters),
     * and removes the manager from the company's employees.
     * @param department The department to delete.
     * @return true if the department was successfully deleted, false if the department does not exist.
     */
    public boolean deleteDepartment(Department department) {
        boolean removed = departments.remove(department);
        if (removed) {
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
        }
        return removed;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if successful, false if the employee is not in the company, department already has a manager, or department is not in the company.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!departments.contains(department) || !employees.contains(employee) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     * @return true if added successfully, false if already exists.
     */
    public boolean addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            return true;
        }
        return false;
    }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters of this department.
     * @param office The office to set as headquarters.
     * @return true if successful, false if office is not in the department or headquarters already exists.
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
     * Removes an employee (manager) from the department.
     * @param employee The employee to remove.
     * @return true if the manager was removed, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from the department and clears headquarters if necessary.
     * @param office The office to remove.
     * @return true if the office was removed, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        boolean removed = offices.remove(office);
        if (removed && office.equals(headquarter)) {
            headquarter = null;
        }
        return removed;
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

class Office {
    // Implementation can be extended as per domain needs
}

class Employee {
    // Implementation can be extended as per domain needs
}
/*=== COMPILE LOG ===
2025-06-27 12:55:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
