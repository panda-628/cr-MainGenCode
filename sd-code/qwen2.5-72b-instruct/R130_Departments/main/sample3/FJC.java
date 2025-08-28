import java.util.*;

/**
 * Represents an office in the company.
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
 * Represents a department in the company.
 */
class Department {
    private String name;
    private Office headquarters;
    private Set<Office> offices;
    private Employee manager;

public Department() {
        this.offices = new HashSet<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }

    public Set<Office> getOffices() {
        return offices;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public void removeOffice(Office office) {
        offices.remove(office);
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents the company.
 */
 class Company {
    private Set<Department> departments;
    private Set<Employee> employees;

    public Company() {
        this.departments = new HashSet<>();
        this.employees = new HashSet<>();
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param department The department to assign the headquarters to.
     * @param office The office to be assigned as the headquarters.
     * @return True if the assignment is successful, false otherwise.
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
     * @param employee The employee to be assigned as the manager.
     * @return True if the assignment is successful, false otherwise.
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
     * @return True if the deletion is successful, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false; // Department does not exist
        }
        departments.remove(department);
        employees.remove(department.getManager()); // Remove the manager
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
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have managers.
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
}
/*=== COMPILE LOG ===
2025-06-29 09:26:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
