import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

public Company() {
    }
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
     * Assigns an employee as manager of a specified department.
     * The employee must belong to the company and be assigned to the department.
     * 
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return true if the manager is assigned successfully, false if the department
     *         already has a manager, the employee is not in the company, or the employee
     *         is not assigned to the department.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department == null || employee == null) {
            return false;
        }
        if (!departments.contains(department) || 
            !employees.contains(employee) || 
            !department.getEmployees().contains(employee) || 
            department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department and removes all its offices and employees from the company.
     * 
     * @param department The department to delete.
     * @return true if the department is deleted successfully, false if the department
     *         does not exist in the company.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        
        // Remove all employees of the department from the company
        List<Employee> employeesToRemove = new ArrayList<>(department.getEmployees());
        for (Employee employee : employeesToRemove) {
            employees.remove(employee);
            employee.setDepartment(null); // Clear employee's department reference
        }
        
        // Clear headquarters and offices
        department.setHeadquarters(null);
        department.getOffices().clear();
        department.getEmployees().clear();
        department.setManager(null);
        
        departments.remove(department);
        return true;
    }

    /**
     * Lists departments that have not been assigned a manager.
     * 
     * @return A list of departments without managers. Returns null if all departments
     *         have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarters;
    private List<Employee> employees = new ArrayList<>();
    private Employee manager;

public Department() {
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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Assigns an office as the headquarters of this department.
     * The office must belong to the department, and the department must not
     * already have a headquarters.
     * 
     * @param office The office to be set as headquarters.
     * @return true if the headquarters is assigned successfully, false if the office
     *         is not in the department or the department already has a headquarters.
     */
    public boolean setHeadquarters(Office office) {
        if (office != null && offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * 
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void addEmployee(Employee employee) {
        if (employee == null) return;
        // Remove employee from current department if any
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employee);
        }
        employees.add(employee);
        employee.setDepartment(this);
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (manager == employee) {
                manager = null;
            }
            employee.setDepartment(null);
        }
    }
}

 class Office {
    // No specific attributes required for the given computational requirements
public Office() {
    }
}

 class Employee {
    private Department department;

public Employee() {
    }
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:09:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample7\src\FJC.java:149: 错误: 已在类 Department中定义了方法 setHeadquarters(Office)
    public boolean setHeadquarters(Office office) {
                   ^
1 个错误
=== END COMPILE LOG ===*/
