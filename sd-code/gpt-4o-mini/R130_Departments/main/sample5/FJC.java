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

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to be deleted.
     * @return true if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            employees.removeAll(department.getEmployees()); // Remove all employees in the department
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * @return A list of departments without managers or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManagers = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                departmentsWithoutManagers.add(dept);
            }
        }
        return departmentsWithoutManagers.isEmpty() ? null : departmentsWithoutManagers;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}

/**
 * Represents a department within the company.
 */
class Department {
    private List<Office> offices;
    private Employee manager;
    
    public Department() {
        this.offices = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarters for the department.
     * @param office The office to be assigned as headquarters.
     * @return true if the office was successfully assigned as headquarters, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && manager == null) {
            office.setHeadquarters(true);
            return true;
        }
        return false;
    }

    /**
     * Assigns a manager to the department.
     * @param employee The employee to be assigned as manager.
     * @return true if the employee was successfully assigned, false otherwise.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee != null) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void addOffice(Office office) {
        offices.add(office);
    }

    public List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        if (manager != null) {
            employees.add(manager);
        }
        return employees;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private boolean isHeadquarter;

public Office() {
    }
    public boolean isHeadquarter() {
        return isHeadquarter;
    }

    public void setHeadquarters(boolean headquarter) {
        isHeadquarter = headquarter;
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
/*=== COMPILE LOG ===
2025-06-30 09:41:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
