import java.util.ArrayList;
import java.util.List;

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
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;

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

    public List<Office> getOffices() {
        return offices;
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
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    public Employee getManager() {
        return manager;
    }

    public boolean setManager(Employee manager) {
        if (this.manager == null) {
            this.manager = manager;
            return true;
        }
        return false;
    }

    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents the company.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public List<Employee> getEmployees() {
        return employees;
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
     * @param office The office to be assigned as headquarters.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (departments.contains(department) && department.getOffices().contains(office)) {
            return department.setHeadquarters(office);
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (departments.contains(department) && employees.contains(employee)) {
            return department.setManager(employee);
        }
        return false;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            // Remove employees (including manager)
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
            }
            // Remove offices
            department.getOffices().clear();
            // Remove department
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Checks if a department has a manager assigned.
     * @param department The department to check.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.hasManager();
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:19:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
