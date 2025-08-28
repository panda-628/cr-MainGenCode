import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the company.
 */
class Employee {
    private String id;
    private String name;

    // Constructor
public Employee() {
    }
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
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
 * Represents an office where a department is located.
 */
class Office {
    private String id;
    private String location;

    // Constructor
public Office() {
    }
    public Office(String id, String location) {
        this.id = id;
        this.location = location;
    }

    // Getters and Setters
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
    private Office headquarters;
    private Employee manager;

    // Constructor
public Department() {
        this.offices = new ArrayList<>();
    }
    public Department(String id, String name) {
        this.id = id;
        this.name = name;
        this.offices = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Assigns an office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return True if successful, false if the office doesn't belong to the department or if a headquarters already exists.
     */
    public boolean setHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of this department.
     * @param manager The employee to be assigned as manager.
     * @return True if successful, false if a manager already exists.
     */
    public boolean setManager(Employee manager) {
        if (this.manager == null) {
            this.manager = manager;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents the company, which contains multiple departments.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    // Constructor
    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    // Getters and Setters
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

    /**
     * Assigns an office as the headquarters for a specified department.
     * @param department The department to assign the headquarters.
     * @param office The office to be assigned as headquarters.
     * @return True if successful, false if the office doesn't belong to the department or if a headquarters already exists.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (departments.contains(department)) {
            return department.setHeadquarters(office);
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager.
     * @param employee The employee to be assigned as manager.
     * @return True if successful, false if the department already has a manager or the employee doesn't exist in the company.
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
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            return true;
        }
        return false;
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
2025-06-29 09:06:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R130_Departments_sample9\src\FJC.java:129: 错误: 已在类 Department中定义了方法 setHeadquarters(Office)
    public boolean setHeadquarters(Office office) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R130_Departments_sample9\src\FJC.java:142: 错误: 已在类 Department中定义了方法 setManager(Employee)
    public boolean setManager(Employee manager) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R130_Departments_sample9\src\FJC.java:197: 错误: 不兼容的类型: void无法转换为boolean
            return department.setHeadquarters(office);
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R130_Departments_sample9\src\FJC.java:210: 错误: 不兼容的类型: void无法转换为boolean
            return department.setManager(employee);
                                        ^
4 个错误
=== END COMPILE LOG ===*/
