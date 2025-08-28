import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that contains multiple departments.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    /**
     * Lists departments without a manager assigned.
     * @return A list of departments without a manager, or null if all have managers.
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

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private Employee manager;
    private String name;

public Department() {
        this.offices = new ArrayList<>();
    }
    public Department(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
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

    public String getName() {
        return name;
    }

    /**
     * Assigns an office as headquarters for the department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if office doesn't exist in department or if a headquarters is already assigned.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && manager == null) {
            office.setAsHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Assigns an employee as the manager for the department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or if the employee is null.
     */
    public boolean assignManager(Employee employee) {
        if (this.manager == null && employee != null) {
            this.manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private String name;
    private boolean isHeadquarter;
    private Department department;

public Office() {
        this.isHeadquarter = false;
    }
    public Office(String name, Department department) {
        this.name = name;
        this.department = department;
        this.isHeadquarter = false;
    }

    public String getName() {
        return name;
    }

    public boolean isHeadquarter() {
        return isHeadquarter;
    }

    public void setAsHeadquarter(boolean isHeadquarter) {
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
 * Represents an employee of the company.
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
/*=== COMPILE LOG ===
2025-06-30 09:36:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
