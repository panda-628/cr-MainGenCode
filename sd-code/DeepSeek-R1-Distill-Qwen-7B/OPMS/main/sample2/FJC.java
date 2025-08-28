package com.example.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Department {
    private int id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(int id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

 class Employee {
    private String name;
    private String email;
    private String id;
    private String number;
    private List<Project> projects;

public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, String id, String number) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.projects = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public List<Project> getProjects() {
        return projects;
    }
}

 class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private boolean isProduction;
    private String siteCode;
    private FundingGroup fundingGroup;

    public Project(String title, String description, double budget, String deadline,
                   boolean isProduction, String siteCode, FundingGroup fundingGroup) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.isProduction = isProduction;
        this.siteCode = siteCode;
        this.fundingGroup = fundingGroup;
    }

public Project() {
    }
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public String getDeadline() {
        return deadline;
    }

    public boolean isProduction() {
        return isProduction;
    }

    public void setIsProduction(boolean isProduction) {
        this.isProduction = isProduction;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

 class FundingGroup {
    private String type;
    private List<Project> projects;

public FundingGroup() {
        this.projects = new ArrayList<>();
    }
    public FundingGroup(String type) {
        this.type = type;
        this.projects = new ArrayList<>();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}

 class Company {
    private List<Department> departments;
    private List<Employee> employees;

public Company() {
        this.employees = new ArrayList<>();
    }
    public Company(List<Department> departments) {
        this.departments = departments;
        this.employees = new ArrayList<>();
        for (Department department : departments) {
            this.employees.addAll(department.getEmployees());
        }
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}

/**
 * Calculate the sum of the budget amounts of all projects in a company.
 * @param company the company to calculate the budget for
 * @return the total budget
 */
public double totalBudgetOfAllProjects(Company company) {
    double total = 0.0;
    for (Department department : company.getDepartments()) {
        for (Project project : department.getProjects()) {
            total += project.getBudget();
        }
    }
    return total;
}

/**
 * Calculate the average budget of all projects in a given department.
 * @param department the department to calculate the average for
 * @return the average budget, or 0 if no projects
 */
public double averageBudgetOfProjects(Department department) {
    int projectCount = department.getProjects().size();
    if (projectCount == 0) {
        return 0.0;
    }
    double totalBudget = 0.0;
    for (Project project : department.getProjects()) {
        totalBudget += project.getBudget();
    }
    return totalBudget / projectCount;
}

/**
 * Count the number of employees working on production projects in a company.
 * @param company the company to count employees for
 * @return the count of employees on production projects
 */
public int countEmployeesOnProductionProjects(Company company) {
    int count = 0;
    for (Employee employee : company.getEmployees()) {
        for (Project project : employee.getProjects()) {
            if (project.isProduction()) {
                count++;
                break; // No need to check other projects for this employee
            }
        }
    }
    return count;
}

/**
 * Retrieve the funding group type of all community projects in a department.
 * @param department the department to retrieve funding groups for
 * @return a set of funding group types for community projects, or an empty set if none
 */
public Set<String> getFundingGroupTypes(Department department) {
    Set<String> types = new HashSet<>();
    for (Project project : department.getProjects()) {
        if (project.isCommunity()) {
            if (project.getFundingGroup() != null) {
                types.add(project.getFundingGroup().getType());
            }
        }
    }
    return types;
}
/*=== COMPILE LOG ===
2025-06-29 17:16:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample2\src\FJC.java:219: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public double totalBudgetOfAllProjects(Company company) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample2\src\FJC.java:1: 错误: 隐式声明的类不应有程序包声明
package com.example.domain;
^
2 个错误
=== END COMPILE LOG ===*/
