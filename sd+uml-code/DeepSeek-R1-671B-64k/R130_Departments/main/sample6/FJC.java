import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department was added, false if it already exists.
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department, removing it from the company along with its offices, headquarter, and employees.
     * @param department The department to delete.
     * @return true if successful, false if the department does not exist.
     * @throws NullPointerException if the department is null.
     */
    public boolean deleteDepartment(Department department) {
        if (department == null) {
            throw new NullPointerException("Department cannot be null");
        }
        if (!departments.remove(department)) {
            return false;
        }

        // Remove all employees associated with the department
        List<Employee> deptEmployees = department.getEmployees();
        employees.removeAll(deptEmployees);

        // Remove manager if not in deptEmployees
        Employee manager = department.getManager();
        if (manager != null && !deptEmployees.contains(manager)) {
            employees.remove(manager);
        }

        // Clear department's offices and headquarter
        department.getOffices().clear();
        department.setHeadquarter(null);
        department.setManager(null);

        return true;
    }

    /**
     * Lists departments without a manager.
     * @return List of departments with no manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as manager of a department.
     * @param employee The employee to assign.
     * @param department The target department.
     * @return true if successful, false if inputs are invalid or assignment is not possible.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!departments.contains(department) || !employees.contains(employee) || department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        if (!department.getEmployees().contains(employee)) {
            department.getEmployees().add(employee);
        }
        return true;
    }

    // Getters and setters
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees = new ArrayList<>();

    /**
     * Assigns an office as headquarter.
     * @param office The office to assign.
     * @return true if successful, false if office is invalid or headquarter already exists.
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
     * @return true if manager is assigned.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to remove.
     * @return true if employee was removed.
     */
    public boolean deleteEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to remove.
     * @return true if office was removed and headquarter updated if necessary.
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
        return Collections.unmodifiableList(offices);
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office headquarter) {
        this.headquarter = headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }
}

 class Office {
    // No specific fields defined in model
}

 class Employee {
    // No specific fields defined in model
}
/*=== COMPILE LOG ===
2025-06-27 12:57:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
