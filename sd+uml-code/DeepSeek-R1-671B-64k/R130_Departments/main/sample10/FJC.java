import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Add a department to the company.
     * @param department The department to add
     * @return true if added successfully, false if already exists
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) return false;
        return departments.add(department);
    }

    /**
     * Delete a department and its associated entities.
     * @param department The department to delete
     * @return true if deleted successfully, false if department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.remove(department)) return false;

        // Remove all department employees from company
        List<Employee> departmentEmployees = new ArrayList<>(department.getEmployees());
        employees.removeAll(departmentEmployees);

        // Remove manager if exists
        Employee manager = department.getManager();
        if (manager != null) employees.remove(manager);

        // Clear department offices
        new ArrayList<>(department.getOffices()).forEach(department::deleteOffice);
        return true;
    }

    /**
     * List departments without assigned managers.
     * @return List of departments without managers, or null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) result.add(dept);
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assign an employee as manager of a department.
     * @param employee The employee to promote
     * @param department The target department
     * @return true if assignment successful, false for invalid conditions
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) return false;
        return department.setManager(employee);
    }

    public List<Department> getDepartments() { return departments; }
    public List<Employee> getEmployees() { return employees; }
    public boolean addEmployee(Employee employee) { return employees.add(employee); }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assign an office as department headquarters.
     * @param office The office to promote
     * @return true if successful, false for invalid office or existing HQ
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) return false;
        headquarter = office;
        return true;
    }

    /**
     * Add an office to the department.
     * @param office The office to add
     */
    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    /**
     * Remove an office from the department.
     * @param office The office to remove
     * @return true if removed successfully
     */
    public boolean deleteOffice(Office office) {
        if (!offices.remove(office)) return false;
        office.setDepartment(null);
        if (headquarter == office) headquarter = null;
        return true;
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Remove an employee from the department.
     * @param employee The employee to remove
     * @return true if removed successfully
     */
    public boolean deleteEmployee(Employee employee) {
        if (!employees.remove(employee)) return false;
        employee.setDepartment(null);
        if (manager == employee) manager = null;
        return true;
    }

    /**
     * Assign a manager to the department.
     * @param manager The employee to assign as manager
     * @return true if assignment successful, false if already has manager
     */
    public boolean setManager(Employee manager) {
        if (this.manager != null || manager == null) return false;
        this.manager = manager;
        return true;
    }

    public boolean hasManager() { return manager != null; }
    public List<Office> getOffices() { return offices; }
    public Office getHeadquarter() { return headquarter; }
    public Employee getManager() { return manager; }
    public List<Employee> getEmployees() { return employees; }
}

 class Office {
    private Department department;

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}

 class Employee {
    private Department department;
    private Department managingDepartment;

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public Department getManagingDepartment() { return managingDepartment; }
    public void setManagingDepartment(Department managingDepartment) { 
        this.managingDepartment = managingDepartment; 
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:56:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
