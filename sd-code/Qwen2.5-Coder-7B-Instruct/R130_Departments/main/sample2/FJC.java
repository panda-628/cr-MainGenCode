import java.util.*;

/**
 * Represents an employee in the company.
 */
 class Employee {
    private String id;
    private String name;
    private Department department;

public Employee() {
    }
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Get the ID of the employee.
     * @return The ID of the employee.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Get the department the employee belongs to.
     * @return The department the employee belongs to.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Set the department the employee belongs to.
     * @param department The department the employee belongs to.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an office in the company.
 */
 class Office {
    private String id;
    private boolean isHeadquarters;
    private Set<Department> departments = new HashSet<>();

public Office() {
    }
    public Office(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the office.
     * @return The ID of the office.
     */
    public String getId() {
        return id;
    }

    /**
     * Check if the office is a headquarters.
     * @return true if the office is a headquarters, false otherwise.
     */
    public boolean isHeadquarters() {
        return isHeadquarters;
    }

    /**
     * Set the office as a headquarters.
     * @param isHeadquarters true if the office is a headquarters, false otherwise.
     */
    public void setHeadquarters(boolean isHeadquarters) {
        this.isHeadquarters = isHeadquarters;
    }

    /**
     * Add a department to the office.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Remove a department from the office.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Get the departments in the office.
     * @return A set of departments in the office.
     */
    public Set<Department> getDepartments() {
        return Collections.unmodifiableSet(departments);
    }
}

/**
 * Represents a department in the company.
 */
 class Department {
    private String id;
    private Office headquarters;
    private Employee manager;
    private Set<Employee> employees = new HashSet<>();
    private Set<Office> offices = new HashSet<>();

public Department() {
    }
    public Department(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the department.
     * @return The ID of the department.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the headquarters office of the department.
     * @return The headquarters office of the department.
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Set the headquarters office of the department.
     * @param headquarters The headquarters office of the department.
     */
    public void setHeadquarters(Office headquarters) {
        if (headquarters != null) {
            for (Office office : this.offices) {
                office.removeDepartment(this);
            }
            this.headquarters = headquarters;
            headquarters.addDepartment(this);
        }
    }

    /**
     * Check if the department has a manager assigned.
     * @return true if the department has a manager assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Get the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Set the manager of the department.
     * @param manager The manager of the department.
     */
    public void setManager(Employee manager) {
        if (manager != null) {
            for (Employee emp : this.employees) {
                emp.setDepartment(null);
            }
            this.manager = manager;
            manager.setDepartment(this);
        }
    }

    /**
     * Add an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (employee != null) {
            employee.setDepartment(this);
            employees.add(employee);
        }
    }

    /**
     * Remove an employee from the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (employee != null) {
            employee.setDepartment(null);
            employees.remove(employee);
        }
    }

    /**
     * Get the employees in the department.
     * @return A set of employees in the department.
     */
    public Set<Employee> getEmployees() {
        return Collections.unmodifiableSet(employees);
    }

    /**
     * Add an office to the department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        if (office != null) {
            this.offices.add(office);
        }
    }

    /**
     * Remove an office from the department.
     * @param office The office to remove.
     */
    public void removeOffice(Office office) {
        if (office != null) {
            this.offices.remove(office);
        }
    }

    /**
     * Get the offices of the department.
     * @return A set of offices in the department.
     */
    public Set<Office> getOffices() {
        return Collections.unmodifiableSet(offices);
    }
}

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private Set<Department> departments = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();

    /**
     * Add an employee to the company.
     * @param employee The employee to add.
     * @return true if the employee was added successfully, false otherwise.
     */
public Company() {
    }
    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }

    /**
     * Remove an employee from the company.
     * @param employee The employee to remove.
     * @return true if the employee was removed successfully, false otherwise.
     */
    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Check if an employee belongs to the company.
     * @param employee The employee to check.
     * @return true if the employee belongs to the company, false otherwise.
     */
    public boolean hasEmployee(Employee employee) {
        return employees.contains(employee);
    }

    /**
     * Assign an office as headquarters for a department.
     * @param department The department to assign the office to.
     * @param office The office to assign as headquarters.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (department != null && office != null && office.getDepartments().contains(department)) {
            department.setHeadquarters(office);
            return true;
        }
        return false;
    }

    /**
     * Assign an employee as manager of a specified department.
     * @param department The department to assign the manager to.
     * @param manager The employee to assign as manager.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee manager) {
        if (department != null && manager != null && employees.contains(manager)) {
            department.setManager(manager);
            return true;
        }
        return false;
    }

    /**
     * Delete a department: Remove the department and its offices (including headquarters), and then remove employees (including manager) from the company.
     * @param department The department to delete.
     * @return true if the deletion was successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (department != null) {
            for (Office office : department.getOffices()) {
                office.removeDepartment(department);
            }
            department.setHeadquarters(null);
            department.setManager(null);
            for (Employee employee : department.getEmployees()) {
                employee.setDepartment(null);
            }
            return departments.remove(department);
        }
        return false;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments that have not been assigned a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:50:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
