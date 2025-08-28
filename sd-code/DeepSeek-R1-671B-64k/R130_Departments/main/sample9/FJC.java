import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

public Company() {
    }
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

    /**
     * Assign headquarters office to a department.
     * Validates the office exists in the department and HQ not already set.
     * 
     * @param department Target department for HQ assignment
     * @param office Office to be set as headquarters
     * @return true if successful, false if office not in department or HQ exists
     */
    public boolean assignHeadquarter(Department department, Office office) {
        if (department == null || office == null) return false;
        return department.setHeadquarters(office);
    }

    /**
     * Assign manager to a department.
     * Validates employee exists in company and manager not already assigned.
     * 
     * @param department Target department for manager assignment
     * @param employee Employee to be set as manager
     * @return true if successful, false if manager exists or employee not in company
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department == null || employee == null) return false;
        if (!employees.contains(employee)) return false;
        return department.setManager(employee);
    }

    /**
     * Delete a department and associated entities.
     * Removes department, its offices, and employees (including manager).
     * 
     * @param department Department to delete
     * @return true if successful, false if department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (department == null || !departments.contains(department)) return false;
        
        // Remove employees associated with department
        List<Employee> toRemove = new ArrayList<>();
        for (Employee emp : employees) {
            if (department.equals(emp.getDepartment())) {
                toRemove.add(emp);
            }
        }
        employees.removeAll(toRemove);
        
        // Clear department references
        department.setManager(null);
        department.setHeadquarters(null);
        department.getOffices().clear();
        
        // Remove department
        departments.remove(department);
        return true;
    }

    /**
     * Get departments without assigned managers.
     * 
     * @return List of departments without managers, or null if all have managers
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
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarters;
    private Employee manager;

public Department() {
    }
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public Employee getManager() {
        return manager;
    }

    /**
     * Check if department has a manager assigned.
     * 
     * @return true if manager exists, false otherwise
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Set headquarters office for this department.
     * Validates office exists in department and HQ not already set.
     * 
     * @param office Office to be set as headquarters
     * @return true if successful, false if office not found or HQ exists
     */
    public boolean setHeadquarters(Office office) {
        if (headquarters != null || !offices.contains(office)) return false;
        headquarters = office;
        return true;
    }

    /**
     * Set manager for this department.
     * Validates manager not already assigned.
     * 
     * @param manager Employee to be set as manager
     * @return true if successful, false if manager exists
     */
    public boolean setManager(Employee manager) {
        if (this.manager != null) return false;
        this.manager = manager;
        // Set back-reference
        if (manager != null) {
            manager.setDepartment(this);
        }
        return true;
    }

    public void addOffice(Office office) {
        if (office != null && !offices.contains(office)) {
            offices.add(office);
        }
    }
}

 class Employee {
    private Department department;

public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    /**
     * Set department for this employee.
     * Maintains bidirectional relationship by updating department's employee references.
     * 
     * @param department New department assignment
     */
    public void setDepartment(Department department) {
        if (this.department == department) return;
        
        // Clear previous department reference
        if (this.department != null && this.department.getManager() == this) {
            this.department.setManager(null);
        }
        
        // Set new department
        this.department = department;
    }
}

 class Office {
    // Identifier for equality checks
    private final String id;
    
public Office() {
    }
    public Office(String id) {
        this.id = id;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Office office = (Office) o;
        return id.equals(office.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:34:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
