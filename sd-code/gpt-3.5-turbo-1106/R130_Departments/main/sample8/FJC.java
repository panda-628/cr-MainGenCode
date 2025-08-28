import java.util.ArrayList;
import java.util.List;

class Company {
    private List<Department> departments;
    private List<Employee> employees;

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

    /**
     * List the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager assigned, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                departmentsWithoutManager.add(department);
            }
        }
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }
}

class Department {
    private String name;
    private Office headquarters;
    private Employee manager;
    private List<Office> offices;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<Office> getOffices() {
        return offices;
    }

    public void setOffices(List<Office> offices) {
        this.offices = offices;
    }

    /**
     * Assign an office as headquarters for a department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assign an employee as manager of the department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee.getCompany() != null) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Delete the department, including its offices and employees.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment() {
        if (Company.getDepartments().contains(this)) {
            Company.getDepartments().remove(this);
            for (Office office : offices) {
                office.deleteOffice();
            }
            if (manager != null) {
                manager.removeFromDepartment(this);
                manager = null;
            }
            return true;
        }
        return false;
    }

    /**
     * Verify whether the department has a manager assigned.
     * @return true if the department has a manager assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

class Office {
    private String location;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Delete the office.
     * @return true if successful, false if the office doesn't exist.
     */
    public boolean deleteOffice() {
        // Logic to delete the office
        return true;
    }
}

class Employee {
    private String name;
    private Company company;

public Employee() {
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

    /**
     * Remove the employee from a department.
     * @param department The department from which the employee should be removed.
     */
    public void removeFromDepartment(Department department) {
        // Logic to remove the employee from the department
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:51:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R130_Departments_sample8\src\FJC.java:108: 错误: 无法从静态上下文中引用非静态 方法 getDepartments()
        if (Company.getDepartments().contains(this)) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R130_Departments_sample8\src\FJC.java:109: 错误: 无法从静态上下文中引用非静态 方法 getDepartments()
            Company.getDepartments().remove(this);
                   ^
2 个错误
=== END COMPILE LOG ===*/
