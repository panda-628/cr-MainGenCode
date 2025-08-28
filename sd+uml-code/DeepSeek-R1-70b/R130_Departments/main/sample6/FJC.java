import java.util.ArrayList;
import java.util.List;

class Employee {
    private String name;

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
        return name != null ? name.equals(employee.name) : employee.name == null;
    }

    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
}

class Office {
    private String location;

    public Office(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Office office = (Office) obj;
        return location != null ? location.equals(office.location) : office.location == null;
    }

    @Override
    public int hashCode() {
        return location != null ? location.hashCode() : 0;
    }
}

class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Assigns an office as the headquarter for this department.
     * The office must already be part of the department's offices.
     * The department cannot already have a headquarter assigned.
     * 
     * @param office The office to be assigned as headquarter.
     * @return true if successful, false otherwise.
     * @throws IllegalArgumentException if the office is null.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (office == null) {
            throw new IllegalArgumentException("Office cannot be null.");
        }
        if (this.offices.contains(office) && this.headquarter == null) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    /**
     * Checks if the department has a manager assigned.
     * 
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    /**
     * Removes an employee from the department.
     * 
     * @param employee The employee to be removed.
     * @return true if the employee was removed, false otherwise.
     * @throws IllegalArgumentException if the employee is null.
     */
    public boolean deleteEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        return this.employees.remove(employee);
    }

    /**
     * Removes an office from the department.
     * 
     * @param office The office to be removed.
     * @return true if the office was removed, false otherwise.
     * @throws IllegalArgumentException if the office is null.
     */
    public boolean deleteOffice(Office office) {
        if (office == null) {
            throw new IllegalArgumentException("Office cannot be null.");
        }
        return this.offices.remove(office);
    }

    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    public void setOffice(Office office) {
        if (office == null) {
            throw new IllegalArgumentException("Office cannot be null.");
        }
        this.offices.add(office);
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        this.employees.add(employee);
    }
}

class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * 
     * @param department The department to be added.
     * @return true if the department was added successfully, false otherwise.
     * @throws IllegalArgumentException if the department is null.
     */
    public boolean addDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }
        if (!this.departments.contains(department)) {
            this.departments.add(department);
            return true;
        }
        return false;
    }

    /**
     * Deletes a department from the company, including all its employees and offices.
     * 
     * @param department The department to be deleted.
     * @return true if the department was deleted successfully, false otherwise.
     * @throws IllegalArgumentException if the department is null.
     */
    public boolean deleteDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }
        if (this.departments.contains(department)) {
            this.departments.remove(department);
            // Remove all employees in the department from the company
            for (Employee employee : department.getEmployees()) {
                this.employees.remove(employee);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all departments in the company that do not have a manager assigned.
     * 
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

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * The employee must be part of the company, and the department must be part of the company.
     * The department cannot already have a manager.
     * 
     * @param employee The employee to be assigned as manager.
     * @param department The department to which the employee is assigned as manager.
     * @return true if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if employee or department is null.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (employee == null || department == null) {
            throw new IllegalArgumentException("Employee or department cannot be null.");
        }
        if (this.employees.contains(employee) && this.departments.contains(department)) {
            if (department.getManager() == null) {
                department.setManager(employee);
                department.addEmployee(employee);
                return true;
            }
        }
        return false;
    }

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (!this.employees.contains(employee)) {
            this.employees.add(employee);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:32:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
