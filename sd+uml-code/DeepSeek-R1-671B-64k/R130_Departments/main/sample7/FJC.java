import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add
     * @return true if the department was added successfully, false if it already exists
     */
    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company. Removes the department, its offices, and the manager from employees.
     * @param department The department to delete
     * @return true if the department was successfully deleted, false if it doesn't exist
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
     * Lists departments without a manager assigned.
     * @return List of departments without managers or null if all have managers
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
     * @param employee The employee to assign
     * @param department The department to assign the manager to
     * @return true if successful, false if employee isn't in company or department has a manager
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

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarter of the department.
     * @param office The office to assign
     * @return true if successful, false if office not in department or headquarter exists
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager.
     * @return true if manager exists, false otherwise
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Removes an employee as manager if they are the current manager.
     * @param employee The employee to remove
     * @return true if manager was removed, false otherwise
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Deletes an office from the department and unsets headquarter if applicable.
     * @param office The office to delete
     * @return true if office was removed, false otherwise
     */
    public boolean deleteOffice(Office office) {
        boolean removed = offices.remove(office);
        if (removed && office.equals(headquarter)) {
            headquarter = null;
        }
        return removed;
    }

    // Getters and setters
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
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

    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }
}

 class Employee {
    // No additional fields in the model
}

 class Office {
    // No additional fields in the model
}
/*=== COMPILE LOG ===
2025-06-27 12:55:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
