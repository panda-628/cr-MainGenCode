import java.util.ArrayList;
import java.util.List;

// Office class
class Office {
    private String name;
    private String address;

public Office() {
    }
    public Office(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

// Employee class
class Employee {
    private String name;
    private Department department;

public Employee() {
        this.department = null;
    }
    public Employee(String name) {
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

// Department class
class Department {
    private String name;
    private Company company;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;

public Department() {
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
    }
    public Department(String name, Company company) {
        this.name = name;
        this.company = company;
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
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

    /**
     * Assign an office as headquarters for this department.
     * @param office the office to be assigned as headquarters
     * @return true if successful, false otherwise
     */
    public boolean assignHeadquarters(Office office) {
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
     * Assign an employee as manager of this department.
     * @param emp the employee to be assigned as manager
     * @return true if successful, false otherwise
     */
    public boolean assignManager(Employee emp) {
        if (emp == null || !this.company.getEmployees().contains(emp)) {
            return false;
        }
        if (this.manager != null) {
            return false;
        }
        this.manager = emp;
        return true;
    }

    /**
     * Check if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return this.manager != null;
    }
}

// Company class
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
        this.departments.add(dept);
    }

    public void addEmployee(Employee emp) {
        this.employees.add(emp);
    }

    /**
     * Delete a department and its associated employees.
     * @param dept the department to delete
     * @return true if successful, false if department doesn't exist
     */
    public boolean deleteDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            return false;
        }
        this.departments.remove(dept);
        // Remove all employees whose department is the deleted one
        this.employees.removeIf(emp -> emp.getDepartment() == dept);
        return true;
    }

    /**
     * List departments without a manager.
     * @return List of departments without a manager, or null if all have managers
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
2025-06-29 20:22:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
