import java.util.ArrayList;
import java.util.List;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return name.equals(employee.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Office office = (Office) obj;
        return name.equals(office.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

/**
 * Represents a department in the company, which may have offices and employees.
 */
class Department {
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;
    private List<Employee> employees;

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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Assigns an office as the headquarters for this department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false otherwise.
     */
    public boolean assignHeadquarter(Office office) {
        if (!this.offices.contains(office)) {
            return false;
        }
        if (this.headquarters != null) {
            return false;
        }
        this.headquarters = office;
        return true;
    }

    /**
     * Adds an office to this department.
     * @param office The office to be added.
     * @return true if the office was added, false otherwise.
     */
    public boolean addOffice(Office office) {
        if (!this.offices.contains(office)) {
            this.offices.add(office);
            return true;
        }
        return false;
    }

    /**
     * Removes an office from this department.
     * @param office The office to be removed.
     * @return true if the office was removed, false otherwise.
     */
    public boolean removeOffice(Office office) {
        return this.offices.remove(office);
    }

    /**
     * Adds an employee to this department.
     * @param emp The employee to be added.
     * @return true if the employee was added, false otherwise.
     */
    public boolean addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            return true;
        }
        return false;
    }

    /**
     * Removes an employee from this department.
     * @param emp The employee to be removed.
     * @return true if the employee was removed, false otherwise.
     */
    public boolean removeEmployee(Employee emp) {
        return this.employees.remove(emp);
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }
}

/**
 * Represents a company consisting of departments and employees.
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
     * Adds a department to the company.
     * @param dept The department to be added.
     * @return true if the department was added, false otherwise.
     */
    public boolean addDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            this.departments.add(dept);
            return true;
        }
        return false;
    }

    /**
     * Removes a department from the company.
     * @param dept The department to be removed.
     * @return true if the department was removed, false otherwise.
     */
    public boolean removeDepartment(Department dept) {
        return this.departments.remove(dept);
    }

    /**
     * Adds an employee to the company.
     * @param emp The employee to be added.
     * @return true if the employee was added, false otherwise.
     */
    public boolean addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            return true;
        }
        return false;
    }

    /**
     * Removes an employee from the company.
     * @param emp The employee to be removed.
     * @return true if the employee was removed, false otherwise.
     */
    public boolean removeEmployee(Employee emp) {
        return this.employees.remove(emp);
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param emp The employee to be assigned as manager.
     * @param dept The department to which the manager is assigned.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Employee emp, Department dept) {
        if (!this.employees.contains(emp)) {
            return false;
        }
        if (!this.departments.contains(dept)) {
            return false;
        }
        if (dept.hasManager()) {
            return false;
        }
        dept.setManager(emp);
        dept.addEmployee(emp);
        return true;
    }

    /**
     * Deletes a department and removes its employees from the company.
     * @param dept The department to be deleted.
     * @return true if the department was successfully deleted, false otherwise.
     */
    public boolean deleteDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            return false;
        }
        this.departments.remove(dept);
        for (Employee emp : dept.getEmployees()) {
            this.employees.remove(emp);
        }
        return true;
    }

    /**
     * Lists all departments that do not have a manager assigned.
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : this.departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:19:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
