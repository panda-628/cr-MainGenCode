import java.util.*;

/**
 * Represents an office where departments are located.
 */
class Office {
    private String name;

public Office() {
    }
    public Office(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;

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

    public void setName(String name) {
        this.name = name;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void addOffice(Office office) {
        offices.add(office);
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
}

/**
 * Represents the company containing departments, employees, and offices.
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

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as headquarters.
     * @return True if successful, false if the office doesn't belong to the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (!department.getOffices().contains(office)) {
            return false; // Office does not belong to the department
        }
        if (department.getHeadquarters() != null) {
            return false; // Department already has a headquarters
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as manager.
     * @return True if successful, false if the employee doesn't exist in the company or if the department already has a manager.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (!employees.contains(employee)) {
            return false; // Employee does not belong to the company
        }
        if (department.getManager() != null) {
            return false; // Department already has a manager
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false; // Department does not exist
        }
        departments.remove(department);
        employees.removeIf(employee -> employee.equals(department.getManager()));
        return true;
    }

    /**
     * Checks if a department has a manager assigned.
     * @param department The department to check.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:26:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
