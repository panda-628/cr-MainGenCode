import java.util.*;

/**
 * Represents an office in the company.
 */
class Office {
    private String name;

public Office() {
    }
    public Office(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Set<Office> offices = new HashSet<>();
    private Office headquarters;
    private Employee manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Office> getOffices() {
        return Collections.unmodifiableSet(offices);
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void removeOffice(Office office) {
        offices.remove(office);
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public boolean setHeadquarters(Office office) {
        if (!offices.contains(office)) {
            return false; // Office must belong to the department
        }
        this.headquarters = office;
        return true;
    }

    public Employee getManager() {
        return manager;
    }

    public boolean setManager(Employee manager) {
        if (this.manager != null) {
            return false; // Department already has a manager
        }
        this.manager = manager;
        return true;
    }

    public void removeManager() {
        this.manager = null;
    }
}

/**
 * Represents a company with departments and employees.
 */
class Company {
    private String name;
    private Set<Department> departments = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();

public Company() {
    }
    public Company(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Department> getDepartments() {
        return Collections.unmodifiableSet(departments);
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public Set<Employee> getEmployees() {
        return Collections.unmodifiableSet(employees);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to designate as the headquarters.
     * @return True if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (!departments.contains(department) || department.getHeadquarters() != null) {
            return false;
        }
        return department.setHeadquarters(office);
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to assign as the manager.
     * @return True if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (!departments.contains(department) || !employees.contains(employee)) {
            return false;
        }
        return department.setManager(employee);
    }

    /**
     * Deletes a department and its associated data.
     * @param department The department to delete.
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);
        if (department.getManager() != null) {
            employees.remove(department.getManager());
        }
        return true;
    }

    /**
     * Checks if a department has a manager assigned.
     * @param department The department to check.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists departments in the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:21:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
