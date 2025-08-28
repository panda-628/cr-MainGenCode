import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Assigns an office as the headquarters for a department.
     * The office must belong to the department.
     *
     * @param department The department to set the headquarters for.
     * @param office The office to be set as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
public Company() {
    }
    public boolean assignHeadquarter(Department department, Office office) {
        if (department.getHeadquarters() != null) {
            return false;
        }
        if (!department.getOffices().contains(office)) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * The employee must belong to the company and the department.
     *
     * @param department The department to set the manager for.
     * @param employee The employee to be set as manager.
     * @return true if successful, false if the department already has a manager, the employee doesn't exist in the company, or the employee is not in the department.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null) {
            return false;
        }
        if (!employees.contains(employee)) {
            return false;
        }
        if (!department.getEmployees().contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department: Removes the department and its offices (including headquarters), and then removes employees (including manager) from the company.
     *
     * @param department The department to delete.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.remove(department)) {
            return false;
        }

        for (Office office : new ArrayList<>(department.getOffices())) {
            department.removeOffice(office);
        }

        for (Employee employee : new ArrayList<>(department.getEmployees())) {
            employees.remove(employee);
            department.removeEmployee(employee);
        }

        return true;
    }

    /**
     * Verifies whether a department has a manager assigned.
     *
     * @param department The department to check.
     * @return true if the department has a manager assigned, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists departments without a manager.
     *
     * @return A list of departments without a manager. If all departments have managers, returns null.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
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

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addEmployee(Employee employee, Department department) {
        employees.add(employee);
        department.addEmployee(employee);
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private Office headquarters;
    private Employee manager;

public Department() {
    }
    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    public void removeOffice(Office office) {
        if (offices.remove(office)) {
            if (office.getDepartment() == this) {
                office.setDepartment(null);
            }
            if (headquarters == office) {
                headquarters = null;
            }
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (employee.getDepartment() == this) {
                employee.setDepartment(null);
            }
            if (manager == employee) {
                manager = null;
            }
        }
    }

    // Getters and setters
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

 class Office {
    private Department department;

    // Getters and setters
public Office() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.getOffices().remove(this);
        }
        this.department = department;
        if (department != null && !department.getOffices().contains(this)) {
            department.getOffices().add(this);
        }
    }
}

 class Employee {
    private Department department;

    // Getters and setters
public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.getEmployees().remove(this);
        }
        this.department = department;
        if (department != null && !department.getEmployees().contains(this)) {
            department.getEmployees().add(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:36:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
