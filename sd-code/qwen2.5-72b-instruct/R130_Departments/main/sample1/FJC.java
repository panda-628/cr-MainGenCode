import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
class Employee {
    private String id;
    private String name;

public Employee() {
    }
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an office where departments are located.
 */
class Office {
    private String id;
    private String location;

public Office() {
    }
    public Office(String id, String location) {
        this.id = id;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private String id;
    private String name;
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees;

public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }
    public Department(String id, String name) {
        this.id = id;
        this.name = name;
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public boolean setHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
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
 * Represents the company containing departments and employees.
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
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as the headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarter(Department department, Office office) {
        if (departments.contains(department) && department.getOffices().contains(office)) {
            return department.setHeadquarter(office);
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as the manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (departments.contains(department) && employees.contains(employee)) {
            return department.setManager(employee);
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
            departments.remove(department);
            // Remove all employees associated with the department
            employees.removeIf(employee -> department.getEmployees().contains(employee));
            return true;
        }
        return false;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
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
2025-06-29 09:20:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
