import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Assigns a manager to a specified department.
     * @param dept The department to assign the manager to.
     * @param manager The employee to be assigned as manager.
     * @return true if assignment is successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
public Company() {
    }
    public boolean assignManager(Department dept, Employee manager) {
        if (!departments.contains(dept) || 
            !employees.contains(manager) || 
            dept.getManager() != null || 
            !dept.getEmployees().contains(manager)) {
            return false;
        }
        dept.setManager(manager);
        return true;
    }

    /**
     * Deletes a department and removes its employees from the company.
     * @param dept The department to delete.
     * @return true if deletion is successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department dept) {
        if (!departments.contains(dept)) {
            return false;
        }
        
        // Remove employees of the department from the company
        List<Employee> deptEmployees = new ArrayList<>(dept.getEmployees());
        for (Employee emp : deptEmployees) {
            employees.remove(emp);
            emp.setDepartment(null); // Clear employee's department reference
        }
        
        departments.remove(dept);
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Getters and Setters
    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    public void addDepartment(Department dept) {
        if (!departments.contains(dept)) {
            departments.add(dept);
        }
    }

    public void removeDepartment(Department dept) {
        departments.remove(dept);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void addEmployee(Employee emp) {
        if (!employees.contains(emp)) {
            employees.add(emp);
        }
    }

    public void removeEmployee(Employee emp) {
        employees.remove(emp);
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private List<Employee> employees = new ArrayList<>();
    private Employee manager;

    /**
     * Assigns an office as the department's headquarter.
     * @param office The office to be set as headquarter.
     * @return true if assignment is successful, false if the office isn't in the department or a headquarter already exists.
     */
public Department() {
    }
    public boolean assignHeadquarter(Office office) {
        if (headquarter != null || !offices.contains(office)) {
            return false;
        }
        headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    // Getters and Setters
    public List<Office> getOffices() {
        return Collections.unmodifiableList(offices);
    }

    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    public void removeOffice(Office office) {
        offices.remove(office);
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    void internalAddEmployee(Employee emp) {
        if (!employees.contains(emp)) {
            employees.add(emp);
        }
    }

    void internalRemoveEmployee(Employee emp) {
        employees.remove(emp);
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

 class Employee {
    private Department department;

    // Maintain bidirectional relationship with Department
public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department newDept) {
        if (department == newDept) {
            return;
        }
        
        Department oldDept = this.department;
        this.department = newDept;
        
        if (oldDept != null) {
            oldDept.internalRemoveEmployee(this);
        }
        
        if (newDept != null) {
            newDept.internalAddEmployee(this);
        }
    }
}

 class Office {
    // No specific attributes required for the given requirements
public Office() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:36:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
