import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private int id;

    /**
     * Constructor for Employee.
     * @param name The name of the employee.
     * @param id The unique identifier of the employee.
     */
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The new name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the unique identifier of the employee.
     * @return The unique identifier of the employee.
     */
    public int getId() {
        return id;
    }

    /**
     * Set the unique identifier of the employee.
     * @param id The new unique identifier of the employee.
     */
    public void setId(int id) {
        this.id = id;
    }
}

/**
 * Represents an office in the company.
 */
class Office {
    private String address;

    /**
     * Constructor for Office.
     * @param address The address of the office.
     */
    public Office(String address) {
        this.address = address;
    }

    /**
     * Get the address of the office.
     * @return The address of the office.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the office.
     * @param address The new address of the office.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    /**
     * Constructor for Department.
     */
    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assign an office as the headquarter for the department.
     * @param office The office to be assigned as headquarter.
     * @return true if successful, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Check if a manager is assigned to the department.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Delete an employee from the department.
     * @param employee The employee to be deleted.
     * @return true if successful, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        // Assuming the company will handle deletion from the company's employee list
        return true;
    }

    /**
     * Delete an office from the department.
     * @param office The office to be deleted.
     * @return true if successful, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (offices.remove(office)) {
            if (headquarter == office) {
                headquarter = null;
            }
            return true;
        }
        return false;
    }

    /**
     * Get the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Set the office for the department.
     * @param office The office to be set.
     */
    public void setOffice(Office office) {
        this.offices.add(office);
    }

    /**
     * Get the headquarter office of the department.
     * @return The headquarter office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Get the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }
}

/**
 * Represents the company, which contains departments and employees.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    /**
     * Constructor for Company.
     */
    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Add a department to the company.
     * @param department The department to be added.
     * @return true if successful, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Delete a department from the company.
     * @param department The department to be deleted.
     * @return true if successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            department.getOffices().clear(); // Clear offices
            department.setOffice(null); // Clear headquarter
            department.setManager(null); // Clear manager
            return true;
        }
        return false;
    }

    /**
     * List departments without managers.
     * @return The list of departments without managers, or null if all have managers.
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

    /**
     * Get the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assign an employee as the manager of a specified department.
     * @param employee The employee to be assigned as manager.
     * @param department The department for which the manager is being assigned.
     * @return true if successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && !department.hasManager()) {
            department.setManager(employee);
            return true;
        }
        return false;
    }

    /**
     * Get the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return departments;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:27:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample1\src\FJC.java:212: 错误: 找不到符号
            department.setManager(null); // Clear manager
                      ^
  符号:   方法 setManager(<空值>)
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample1\src\FJC.java:248: 错误: 找不到符号
            department.setManager(employee);
                      ^
  符号:   方法 setManager(Employee)
  位置: 类型为Department的变量 department
2 个错误
=== END COMPILE LOG ===*/
