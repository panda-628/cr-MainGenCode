import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    // Helper methods to add entities
public Company() {
    }
    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void addOfficeToDepartment(Department department, Office office) {
        if (departments.contains(department)) {
            department.addOffice(office);
        }
    }

    /**
     * Assigns an employee to a department, maintaining bidirectional relationships.
     * Removes the employee from their current department if applicable.
     *
     * @param employee      The employee to assign.
     * @param newDepartment The department to assign the employee to.
     * @return true if successful, false if the employee or department is not in the company.
     */
    public boolean assignEmployeeToDepartment(Employee employee, Department newDepartment) {
        if (!employees.contains(employee) || !departments.contains(newDepartment)) {
            return false;
        }
        
        Department currentDepartment = employee.getDepartment();
        if (currentDepartment != null) {
            currentDepartment.removeEmployee(employee);
        }
        newDepartment.addEmployee(employee);
        return true;
    }

    /**
     * Assigns an office as the headquarters for a department.
     * The office must exist in the department's offices.
     *
     * @param department The department to assign the headquarters to.
     * @param office     The office to set as headquarters.
     * @return true if assignment is successful, false if the office isn't in the department or a headquarters already exists.
     */
    public boolean assignHeadquarter(Department department, Office office) {
        if (!departments.contains(department) || !department.getOffices().contains(office)) {
            return false;
        }
        if (department.getHeadquarters() != null) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of a department.
     * The employee must exist in the company and be assigned to the department.
     *
     * @param department The department to assign the manager to.
     * @param employee   The employee to set as manager.
     * @return true if assignment is successful, false if the department has a manager or the employee isn't valid.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (!departments.contains(department) || !employees.contains(employee) || 
            !department.getEmployees().contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department, removing its offices, employees (including manager), and references.
     *
     * @param department The department to delete.
     * @return true if deletion is successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        
        // Remove employees from the company and clear their department references
        List<Employee> employeesToRemove = new ArrayList<>(department.getEmployees());
        for (Employee emp : employeesToRemove) {
            department.removeEmployee(emp);
            employees.remove(emp);
        }
        
        // Clear headquarters and manager references
        department.setHeadquarters(null);
        department.setManager(null);
        
        // Remove the department
        departments.remove(department);
        return true;
    }

    /**
     * Checks if a department has a manager assigned.
     *
     * @param department The department to check.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists departments without a manager.
     *
     * @return List of departments without managers, or null if all have managers.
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

    // Getters and Setters
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private Office headquarters;
    private Employee manager;

    /**
     * Adds an office to the department.
     *
     * @param office The office to add.
     */
public Department() {
    }
    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    /**
     * Removes an office from the department and clears headquarters if applicable.
     *
     * @param office The office to remove.
     */
    public void removeOffice(Office office) {
        if (offices.remove(office) && office.equals(headquarters)) {
            headquarters = null;
        }
    }

    /**
     * Adds an employee to the department and sets their department reference.
     *
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            return;
        }
        employees.add(employee);
        if (employee.getDepartment() != this) {
            employee.setDepartment(this);
        }
    }

    /**
     * Removes an employee from the department and clears their department reference.
     * Unsets the manager if the employee is the current manager.
     *
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (!employees.remove(employee)) {
            return;
        }
        if (employee.getDepartment() == this) {
            employee.setDepartment(null);
        }
        if (manager != null && manager.equals(employee)) {
            manager = null;
        }
    }

    // Getters and Setters
    public List<Office> getOffices() {
        return Collections.unmodifiableList(offices);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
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
    // Minimal attributes for identification
    private String id;

public Office() {
    }
    public Office(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

 class Employee {
    private Department department;

    // Package-private setter for bidirectional updates
public Employee() {
    }
    void setDepartment(Department department) {
        this.department = department;
    }

    // Getters
    public Department getDepartment() {
        return department;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:29:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
