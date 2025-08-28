import java.util.*;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add.
     * @return true if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        departments.remove(department);
        List<Office> offices = department.getOffices();
        for (Office office : offices) {
            department.deleteOffice(office);
        }
        List<Employee> employees = department.getEmployees();
        for (Employee employee : employees) {
            department.deleteEmployee(employee);
        }
        return true;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all departments have managers.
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
     * Assigns an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (department.getManager() != null) {
            return false;
        }
        if (!employees.contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Returns the list of employees in the company.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Returns the list of departments in the company.
     * @return The list of departments.
     */
    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }
}

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to assign as headquarters.
     * @return true if the office was assigned as headquarters successfully, false otherwise.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (!offices.contains(office)) {
            return false;
        }
        this.headquarter = office;
        return true;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Deletes an employee from the department.
     * @param employee The employee to delete.
     * @return true if the employee was deleted successfully, false otherwise.
     */
    public boolean deleteEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Deletes an office from the department.
     * @param office The office to delete.
     * @return true if the office was deleted successfully, false otherwise.
     */
    public boolean deleteOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Returns the list of offices in the department.
     * @return The list of offices.
     */
    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    /**
     * Sets an office as part of the department.
     * @param office The office to set.
     */
    public void setOffice(Office office) {
        offices.add(office);
    }

    /**
     * Returns the headquarters office of the department.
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
     * @param manager The manager to set.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }
}

class Office {
    // Office class does not require additional methods
}

class Employee {
    // Employee class does not require additional methods
}
/*=== COMPILE LOG ===
2025-06-28 21:27:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample2\src\FJC.java:27: 错误: 找不到符号
        List<Employee> employees = department.getEmployees();
                                             ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample2\src\FJC.java:114: 错误: 找不到符号
        return employees.remove(employee);
               ^
  符号:   变量 employees
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
