import java.util.ArrayList;
import java.util.List;

class Office {
    private String name;
    private Department department;

public Office() {
        this.department = null;
    }
    public Office(String name) {
        this.name = name;
        this.department = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Employee {
    private String name;
    private Company company;
    private Department department;

public Employee() {
        this.company = null;
        this.department = null;
    }
    public Employee(String name) {
        this.name = name;
        this.company = null;
        this.department = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Department {
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;
    private List<Employee> employees;
    private Company company;

    public Department() {
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
        this.employees = new ArrayList<>();
        this.company = null;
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void addOffice(Office office) {
        if (!this.offices.contains(office)) {
            this.offices.add(office);
            office.setDepartment(this);
        }
    }

    public void addEmployee(Employee employee) {
        if (!this.employees.contains(employee)) {
            this.employees.add(employee);
            employee.setDepartment(this);
        }
    }

    /**
     * Assign an office as headquarters for the department.
     * @param office the office to be assigned as headquarters
     * @return true if successful, false otherwise
     */
    public boolean assignHeadquarters(Office office) {
        if (this.offices.contains(office) && this.headquarters == null) {
            this.headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assign an employee as manager of this department.
     * @param employee the employee to be assigned as manager
     * @return true if successful, false otherwise
     */
    public boolean assignManager(Employee employee) {
        if (this.company != null && this.company.getEmployees().contains(employee) && this.manager == null) {
            this.manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Check if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return this.manager != null;
    }
}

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

    public void addDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            this.departments.add(dept);
            dept.setCompany(this);
        }
    }

    public void addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            emp.setCompany(this);
        }
    }

    /**
     * Delete a department from the company.
     * @param dept the department to be deleted
     * @return true if successful, false otherwise
     */
    public boolean deleteDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            return false;
        }
        // Remove the department from the company
        this.departments.remove(dept);
        
        // Remove all employees in the department from the company
        for (Employee employee : dept.getEmployees()) {
            this.employees.remove(employee);
        }
        
        // Remove the manager if present
        if (dept.getManager() != null) {
            this.employees.remove(dept.getManager());
        }
        
        return true;
    }

    /**
     * List departments that do not have a manager assigned.
     * @return a list of such departments, or null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : this.departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:19:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
