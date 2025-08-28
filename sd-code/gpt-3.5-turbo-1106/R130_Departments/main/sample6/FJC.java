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
     * @return List of departments without a manager assigned or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> unassignedDepartments = new ArrayList<>();
        for (Department department : departments) {
            if (department.getManager() == null) {
                unassignedDepartments.add(department);
            }
        }
        return unassignedDepartments.isEmpty() ? null : unassignedDepartments;
    }
}

class Department {
    private String name;
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;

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

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Assign an office as headquarters for the department.
     * @param office The office to be assigned as headquarters
     * @return True if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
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
     * @param employee The employee to be assigned as manager
     * @return True if successful, false if the department already has a manager or the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee.getCompany() == headquarters.getCompany()) {
            manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Delete the department and its offices (including headquarters), and then remove employees (including manager) from the company.
     * @return True if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment() {
        if (headquarters != null) {
            headquarters.getCompany().getDepartments().remove(this);
            for (Office office : offices) {
                office.getCompany().getOffices().remove(office);
            }
            if (manager != null) {
                manager.getCompany().getEmployees().remove(manager);
            }
            return true;
        }
        return false;
    }

    /**
     * Verify whether the department has a manager assigned.
     * @return True if a manager is assigned, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

class Office {
    private String location;
    private Company company;

public Office() {
    }
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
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
}
/*=== COMPILE LOG ===
2025-06-29 14:51:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R130_Departments_sample6\src\FJC.java:111: 错误: 找不到符号
                office.getCompany().getOffices().remove(office);
                                   ^
  符号:   方法 getOffices()
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
