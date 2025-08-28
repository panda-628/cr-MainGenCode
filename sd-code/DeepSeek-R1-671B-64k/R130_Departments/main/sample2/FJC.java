import java.util.ArrayList;
import java.util.List;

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

    public void addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Assigns an office as the headquarters for a department.
     * The office must belong to the department's offices.
     * 
     * @param department The department to assign the headquarters to
     * @param office The office to be assigned as headquarters
     * @return true if assignment is successful, false if the office is not in the department or department already has a headquarters
     */
    public boolean assignHeadquarter(Department department, Office office) {
        if (department.getHeadquarter() != null) {
            return false;
        }
        if (!department.getOffices().contains(office)) {
            return false;
        }
        department.setHeadquarter(office);
        return true;
    }

    /**
     * Assigns an employee as manager of a specified department.
     * The employee must belong to the company and the department.
     * 
     * @param department The department to assign the manager to
     * @param employee The employee to be assigned as manager
     * @return true if assignment is successful, false if the department already has a manager or employee doesn't exist in company/department
     */
    public boolean assignManager(Department department, Employee employee) {
        if (department.getManager() != null) {
            return false;
        }
        if (!employees.contains(employee)) {
            return false;
        }
        if (!department.getEmployees().contains(employee)) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department and removes its offices, employees and manager from the company.
     * 
     * @param department The department to be deleted
     * @return true if deletion is successful, false if the department doesn't exist
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }

        // Remove all employees (including manager) from company
        List<Employee> employeesToRemove = new ArrayList<>(department.getEmployees());
        for (Employee employee : employeesToRemove) {
            employees.remove(employee);
            employee.setDepartment(null);
        }

        // Clear department's offices and remove department
        department.getOffices().clear();
        department.setHeadquarter(null);
        departments.remove(department);
        return true;
    }

    /**
     * Verifies if a department has a manager assigned.
     * 
     * @param department The department to check
     * @return true if the department has a manager, false otherwise
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Lists departments without a manager.
     * 
     * @return List of departments without managers, or null if all departments have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                result.add(department);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private List<Employee> employees = new ArrayList<>();
    private Employee manager;

public Department() {
    }
    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office headquarter) {
        this.headquarter = headquarter;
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

    public void addOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
        }
    }

    public void removeOffice(Office office) {
        if (offices.remove(office)) {
            if (headquarter != null && headquarter.equals(office)) {
                headquarter = null;
            }
        }
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setDepartment(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setDepartment(null);
            if (manager != null && manager.equals(employee)) {
                manager = null;
            }
        }
    }
}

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

 class Employee {
    private String name;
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:26:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
