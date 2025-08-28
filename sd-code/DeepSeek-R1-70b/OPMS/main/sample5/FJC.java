package com.company.model;

import java.util.*;

/**
 * Represents a funding group with an ID and type.
 */
class FundingGroup {
    private String id;
    private FundingGroupType type;

public FundingGroup() {
    }
    public FundingGroup(String id, FundingGroupType type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

/**
 * Enum representing the type of funding group.
 */
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

/**
 * Represents an employee who can be temporary or permanent.
 */
class Employee {
    private String name;
    private String email;
    private String employeeId;
    private String employeeNumber;
    private EmployeeType type;
    private List<Project> projects;

public Employee() {
        this.projects = new ArrayList<>();
    }
    public Employee(String name, String email, String employeeId, String employeeNumber, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
        this.employeeNumber = employeeNumber;
        this.type = type;
        this.projects = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    public EmployeeType getType() { return type; }
    public void setType(EmployeeType type) { this.type = type; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public void addProject(Project project) {
        this.projects.add(project);
        project.addEmployee(this);
    }

    public void removeProject(Project project) {
        this.projects.remove(project);
        project.removeEmployee(this);
    }
}

/**
 * Enum representing the type of employee.
 */
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

/**
 * Represents a project with specific attributes and relationships.
 */
class Project {
    private String title;
    private String description;
    private double budget;
    private String deadline;
    private ProjectType type;
    private FundingGroup fundingGroup;
    private String siteCode;
    private Department department;
    private List<Employee> employees;

public Project() {
        this.employees = new ArrayList<>();
    }
    public Project(String title, String description, double budget, String deadline, ProjectType type) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.type = type;
        this.employees = new ArrayList<>();
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public ProjectType getType() { return type; }
    public void setType(ProjectType type) { this.type = type; }
    public FundingGroup getFundingGroup() { return fundingGroup; }
    public void setFundingGroup(FundingGroup fundingGroup) { this.fundingGroup = fundingGroup; }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
    }
}

/**
 * Enum representing the type of project.
 */
enum ProjectType {
    PRODUCTION,
    RESEARCH,
    EDUCATION,
    COMMUNITY
}

/**
 * Represents a department with employees and projects.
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

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    /**
     * Adds an employee to the department.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Removes an employee from the department.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
    }

    /**
     * Adds a project to the department.
     * @param project The project to add.
     */
    public void addProject(Project project) {
        this.projects.add(project);
        project.setDepartment(this);
    }

    /**
     * Removes a project from the department.
     * @param project The project to remove.
     */
    public void removeProject(Project project) {
        this.projects.remove(project);
        project.setDepartment(null);
    }

    /**
     * Calculates the average budget of all projects in this department.
     * @return The average budget.
     */
    public double averageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        return projects.stream().mapToDouble(Project::getBudget).average().getAsDouble();
    }

    /**
     * Retrieves the funding group types of all community projects in this department.
     * @return A list of funding group types.
     */
    public List<FundingGroupType> getCommunityProjectFundingTypes() {
        List<FundingGroupType> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project.getType() == ProjectType.COMMUNITY && project.getFundingGroup() != null) {
                fundingTypes.add(project.getFundingGroup().getType());
            }
        }
        return fundingTypes;
    }
}

/**
 * Represents a company with multiple departments.
 */
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    // Getters and setters
    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    /**
     * Adds a department to the company.
     * @param department The department to add.
     */
    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Removes a department from the company.
     * @param department The department to remove.
     */
    public void removeDepartment(Department department) {
        this.departments.remove(department);
    }

    /**
     * Calculates the total budget of all projects in the company.
     * @return The total budget.
     */
    public double totalBudget() {
        return departments.stream()
                .flatMap(department -> department.getProjects().stream())
                .mapToDouble(Project::getBudget)
                .sum();
    }

    /**
     * Counts the number of employees working on production projects in the company.
     * @return The number of employees.
     */
    public int countProductionProjectEmployees() {
        Set<Employee> productionEmployees = new HashSet<>();
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project.getType() == ProjectType.PRODUCTION) {
                    productionEmployees.addAll(project.getEmployees());
                }
            }
        }
        return productionEmployees.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:28:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
