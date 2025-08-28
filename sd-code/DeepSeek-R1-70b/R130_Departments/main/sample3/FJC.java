import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private Company company;
    private Department department;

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

class Office {
    private String location;
    private Department department;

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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private List<Employee> employees;
    private Employee manager;
    private Company company;

public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.manager = null;
        this.headquarters = null;
    }
    public Department(String name, Company company) {
        this.name = name;
        this.company = company;
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.manager = null;
        this.headquarters = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Assign an office as headquarters for this department.
     * @param office the office to be assigned as headquarters
     * @return true if successful, false otherwise
     */
    public boolean assignHeadquarters(Office office) {
        if (office == null) return false;
        if (!this.offices.contains(office)) return false;
        if (this.headquarters != null) return false;
        this.headquarters = office;
        return true;
    }

    /**
     * Assign an employee as manager of this department.
     * @param emp the employee to be assigned as manager
     * @return true if successful, false otherwise
     */
    public boolean assignManager(Employee emp) {
        if (emp == null) return false;
        if (emp.getCompany() != this.company) return false;
        if (this.manager != null) return false;
        this.manager = emp;
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            emp.setDepartment(this);
        }
        return true;
    }

    /**
     * Check if this department has a manager assigned.
     * @return true if a manager is assigned, false otherwise
     */
    public boolean hasManager() {
        return this.manager != null;
    }

    public void addOffice(Office office) {
        if (!this.offices.contains(office)) {
            this.offices.add(office);
            office.setDepartment(this);
        }
    }

    public void removeOffice(Office office) {
        if (this.offices.contains(office)) {
            this.offices.remove(office);
            office.setDepartment(null);
        }
    }

    public void addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            emp.setDepartment(this);
        }
    }

    public void removeEmployee(Employee emp) {
        if (this.employees.contains(emp)) {
            this.employees.remove(emp);
            if (emp == this.manager) {
                this.manager = null;
            }
            emp.setDepartment(null);
        }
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

    public boolean removeDepartment(Department dept) {
        if (!this.departments.contains(dept)) {
            return false;
        }
        this.departments.remove(dept);
        dept.setCompany(null);
        for (Employee emp : dept.getEmployees()) {
            this.employees.remove(emp);
            emp.setDepartment(null);
        }
        return true;
    }

    public void addEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            this.employees.add(emp);
            emp.setCompany(this);
        }
    }

    public boolean removeEmployee(Employee emp) {
        if (!this.employees.contains(emp)) {
            return false;
        }
        this.employees.remove(emp);
        emp.setCompany(null);
        return true;
    }

    public boolean deleteDepartment(Department dept) {
        return this.removeDepartment(dept);
    }

    public boolean hasDepartmentManager(Department dept) {
        return dept.hasManager();
    }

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
2025-06-29 20:15:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
