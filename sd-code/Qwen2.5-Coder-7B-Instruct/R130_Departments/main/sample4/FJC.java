import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Assigns an office as headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as headquarters.
     * @return True if successful, false otherwise.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (!department.getOffices().contains(office)) {
            return false;
        }
        if (department.hasHeadquarters()) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return True if successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (!this.employees.contains(employee)) {
            return false;
        }
        if (department.hasManager()) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department and its offices and employees from the company.
     * @param department The department to delete.
     * @return True if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!this.departments.contains(department)) {
            return false;
        }
        this.departments.remove(department);
        return true;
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
     * Lists departments that have not been assigned a manager.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManagers() {
        List<Department> result = new ArrayList<>();
        for (Department department : this.departments) {
            if (!department.hasManager()) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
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
    private Office headquarters;
    private Employee manager;
    private List<Office> offices;
    private List<Employee> employees;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Assigns an office as headquarters for the department.
     * @param office The office to be assigned as headquarters.
     */
    public void setHeadquarters(Office office) {
        this.headquarters = office;
    }

    /**
     * Assigns an employee as manager of the department.
     * @param employee The employee to be assigned as manager.
     */
    public void setManager(Employee employee) {
        this.manager = employee;
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        this.offices.add(office);
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    /**
     * Checks if the department has a headquarters assigned.
     * @return True if the department has a headquarters, false otherwise.
     */
    public boolean hasHeadquarters() {
        return this.headquarters != null;
    }

    // Getters and setters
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

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Represents an office within a company.
 */
 class Office {
    private List<Department> departments;

    public Office() {
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the office.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    // Getters and setters
    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

/**
 * Represents an employee within a company.
 */
 class Employee {
    private String name;
    private List<Department> departments;

public Employee() {
        this.departments = new ArrayList<>();
    }
    public Employee(String name) {
        this.name = name;
        this.departments = new ArrayList<>();
    }

    /**
     * Adds a department to the employee's list of departments.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}

/**
 * Represents a manager within a company.
 */
 class Manager extends Employee {
public Manager() {
    }
    public Manager(String name) {
        super(name);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample4\src\FJC.java:172: 错误: 已在类 Department中定义了方法 setHeadquarters(Office)
    public void setHeadquarters(Office headquarters) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample4\src\FJC.java:180: 错误: 已在类 Department中定义了方法 setManager(Employee)
    public void setManager(Employee manager) {
                ^
2 个错误
=== END COMPILE LOG ===*/
