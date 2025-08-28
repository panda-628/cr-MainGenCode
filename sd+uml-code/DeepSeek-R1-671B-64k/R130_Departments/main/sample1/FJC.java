import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Deletes a department and its associated offices/employees from the company.
     * @param department The department to delete
     * @return true if deletion was successful, false if department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) return false;
        
        // Remove all offices
        List<Office> offices = new ArrayList<>(department.getOffices());
        for (Office office : offices) {
            department.deleteOffice(office);
        }
        
        // Remove manager from company
        Employee manager = department.getManager();
        if (manager != null) employees.remove(manager);
        
        departments.remove(department);
        return true;
    }

    /**
     * Assigns an employee as manager of a specified department.
     * @param employee The employee candidate
     * @param department Target department
     * @return true if successful, false if invalid employee/department or existing manager
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) return false;
        if (department.getManager() != null) return false;
        
        department.setManager(employee);
        return true;
    }

    /**
     * Lists departments without assigned managers.
     * @return List of unmanaged departments, or null if none exist
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) result.add(d);
        }
        return result.isEmpty() ? null : result;
    }

    // Getters and setters
    public List<Department> getDepartments() { return departments; }
    public List<Employee> getEmployees() { return employees; }
    public void addDepartment(Department d) { departments.add(d); }
    public void addEmployee(Employee e) { employees.add(e); }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as headquarters if valid.
     * @param office The office candidate
     * @return true if successful, false if invalid office or existing HQ
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (headquarter != null || !offices.contains(office)) return false;
        headquarter = office;
        return true;
    }

    /**
     * Checks if manager is assigned to this department.
     * @return true if manager exists
     */
    public boolean hasManager() {
        return manager != null;
    }

    // Office management
    public boolean deleteOffice(Office office) {
        boolean removed = offices.remove(office);
        if (removed && office.equals(headquarter)) headquarter = null;
        return removed;
    }

    // Getters and setters
    public void setOffice(Office o) { offices.add(o); }
    public List<Office> getOffices() { return offices; }
    public Office getHeadquarter() { return headquarter; }
    public Employee getManager() { return manager; }
    public void setManager(Employee e) { manager = e; }
}

class Employee {}

class Office {}
/*=== COMPILE LOG ===
2025-06-27 12:57:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
