import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Represents a company with departments and employees.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    /**
     * Constructs a new Company instance.
     */
    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Gets the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Gets the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Deletes a specified department from the company.
     * Removes the department, its offices, and all its employees (including the manager) from the company.
     * @param dept The department to be deleted.
     * @return true if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department dept) {
        if (!departments.contains(dept)) {
            return false;
        }
        departments.remove(dept);
        // Remove all employees belonging to this department from the company's employees
        Iterator<Employee> empIterator = employees.iterator();
        while (empIterator.hasNext()) {
            Employee emp = empIterator.next();
            if (emp.getDepartment() != null && emp.getDepartment().equals(dept)) {
                empIterator.remove();
            }
        }
        return true;
    }

    /**
     * Lists all departments in the company that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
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

    /**
     * Adds a department to the company.
     * @param dept The department to be added.
     */
    public void addDepartment(Department dept) {
        departments.add(dept);
    }

    /**
     * Adds an employee to the company.
     * @param emp The employee to be added.
     */
    public void addEmployee(Employee emp) {
        employees.add(emp);
    }
}

/**
 * Represents a department within a company, which may have offices and a manager.
 */
class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;
    private Company company;

    /**
     * Constructs a new Department instance.
     * @param name The name of the department.
     * @param company The company this department belongs to.
     */
public Department() {
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
    }
    public Department(String name, Company company) {
        this.name = name;
        this.company = company;
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
    }

    /**
     * Gets the name of the department.
     * @return The department's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Gets the headquarters office of the department.
     * @return The headquarters office, or null if not set.
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Gets the manager of the department.
     * @return The manager, or null if not assigned.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Gets the company this department belongs to.
     * @return The company instance.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Assigns an office as the headquarters of this department.
     * The office must be part of this department's offices.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false otherwise.
     */
    public boolean assignHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        if (headquarters != null) {
            return false;
        }
        this.headquarters = office;
        return true;
    }

    /**
     * Assigns an employee as the manager of this department.
     * The employee must belong to the company.
     * @param emp The employee to be assigned as manager.
     * @return true if successful, false otherwise.
     */
    public boolean assignManager(Employee emp) {
        if (emp == null || !company.getEmployees().contains(emp)) {
            return false;
        }
        if (this.manager != null) {
            return false;
        }
        this.manager = emp;
        emp.setDepartment(this);
        return true;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Adds an office to this department.
     * @param office The office to be added.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }
}

/**
 * Represents an employee of the company.
 */
class Employee {
    private String name;
    private Department department;

    /**
     * Constructs a new Employee instance.
     * @param name The employee's name.
     */
public Employee() {
        this.department = null;
    }
    public Employee(String name) {
        this.name = name;
        this.department = null;
    }

    /**
     * Gets the employee's name.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the department the employee belongs to.
     * @return The department, or null if not assigned.
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Sets the department for this employee.
     * @param department The department to be assigned.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an office location.
 */
class Office {
    private String location;

    /**
     * Constructs a new Office instance.
     * @param location The office location.
     */
public Office() {
    }
    public Office(String location) {
        this.location = location;
    }

    /**
     * Gets the office location.
     * @return The location string.
     */
    public String getLocation() {
        return location;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:18:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
