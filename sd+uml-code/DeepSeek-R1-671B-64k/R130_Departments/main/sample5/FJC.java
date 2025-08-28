import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company. Ensures bidirectional relationship with Company.
     * @param department The department to add.
     * @return true if added successfully, false if department already belongs to another company.
     */
    public boolean addDepartment(Department department) {
        if (department.getCompany() != null) return false;
        departments.add(department);
        department.setCompany(this);
        return true;
    }

    /**
     * Deletes a department and cleans up all associated relationships. Removes linked offices,
     * employees (including manager) and clears headquarters reference.
     * @param department The department to delete.
     * @return true if deletion was successful, false if department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) return false;
        
        // Clear headquarters first
        if (department.getHeadquarter() != null) {
            department.getHeadquarter().setHeadquarter(false);
        }
        
        // Remove all offices from department
        new ArrayList<>(department.getOffices()).forEach(office -> department.deleteOffice(office));
        
        // Remove manager from company employees
        Employee manager = department.getManager();
        if (manager != null) employees.remove(manager);
        
        departments.remove(department);
        department.setCompany(null);
        return true;
    }

    /**
     * Lists departments without an assigned manager.
     * @return List of unmanaged departments, null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = departments.stream()
            .filter(d -> !d.hasManager())
            .collect(Collectors.toList());
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as department manager after validating company membership
     * and existing manager status.
     * @param employee The employee to promote.
     * @param department The target department.
     * @return true if assignment successful, false for invalid employee/department or existing manager.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || 
            !departments.contains(department) || 
            department.hasManager()) return false;
            
        department.setManager(employee);
        return true;
    }

    // Basic accessors
    public List<Employee> getEmployees() { return Collections.unmodifiableList(employees); }
    public List<Department> getDepartments() { return Collections.unmodifiableList(departments); }
    public boolean addEmployee(Employee e) { return employees.add(e); }
    public boolean removeEmployee(Employee e) { return employees.remove(e); }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;
    private Company company;

    /**
     * Designates an office as headquarters. Validates office ownership and existing HQ status.
     * @param office The office to promote.
     * @return true if assignment successful, false for invalid office or existing HQ.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office) || headquarter != null) return false;
        headquarter = office;
        office.setHeadquarter(true);
        return true;
    }

    /**
     * Checks for existing manager assignment.
     * @return true if manager exists, false otherwise.
     */
    public boolean hasManager() { 
        return manager != null; 
    }

    /**
     * Removes an office from the department and clears HQ status if needed.
     * @param office The office to remove.
     * @return true if office was successfully removed.
     */
    public boolean deleteOffice(Office office) {
        if (!offices.remove(office)) return false;
        office.setDepartment(null);
        if (office == headquarter) {
            headquarter = null;
            office.setHeadquarter(false);
        }
        return true;
    }

    // Bidirectional relationship management
    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    // Accessors
    public List<Office> getOffices() { return Collections.unmodifiableList(offices); }
    public Office getHeadquarter() { return headquarter; }
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
}

 class Office {
    private Department department;
    private boolean isHeadquarter;

    // Bidirectional relationship management
    public void setDepartment(Department department) { this.department = department; }
    public Department getDepartment() { return department; }
    public void setHeadquarter(boolean isHeadquarter) { this.isHeadquarter = isHeadquarter; }
    public boolean isHeadquarter() { return isHeadquarter; }
}

 class Employee {
    // No additional attributes per model requirements
}
/*=== COMPILE LOG ===
2025-06-27 12:57:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
