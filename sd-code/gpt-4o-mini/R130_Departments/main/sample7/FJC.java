import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company with departments and employees.
 */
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
     * Assign an office as headquarters for a department.
     * @param department The department for which the headquarters is being assigned.
     * @param office The office to be assigned as the headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Department department, Office office) {
        if (department.getHeadquarters() != null) {
            return false; // Department already has a headquarters
        }
        if (department.getOffices().contains(office)) {
            department.setHeadquarters(office);
            return true;
        }
        return false; // Office does not belong to the department
    }

    /**
     * Assign an employee as manager of a specified department.
     * @param department The department for which the manager is being assigned.
     * @param employee The employee to be assigned as the manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null) {
            return false; // Department already has a manager
        }
        if (employees.contains(employee)) {
            department.setManager(employee);
            return true;
        }
        return false; // Employee does not belong to the company
    }

    /**
     * Delete a department and its offices, including the manager's removal from the company.
     * @param department The department to be deleted.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            employees.remove(department.getManager()); // Remove manager from company
            return true;
        }
        return false; // Department does not exist
    }

    /**
     * Verify whether a department has a manager assigned.
     * @param department The department to check for a manager.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> withoutManagers = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                withoutManagers.add(department);
            }
        }
        return withoutManagers.isEmpty() ? null : withoutManagers; // Return null if all have managers
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices = new ArrayList<>();
    private Employee manager;
    private Office headquarters;

public Department() {
    }
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Office getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Office headquarters) {
        this.headquarters = headquarters;
    }
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;

public Employee() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private String location;

public Office() {
    }
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:39:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
