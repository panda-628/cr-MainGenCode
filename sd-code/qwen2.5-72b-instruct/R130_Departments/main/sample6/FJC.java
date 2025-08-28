import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company consisting of departments and employees.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Add a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Add an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Assign an office as the headquarters for a department.
     * @param departmentName The name of the department.
     * @param officeName The name of the office to assign as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(String departmentName, String officeName) {
        Department department = findDepartmentByName(departmentName);
        if (department == null) return false;

        Office office = department.findOfficeByName(officeName);
        if (office == null || department.getHeadquarters() != null) return false;

        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assign an employee as the manager of a specified department.
     * @param departmentName The name of the department.
     * @param employeeId The ID of the employee to assign as manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(String departmentName, int employeeId) {
        Department department = findDepartmentByName(departmentName);
        Employee employee = findEmployeeById(employeeId);

        if (department == null || employee == null || department.getManager() != null) return false;

        department.setManager(employee);
        return true;
    }

    /**
     * Delete a department and its associated offices and employees.
     * @param departmentName The name of the department to delete.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(String departmentName) {
        Department department = findDepartmentByName(departmentName);
        if (department == null) return false;

        departments.remove(department);
        employees.removeAll(department.getEmployees());
        return true;
    }

    /**
     * Verify whether a department has a manager assigned.
     * @param departmentName The name of the department.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager(String departmentName) {
        Department department = findDepartmentByName(departmentName);
        return department != null && department.getManager() != null;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments without managers, or null if all departments have managers.
     */
    public List<String> listDepartmentsWithoutManagers() {
        List<String> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department.getName());
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Helper methods
    private Department findDepartmentByName(String departmentName) {
        for (Department department : departments) {
            if (department.getName().equals(departmentName)) {
                return department;
            }
        }
        return null;
    }

    private Employee findEmployeeById(int employeeId) {
        for (Employee employee : employees) {
            if (employee.getId() == employeeId) {
                return employee;
            }
        }
        return null;
    }

    // Getters and setters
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
}

/**
 * Represents a department within a company.
 */
class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;
    private List<Employee> employees;

public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Office findOfficeByName(String officeName) {
        for (Office office : offices) {
            if (office.getName().equals(officeName)) {
                return office;
            }
        }
        return null;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents an office associated with a department.
 */
class Office {
    private String name;

public Office() {
    }
    public Office(String name) {
        this.name = name;
    }

    // Getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an employee who can be assigned as a manager or work in a department.
 */
class Employee {
    private int id;
    private String name;

public Employee() {
    }
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:28:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
