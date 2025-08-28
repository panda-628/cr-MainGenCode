import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department was added successfully; false if the department is already part of the company.
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company. Removes the department, its offices, and the manager (if any) from the company.
     * @param department The department to delete.
     * @return true if the department was successfully deleted; false if the department does not exist in the company.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);

        Employee manager = department.getManager();
        if (manager != null) {
            employees.remove(manager);
        }

        return true;
    }

    /**
     * Lists all departments in the company that do not have a manager assigned.
     * @return A list of departments without managers, or null if all departments have managers.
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
     * Assigns an employee as the manager of the specified department.
     * The employee must belong to the company, and the department must not already have a manager.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the assignment was successful; false if the department already has a manager, the employee is not part of the company, or the department is not part of the company.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!departments.contains(department) || !employees.contains(employee) || department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Retrieves the list of employees in the company.
     * @return A list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Retrieves the list of departments in the company.
     * @return A list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters of the department.
     * The office must be part of the department's offices, and the department must not already have a headquarters.
     * @param office The office to set as headquarters.
     * @return true if the office was successfully assigned as headquarters; false if the office is not part of the department or the department already has a headquarters.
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
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes the specified employee from the department. If the employee is the manager, the manager is removed.
     * @param employee The employee to delete.
     * @return true if the employee was the manager and was removed; false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Deletes the specified office from the department. If the office is the headquarters, the headquarters is set to null.
     * @param office The office to delete.
     * @return true if the office was removed; false if the office was not part of the department.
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

    public void setOffices(List<Office> offices) {
        this.offices = offices;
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

class Office {}

class Employee {}
/*=== COMPILE LOG ===
2025-06-27 12:57:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
