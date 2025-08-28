import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that consists of multiple departments and employees.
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

    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Deletes a department and its offices, including the manager. 
     * Also removes employees associated with the department from the company.
     * 
     * @param department The department to be deleted.
     * @return true if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            for (Employee employee : department.getEmployees()) {
                employees.remove(employee);
            }
            departments.remove(department);
            return true;
        }
        return false;
    }

    /**
     * Lists departments that do not have a manager assigned.
     * 
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManagers() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
    }

    public List<Office> getOffices() {
        return offices;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Assigns an office as the headquarters for this department.
     * 
     * @param office The office to be set as the headquarters.
     * @return true if the office is successfully assigned as headquarters, false otherwise.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && manager == null) {
            office.setHeadquarter(true);
            return true;
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of this department.
     * 
     * @param employee The employee to be assigned as manager.
     * @return true if the employee is successfully assigned, false if the department already has a manager or employee doesn't exist.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee != null) {
            this.manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * 
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(offices.stream().flatMap(o -> o.getEmployees().stream()).toList());
    }
}

/**
 * Represents an office associated with a department.
 */
class Office {
    private String name;
    private boolean isHeadquarter;
    private List<Employee> employees;

public Office() {
        this.employees = new ArrayList<>();
        this.isHeadquarter = false;
    }
    public Office(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.isHeadquarter = false;
    }

    public String getName() {
        return name;
    }

    public boolean isHeadquarter() {
        return isHeadquarter;
    }

    public void setHeadquarter(boolean isHeadquarter) {
        this.isHeadquarter = isHeadquarter;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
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
}
/*=== COMPILE LOG ===
2025-06-30 09:36:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
