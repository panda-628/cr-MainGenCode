import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages departments and employees.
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

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (departments.contains(department) && employees.contains(employee)) {
            if (department.getManager() == null) {
                department.setManager(employee);
                return true;
            }
        }
        return false;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to be deleted.
     * @return true if the deletion is successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            // Remove employees related to the department
            if (department.getManager() != null) {
                employees.remove(department.getManager());
            }
            department.getEmployees().forEach(employees::remove);
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManagers() {
        List<Department> unassigned = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                unassigned.add(dept);
            }
        }
        return unassigned.isEmpty() ? null : unassigned;
    }
}

/**
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Employee manager;
    private List<Office> offices;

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

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Office> getOffices() {
        return offices;
    }

    /**
     * Assigns an office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && manager == null) {
            office.setHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Adds an office to the department.
     * @param office The office to be added.
     */
    public void addOffice(Office office) {
        offices.add(office);
        office.setDepartment(this);
    }

    /**
     * Adds an employee to the department.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employee.setDepartment(this);
    }
}

/**
 * Represents an office located in a department.
 */
class Office {
    private String location;
    private boolean isHeadquarter;
    private Department department;

public Office() {
        this.isHeadquarter = false;
    }
    public Office(String location) {
        this.location = location;
        this.isHeadquarter = false;
    }

    public String getLocation() {
        return location;
    }

    public boolean isHeadquarter() {
        return isHeadquarter;
    }

    public void setHeadquarter(boolean isHeadquarter) {
        this.isHeadquarter = isHeadquarter;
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:14:48
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R130_Departments_sample9\src\FJC.java:52: 错误: 找不到符号
            department.getEmployees().forEach(employees::remove);
                      ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
1 个错误
=== END COMPILE LOG ===*/
