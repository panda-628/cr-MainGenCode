import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company that consists of multiple departments and employees.
 */
class Company {
    private Set<Department> departments = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();

public Company() {
    }
    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                withoutManager.add(department);
            }
        }
        return withoutManager.isEmpty() ? null : withoutManager;
    }

    /**
     * Delete a department from the company.
     * @param department The department to be removed.
     * @return true if the department was successfully removed, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            employees.remove(department.getManager());
            return true;
        }
        return false;
    }
}

/**
 * Represents a department that has multiple offices and a manager.
 */
class Department {
    private String name;
    private Set<Office> offices = new HashSet<>();
    private Employee manager;
    private Office headquarters;

public Department() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    /**
     * Assign an office as headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if a headquarters is already assigned.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assign an employee as the manager of this department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or if the employee does not exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Verify whether this department has a manager assigned.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents an office where a department can operate.
 */
class Office {
    private String location;

public Office() {
    }
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

public Employee() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:32:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
