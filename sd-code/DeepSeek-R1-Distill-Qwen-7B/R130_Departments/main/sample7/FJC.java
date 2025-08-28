package com.example.company management;

import java.util.ArrayList;
import java.util.List;

 class Employee {
    private String name;
    private String department;
    private boolean active;

public Employee() {
    }
    public Employee(String name, String department, boolean active) {
        this.name = name;
        this.department = department;
        this.active = active;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    // Methods
    public String toString() {
        return String.format("Employee: %s, Department: %s, Active: %s", name, department, active);
    }
}

 class Office {
    private Company company;
    private List<Department> departments;

public Office() {
    }
    public Office(Company company, List<Department> departments) {
        this.company = company;
        this.departments = departments;
    }

    // Getters and Setters
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public String toString() {
        return String.format("Office %d: %d departments", getCompanyId(), getDepartments().size());
    }
}

 class Department {
    private Company company;
    private Employee manager;
    private Office headquarters;

public Department() {
    }
    public Department(Company company, Employee manager, Office headquarters) {
        this.company = company;
        this.manager = manager;
        this.headquarters = headquarters;
    }

    // Getters and Setters
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
    public Office getHeadquarters() { return headquarters; }
    public void setHeadquarters(Office headquarters) { this.headquarters = headquarters; }

    public boolean isManagerAssigned() {
        return manager != null;
    }

    public void assignHeadquarters(Office office) {
        if (headquarters != null) {
            return false;
        }
        if (office.getCompany() != company) {
            return false;
        }
        headquarters = office;
        return true;
    }

    public void assignManager(Employee employee) {
        if (manager != null) {
            return false;
        }
        if (!employee.isActive()) {
            return false;
        }
        manager = employee;
        return true;
    }

    public void delete() {
        // Remove all employees
        List<Employee> employees = new ArrayList<>();
        for (Office office : getDepartments()) {
            employees.addAll(office.getEmployees());
        }
        for (Employee employee : employees) {
            if (employee.isActive()) {
                // Remove employee from all offices
                for (Office office : getDepartments()) {
                    if (employee.toString().contains(office.getCompanyId().toString())) {
                        office.removeEmployee(employee);
                    }
                }
                // Remove employee from company
                if (company.getDepartments().contains(employee)) {
                    company.removeDepartment();
                }
            }
        }
        // Remove department and its offices
        for (Office office : getDepartments()) {
            office.removeHeadquarters();
        }
        company.removeDepartment();
        return true;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public List<Department> getDepartments() {
        return getDepartments();
    }

    public void removeManager() {
        if (manager == null) {
            return;
        }
        // Remove manager from all offices
        for (Office office : getDepartments()) {
            office.removeManager(manager);
        }
        // Remove manager from company
        company.removeDepartment();
        manager = null;
        return true;
    }

    public String toString() {
        return String.format("Department %d: %d employees, HQ in %s", getCompanyId(), getDepartments().size(), getHeadquarters() != null ? getHeadquarters().getCompanyId() : -1);
    }
}

 class Company {
    private List<Department> departments;
    private List<Office> offices;

public Company() {
    }
    public Company(List<Department> departments, List<Office> offices) {
        this.departments = departments;
        this.offices = offices;
    }

    // Getters and Setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }
    public List<Office> getOffices() { return offices; }
    public void setOffices(List<Office> offices) { this.offices = offices; }

    public boolean isDepartmentAssigned(int departmentId) {
        return departments.stream().anyMatch(d -> d.getCompanyId() == departmentId);
    }

    public boolean hasUnassignedDepartments() {
        return departments.stream().anyMatch(d -> !d.hasManager());
    }

    public List<Department> getUnassignedDepartments() {
        return departments.stream().filter(d -> !d.hasManager()).collect(Collectors.toList());
    }

    public String toString() {
        return String.format("Company with %d departments and %d offices", getDepartments().size(), getOffices().size());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample7\src\FJC.java:1: 错误: 需要';'
package com.example.company management;
                           ^
1 个错误
=== END COMPILE LOG ===*/
