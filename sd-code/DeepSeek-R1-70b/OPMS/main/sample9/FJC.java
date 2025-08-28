package com.company.model;

import java.util.*;
import java.util.Date;

/**
 * Represents a company with multiple departments.
 */
 class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department dept) {
        departments.add(dept);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        double total = 0;
        for (Department dept : departments) {
            total += dept.calculateTotalBudget();
        }
        return total;
    }

    /**
     * Count the number of unique employees working on production projects across all departments.
     * @return The number of employees.
     */
    public int countEmployeesInProductionProjects() {
        Set<Employee> employees = new HashSet<>();
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                if (proj instanceof ProductionProject) {
                    employees.addAll(proj.getEmployees());
                }
            }
        }
        return employees.size();
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

public Department() {
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }

    public void addProject(Project proj) {
        projects.add(proj);
    }

    public List<Project> getProjects() {
        return projects;
    }

    /**
     * Calculate the total budget of all projects in this department.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        double sum = 0;
        for (Project proj : projects) {
            sum += proj.getBudget();
        }
        return sum;
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0;
        }
        return calculateTotalBudget() / projects.size();
    }

    /**
     * Retrieve the funding group types of all community projects in this department.
     * @return A list of FundingGroupType.
     */
    public List<FundingGroupType> getFundingGroupTypesOfCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Project proj : projects) {
            if (proj instanceof CommunityProject) {
                CommunityProject cp = (CommunityProject) proj;
                types.add(cp.getFundingGroup().getType());
            }
        }
        return types;
    }
}

/**
 * Represents an employee in the company.
 */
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

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public void addProject(Project proj) {
        projects.add(proj);
    }
}

/**
 * Abstract base class for all types of projects.
 */
abstract class Project {
    protected String title;
    protected String description;
    protected double budget;
    protected Date deadline;
    protected List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.employees = new ArrayList<>();
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        emp.addProject(this);
    }
}

/**
 * Represents a production project.
 */
class ProductionProject extends Project {
    private String siteCode;

public ProductionProject() {
    }
    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
}

/**
 * Represents an education project.
 */
class EducationProject extends Project {
    private FundingGroup fundingGroup;

public EducationProject() {
    }
    public EducationProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

/**
 * Represents a community project.
 */
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

public CommunityProject() {
    }
    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
}

/**
 * Represents a research project.
 */
class ResearchProject extends Project {
public ResearchProject() {
    }
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }
}

/**
 * Represents a funding group with a specific type.
 */
class FundingGroup {
    private FundingGroupType type;

public FundingGroup() {
    }
    public FundingGroup(FundingGroupType type) {
        this.type = type;
    }

    public FundingGroupType getType() { return type; }
    public void setType(FundingGroupType type) { this.type = type; }
}

/**
 * Enum representing the types of funding groups.
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}
/*=== COMPILE LOG ===
2025-06-29 19:29:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
