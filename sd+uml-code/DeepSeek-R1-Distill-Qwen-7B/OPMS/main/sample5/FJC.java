import java.util.ArrayList;
import java.util.List;

 enum ProductionProject {
    PRODUCTIONProject;
}

 enum FundingGroupType {
    PRIVATE, GOVERNMENT, MIXED;
}

 enum FundingGroup {
    private String name;
    private FundingGroupType type;

    public String getName() { return name; }
    public FundingGroupType getType() { return type; }
    public void setName(String name) { this.name = name; }
    public void setType(FundingGroupType type) { this.type = type; }
}

 class Employee {
    private String name;
    private String email;
    private String id;
    private String type;
    private String department;
    private List<Project> managedProjects;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public List<Project> getManagedProjects() { return managedProjects; }
    public void setManagedProjects(List<Project> managedProjects) { this.managedProjects = managedProjects; }
}

 class Project {
    private ProductionProject type;
    private double budget;
    private String description;
    private String deadline;
    private Date startDate;
    private Date endDate;
    private List<Employee> workingEmployees;

    public ProductionProject getProjectType() { return type; }
    public void setType(ProductionProject type) { this.type = type; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDate() { return startDate.toString(); }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public void setWorkingEmployees(List<Employee> employees) { this.workingEmployees = employees; }
    public List<Employee> getWorkingEmployees() { return workingEmployees; }
}

 class Department {
    private String name;
    private List<Employee> employees;
    private List<Project> projects;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    @FunctionalInterface
    public List<Employees> getEmployeeList() { return employees; }
    @FunctionalInterface
    public List<Projects> getProjectList() { return projects; }
}

 class Manager {
    private List<Department> departments;

    public void addDepartment(Department department) {
        departments.add(department);
        for (Employee e : department.employees) {
            employees.add(e);
        }
    }
    public void removeDepartment(Department department) {
        departments.remove(departments.indexOf(department));
        for (Employee e : department.employees) {
            employees.remove(e);
        }
    }
}

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public List<Department> getDepartments() {
        return departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        for (Department department : departments) {
            department.addEmployee(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        for (Department department : departments) {
            department.removeEmployee(employee);
        }
    }

    public void addDepartment(Department department) {
        departments.add(department);
        for (Employee e : department.employees) {
            employees.add(e);
        }
    }

    public void removeDepartment(Department department) {
        departments.remove(departments.indexOf(department));
        for (Employee e : department.employees) {
            employees.remove(e);
        }
    }

    public double calculateTotalBudget() {
        double total = 0.0;
        for (Department d : departments) {
            for (Project p : d.getProjects()) {
                total += p.getBudget();
            }
        }
        return total;
    }

    public double calculateAverageBudget(Department department) {
        double sum = 0.0;
        int count = 0;
        for (Project p : department.getProjects()) {
            sum += p.getBudget();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department d : departments) {
            for (Project p : d.getProjects()) {
                if (p.getProjectType() == ProductionProject.PRODUCTIONProject) {
                    count += p.getWorkingEmployees().size();
                }
            }
        }
        return count;
    }

    public List<FundingGroupType> getFundingGroupTypeCommunityProjects(Department department) {
        List<FundingGroupType> result = new ArrayList<>();
        for (Project p : department.getProjects()) {
            if (p.getProjectType() == CommunityProject) {
                result.add(p.getFundingGroupType());
            }
        }
        return result;
    }
}

 enum CommunityProject {
    CommunityProject;
}

 enum EducationProject {
    EducationProject;
}

 enum ResearchProject {
    ResearchProject;
}

 enum Type {
    Production, Research, Education;
}
/*=== COMPILE LOG ===
2025-06-29 03:03:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample5\src\FJC.java:13: 错误: 此处需要枚举常量
    private String name;
    ^
1 个错误
=== END COMPILE LOG ===*/
