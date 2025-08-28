import java.util.*;

 class Company {
    private Set<Office> offices = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();

    /**
     * Adds an office to the company.
     * @param office The office to add.
     * @return true if the office was added successfully, false otherwise.
     */
public Company() {
    }
    public boolean addOffice(Office office) {
        return offices.add(office);
    }

    /**
     * Removes an office from the company.
     * @param office The office to remove.
     * @return true if the office was removed successfully, false otherwise.
     */
    public boolean removeOffice(Office office) {
        return offices.remove(office);
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     * @return true if the employee was added successfully, false otherwise.
     */
    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     * @return true if the employee was removed successfully, false otherwise.
     */
    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param office The office to assign as headquarters.
     * @param department The department to assign the headquarters to.
     * @return true if the office was assigned as headquarters successfully, false otherwise.
     */
    public boolean assignHeadquarters(Office office, Department department) {
        if (!department.getOffices().contains(office) || department.getHeadquarters() != null) {
            return false;
        }
        department.setHeadquarters(office);
        return true;
    }

    /**
     * Assigns an employee as the manager of a department.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the employee was assigned as manager successfully, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    /**
     * Deletes a department and its associated offices and employees.
     * @param department The department to delete.
     * @return true if the department was deleted successfully, false otherwise.
     */
    public boolean deleteDepartment(Department department) {
        if (!offices.contains(department)) {
            return false;
        }
        for (Office office : department.getOffices()) {
            office.removeDepartment(department);
        }
        for (Employee employee : department.getEmployees()) {
            employees.remove(employee);
        }
        offices.remove(department);
        return true;
    }

    /**
     * Checks if a department has a manager assigned.
     * @param department The department to check.
     * @return true if a manager is assigned to the department, false otherwise.
     */
    public boolean hasManager(Department department) {
        return department.getManager() != null;
    }

    /**
     * Returns a list of departments without managers.
     * @return A list of departments without managers, or null if all departments have managers.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : offices.stream()
                .flatMap(office -> office.getDepartments().stream())
                .collect(Collectors.toList())) {
            if (!hasManager(department)) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    // Getters and Setters
    public Set<Office> getOffices() {
        return Collections.unmodifiableSet(offices);
    }

    public Set<Employee> getEmployees() {
        return Collections.unmodifiableSet(employees);
    }
}

class Department {
    private Set<Office> offices = new HashSet<>();
    private Office headquarters;
    private Employee manager;

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
public Department() {
    }
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Removes an office from the department.
     * @param office The office to remove.
     */
    public void removeOffice(Office office) {
        offices.remove(office);
        if (headquarters == office) {
            headquarters = null;
        }
    }

    /**
     * Returns the headquarters office of the department.
     * @return The headquarters office.
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Sets the headquarters office of the department.
     * @param office The office to set as headquarters.
     */
    public void setHeadquarters(Office office) {
        this.headquarters = office;
    }

    /**
     * Returns the manager of the department.
     * @return The manager of the department.
     */
    public Employee getManager() {
        return manager;
    }

    /**
     * Sets the manager of the department.
     * @param manager The employee to set as manager.
     */
    public void setManager(Employee manager) {
        this.manager = manager;
    }

    // Getters and Setters
    public Set<Office> getOffices() {
        return Collections.unmodifiableSet(offices);
    }

    public Set<Employee> getEmployees() {
        return new HashSet<>(offices.stream()
                .flatMap(office -> office.getDepartments().stream())
                .flatMap(department -> department.getEmployees().stream())
                .collect(Collectors.toList()));
    }
}

class Office {
    private Set<Department> departments = new HashSet<>();
    private boolean isHeadquarters;

    /**
     * Adds a department to the office.
     * @param department The department to add.
     */
public Office() {
    }
    public void addDepartment(Department department) {
        departments.add(department);
    }

    /**
     * Removes a department from the office.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    /**
     * Checks if the office is the headquarters.
     * @return true if the office is the headquarters, false otherwise.
     */
    public boolean isHeadquarters() {
        return isHeadquarters;
    }

    /**
     * Sets whether the office is the headquarters.
     * @param isHeadquarters true if the office is the headquarters, false otherwise.
     */
    public void setHeadquarters(boolean isHeadquarters) {
        this.isHeadquarters = isHeadquarters;
    }

    // Getters and Setters
    public Set<Department> getDepartments() {
        return Collections.unmodifiableSet(departments);
    }
}

class Employee {
    // No additional properties or methods required for this example
public Employee() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:28:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample9\src\FJC.java:107: 错误: 找不到符号
                .collect(Collectors.toList())) {
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample9\src\FJC.java:190: 错误: 找不到符号
                .collect(Collectors.toList()));
                         ^
  符号:   变量 Collectors
  位置: 类 Department
2 个错误
=== END COMPILE LOG ===*/
