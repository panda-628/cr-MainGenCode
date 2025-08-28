import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments and employees.
 */
class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param department the department to add
     * @return true if added successfully, false otherwise
     */
    public boolean addDepartment(Department department) {
        return this.departments.add(department);
    }

    /**
     * Deletes a department and all associated data.
     * @param department the department to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteDepartment(Department department) {
        if (!this.departments.contains(department)) {
            return false;
        }
        // Remove employees from the company
        for (Employee employee : department.getEmployees()) {
            this.employees.remove(employee);
        }
        // Clear department's data
        department.getEmployees().clear();
        department.getOffices().clear();
        department.setHeadquarter(null);
        department.setManager(null);
        // Remove department from the company
        this.departments.remove(department);
        return true;
    }

    /**
     * Lists departments without a manager.
     * @return list of departments without a manager, or null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : this.departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Gets all employees in the company.
     * @return list of employees
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(this.employees);
    }

    /**
     * Assigns an employee as manager of a department.
     * @param employee the employee to assign
     * @param department the department to assign to
     * @return true if successful, false otherwise
     */
    public boolean assignManager(Employee employee, Department department) {
        if (this.employees.contains(employee) && this.departments.contains(department)) {
            if (department.getManager() == null) {
                department.setManager(employee);
                department.addEmployee(employee);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets all departments in the company.
     * @return list of departments
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(this.departments);
    }

    /**
     * Adds an employee to the company.
     * @param employee the employee to add
     * @return true if added successfully, false otherwise
     */
    public boolean addEmployee(Employee employee) {
        return this.employees.add(employee);
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for this department.
     * @param office the office to assign
     * @return true if successful, false otherwise
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (this.offices.contains(office) && this.headquarter == null) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee the employee to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteEmployee(Employee employee) {
        return this.employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office the office to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteOffice(Office office) {
        return this.offices.remove(office);
    }

    /**
     * Gets all offices in the department.
     * @return list of offices
     */
    public List<Office> getOffices() {
        return new ArrayList<>(this.offices);
    }

    /**
     * Adds an office to the department.
     * @param office the office to add
     */
    public void setOffice(Office office) {
        this.offices.add(office);
    }

    /**
     * Gets the headquarter office.
     * @return the headquarter office
     */
    public Office getHeadquarter() {
        return this.headquarter;
    }

    /**
     * Gets the manager of the department.
     * @return the manager
     */
    public Employee getManager() {
        return this.manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager the manager to set
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Gets all employees in the department.
     * @return list of employees
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(this.employees);
    }

    /**
     * Adds an employee to the department.
     * @param employee the employee to add
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }
}

/**
 * Represents an office location.
 */
class Office {
    // Office class can have additional fields and methods as needed
}

/**
 * Represents an employee in the company.
 */
class Employee {
    // Employee class can have additional fields and methods as needed
}
/*=== COMPILE LOG ===
2025-06-28 16:11:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R130_Departments_sample3\src\FJC.java:41: 错误: 找不到符号
        department.setHeadquarter(null);
                  ^
  符号:   方法 setHeadquarter(<空值>)
  位置: 类型为Department的变量 department
1 个错误
=== END COMPILE LOG ===*/
