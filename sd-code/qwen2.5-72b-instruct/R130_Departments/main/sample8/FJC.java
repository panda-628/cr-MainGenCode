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
 * Represents an employee who can be assigned as a manager.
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
    private List<Office> offices = new ArrayList<>();
    private Office headquarters;
    private Employee manager;

public Department() {
    }
    public Department(String name) {
        this.name = name;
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
 * Represents the company, which contains departments, offices, and employees.
 */
class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Assign an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as the headquarters.
     * @return True if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
public Company() {
    }
    public boolean assignHeadquarters(Department department, Office office) {
        if (!departments.contains(department)) {
            return false; // Department does not exist in the company
        }
        if (department.getHeadquarters() != null) {
            return false; // Department already has a headquarters
        }
        if (!department.getOffices().contains(office)) {
            return false; // Office does not belong to the department
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assign an employee as the manager of a specified department.
     * @param department The department to assign the manager to.
     * @param employee The employee to be assigned as the manager.
     * @return True if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (!departments.contains(department)) {
            return false; // Department does not exist in the company
        }
        if (!employees.contains(employee)) {
            return false; // Employee does not exist in the company
        }
        if (department.getManager() != null) {
            return false; // Department already has a manager
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Delete a department, including its offices and employees.
     * @param department The department to delete.
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false; // Department does not exist in the company
        }
        departments.remove(department);
        // Remove employees associated with the department (including the manager)
        employees.removeIf(employee -> employee.equals(department.getManager()));
        return true;
    }

    /**
     * Verify whether a department has a manager assigned.
     * @param department The department to check.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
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

    // Getters and setters for departments and employees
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
}
/*=== COMPILE LOG ===
2025-06-29 09:23:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
