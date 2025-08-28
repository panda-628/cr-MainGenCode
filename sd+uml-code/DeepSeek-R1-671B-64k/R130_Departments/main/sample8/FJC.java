import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department the department to add
     * @return true if added successfully, false if department already exists
     */
    public boolean addDepartment(Department department) {
        return !departments.contains(department) && departments.add(department);
    }

    /**
     * Deletes a department and removes associated offices and employees.
     * @param department the department to delete
     * @return true if deleted successfully, false if department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.remove(department)) return false;
        
        Employee manager = department.getManager();
        if (manager != null) employees.remove(manager);
        
        return true;
    }

    /**
     * Lists departments without managers.
     * @return list of departments with no manager, null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) result.add(dept);
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as department manager.
     * @param employee the employee to assign
     * @param department the target department
     * @return true if successful, false if employee not in company or department already managed
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || department.hasManager()) return false;
        department.setManager(employee);
        return true;
    }

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Adds an employee to the company.
     * @param employee the employee to add
     * @return true if added successfully, false if employee already exists
     */
    public boolean addEmployee(Employee employee) {
        return !employees.contains(employee) && employees.add(employee);
    }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Designates an office as headquarters.
     * @param office the office to promote
     * @return true if successful, false if invalid office or existing headquarters
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if department has a manager.
     * @return true if manager is assigned
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Removes manager from department.
     * @param employee the manager to remove
     * @return true if manager was removed, false if employee wasn't manager
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from department.
     * @param office the office to remove
     * @return true if office was removed and updated headquarters
     */
    public boolean deleteOffice(Office office) {
        boolean removed = offices.remove(office);
        if (removed) {
            office.setDepartment(null);
            if (headquarter == office) headquarter = null;
        }
        return removed;
    }

    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Adds office to department and sets bidirectional relationship.
     * @param office the office to add
     */
    public void setOffice(Office office) {
        if (office != null && !offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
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
    private Department department;

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Employee {
    // Base employee class with identity management
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj); // Use object identity for simplicity
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:57:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
