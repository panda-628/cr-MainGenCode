import java.util.*;

/**
 * Represents an office where departments are located.
 */
class Office {
    private String name;
    private Department department;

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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private Department department;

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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private String name;
    private Employee manager;
    private List<Office> offices;
    private Office headquarters;

public Department() {
        this.offices = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Office> getOffices() {
        return Collections.unmodifiableList(offices);
    }

    public boolean addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
            return true;
        }
        return false;
    }

    public boolean removeOffice(Office office) {
        if (offices.contains(office)) {
            offices.remove(office);
            office.setDepartment(null);
            return true;
        }
        return false;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public boolean setHeadquarters(Office office) {
        if (offices.contains(office)) {
            this.headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents the company containing departments, employees, and offices.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return Collections.unmodifiableList(departments);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            return true;
        }
        return false;
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (departments.contains(department) && department.getOffices().contains(office) && department.getHeadquarters() == null) {
            return department.setHeadquarters(office);
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (departments.contains(department) && employees.contains(employee) && !department.hasManager()) {
            department.setManager(employee);
            employee.setDepartment(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department and its associated data.
     * @param department The department to delete.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove employees associated with the department
            employees.removeIf(employee -> employee.getDepartment() == department);

            // Remove the department and its offices
            departments.remove(department);
            department.getOffices().forEach(office -> office.setDepartment(null));
            return true;
        }
        return false;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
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
2025-06-29 09:23:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
