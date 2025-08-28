import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents an employee with a name and ID.
 */
 class Employee {
    private String name;
    private int id;

    /**
     * Constructor to initialize an employee.
     * @param name The name of the employee.
     * @param id The ID of the employee.
     */
public Employee() {
    }
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }
}

/**
 * Represents an office with a location and ID.
 */
 class Office {
    private String location;
    private int id;
    private Department department;

    /**
     * Constructor to initialize an office.
     * @param location The location of the office.
     * @param id The ID of the office.
     */
public Office() {
    }
    public Office(String location, int id) {
        this.location = location;
        this.id = id;
    }

    // Getter for location
    public String getLocation() {
        return location;
    }

    // Setter for location
    public void setLocation(String location) {
        this.location = location;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for department
    public Department getDepartment() {
        return department;
    }

    // Setter for department
    public void setDepartment(Department department) {
        this.department = department;
    }
}

/**
 * Represents a department with a name, ID, manager, and list of offices.
 */
 class Department {
    private String name;
    private int id;
    private Employee manager;
    private Set<Office> offices;

    /**
     * Constructor to initialize a department.
     * @param name The name of the department.
     * @param id The ID of the department.
     */
public Department() {
        this.offices = new HashSet<>();
    }
    public Department(String name, int id) {
        this.name = name;
        this.id = id;
        this.offices = new HashSet<>();
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for manager
    public Employee getManager() {
        return manager;
    }

    // Setter for manager
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    // Getter for offices
    public Set<Office> getOffices() {
        return offices;
    }

    // Setter for offices
    public void setOffices(Set<Office> offices) {
        this.offices = offices;
    }

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to assign as headquarters.
     * @return True if successful, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (!offices.contains(office) || hasHeadquarters()) {
            return false;
        }
        for (Office o : offices) {
            o.setDepartment(null);
        }
        office.setDepartment(this);
        return true;
    }

    /**
     * Checks if the department has a headquarters assigned.
     * @return True if a headquarters is assigned, false otherwise.
     */
    public boolean hasHeadquarters() {
        for (Office o : offices) {
            if (o.getDepartment() == this) {
                return true;
            }
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of the department.
     * @param employee The employee to assign as manager.
     * @return True if successful, false otherwise.
     */
    public boolean assignManager(Employee employee) {
        if (manager != null || !employee.getCompany().getEmployees().contains(employee)) {
            return false;
        }
        manager = employee;
        return true;
    }
}

/**
 * Represents a company with a list of departments and offices.
 */
 class Company {
    private List<Department> departments;
    private List<Office> offices;
    private Set<Employee> employees;

    /**
     * Constructor to initialize a company.
     */
    public Company() {
        this.departments = new ArrayList<>();
        this.offices = new ArrayList<>();
        this.employees = new HashSet<>();
    }

    // Getter for departments
    public List<Department> getDepartments() {
        return departments;
    }

    // Setter for departments
    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    // Getter for offices
    public List<Office> getOffices() {
        return offices;
    }

    // Setter for offices
    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    // Getter for employees
    public Set<Employee> getEmployees() {
        return employees;
    }

    // Setter for employees
    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return True if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        for (Office office : department.getOffices()) {
            office.setDepartment(null);
        }
        department.setManager(null);
        departments.remove(department);
        return true;
    }

    /**
     * Lists departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample8\src\FJC.java:188: 错误: 找不到符号
        if (manager != null || !employee.getCompany().getEmployees().contains(employee)) {
                                        ^
  符号:   方法 getCompany()
  位置: 类型为Employee的变量 employee
1 个错误
=== END COMPILE LOG ===*/
