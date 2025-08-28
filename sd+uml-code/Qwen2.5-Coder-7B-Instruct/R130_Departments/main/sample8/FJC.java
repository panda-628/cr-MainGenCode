import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a company with departments, offices, and employees.
 */
 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to be added.
     * @return true if the department is added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to be deleted.
     * @return true if the department is deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            department.getOffices().forEach(office -> office.setDepartment(null));
            department.setOffice(null);
            department.setManager(null);
            employees.removeAll(department.getEmployees());
            return true;
        }
        return false;
    }

    /**
     * Lists departments without a manager.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        return departments.stream()
                .filter(Department::hasManager)
                .toList();
    }

    /**
     * Returns the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee The employee to be assigned as the manager.
     * @param department The department to assign the manager to.
     * @return true if the manager is assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.hasManager() || !employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }
}

/**
 * Represents a department with offices, a headquarter, and a manager.
 */
class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to be assigned as the headquarters.
     * @return true if the office is assigned as the headquarters successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        this.headquarter = office;
        return true;
    }

    /**
     * Checks if a department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to be deleted.
     * @return true if the employee is deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to be deleted.
     * @return true if the office is deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        if (offices.remove(office)) {
            if (office == headquarter) {
                headquarter = null;
            }
            return true;
        }
        return false;
    }

    /**
     * Returns the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets an office as a part of the department.
     * @param office The office to be set.
     */
    public void setOffice(Office office) {
        this.offices.add(office);
    }

    /**
     * Returns the headquarters office.
     * @return The headquarters office.
     */
    public Office getHeadquarter() {
        return headquarter;
    }

    /**
     * Returns the manager of the department.
     * @return The manager.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The manager to be set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

/**
 * Represents a physical office.
 */
class Office {
    private Department department;

    /**
     * Sets the department associated with this office.
     * @param department The department to be set.
     */
    public void setDepartment(Department department) {
        this.department = department;
    }

    /**
     * Returns the department associated with this office.
     * @return The department.
     */
    public Department getDepartment() {
        return department;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    // Employee properties and methods
}
/*=== COMPILE LOG ===
2025-06-28 21:27:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample8\src\FJC.java:31: 错误: 找不到符号
            employees.removeAll(department.getEmployees());
                                          ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample8\src\FJC.java:113: 错误: 找不到符号
        return employees.remove(employee);
               ^
  符号:   变量 employees
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
