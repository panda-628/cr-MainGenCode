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
     * Deletes a department and its offices, as well as its employees from the company.
     * @param department The department to be deleted.
     * @return true if the department was successfully deleted, false if it doesn't exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
            for (Employee employee : department.getEmployees()) {
                employees.remove(employee);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists the departments that do not have a manager assigned.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManagers() {
        List<Department> noManagerDepartments = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                noManagerDepartments.add(department);
            }
        }
        return noManagerDepartments.isEmpty() ? null : noManagerDepartments;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private List<Office> offices;
    private List<Employee> employees;
    private Employee manager;
    private Office headquarters;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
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

    /**
     * Assigns the specified office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return true if the office is assigned successfully, false if it doesn't belong to the department or if a headquarters is already assigned.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assigns an employee as the manager of this department.
     * @param employee The employee to be assigned as manager.
     * @return true if the manager is assigned successfully, false if a manager is already assigned or the employee does not belong to the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employees.contains(employee)) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if there is a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private String location;

public Office() {
    }
    public Office(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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
2025-06-30 09:30:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
