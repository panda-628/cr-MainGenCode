import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.EnumSet;

// Enum for EmployeeType
enum EmployeeType {
    TEMPORARY,
    PERMANENT
}

// Enum for FundingGroupType
enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
    MIXED
}

// FundingGroup class
class FundingGroup {
    private String name;
    private FundingGroupType type;

    public FundingGroup(String name, FundingGroupType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FundingGroupType getType() {
        return type;
    }

    public void setType(FundingGroupType type) {
        this.type = type;
    }
}

// Abstract Project class
abstract class Project {
    private String title;
    private String description;
    private double budget;
    private Date deadline;
    private List<Employee> workingEmployees;

    public Project(String title, String description, double budget, Date deadline) {
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.workingEmployees = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public List<Employee> getWorkingEmployees() {
        return workingEmployees;
    }

    public void addWorkingEmployee(Employee employee) {
        this.workingEmployees.add(employee);
        employee.getProjects().add(this);
    }
}

// ProductionProject class extending Project
class ProductionProject extends Project {
    private String siteCode;

    public ProductionProject(String title, String description, double budget, Date deadline, String siteCode) {
        super(title, description, budget, deadline);
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }

    public void setSiteCode(String siteCode) {
        this.siteCode = siteCode;
    }
}

// ResearchProject class extending Project
class ResearchProject extends Project {
    public ResearchProject(String title, String description, double budget, Date deadline) {
        super(title, description, budget, deadline);
    }
}

// EducationProject class extending Project
class EducationProject extends Project {
    private FundingGroup fundingGroup;

    public EducationProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

// CommunityProject class extending Project
class CommunityProject extends Project {
    private FundingGroup fundingGroup;

    public CommunityProject(String title, String description, double budget, Date deadline, FundingGroup fundingGroup) {
        super(title, description, budget, deadline);
        this.fundingGroup = fundingGroup;
    }

    public FundingGroup getFundingGroup() {
        return fundingGroup;
    }

    public void setFundingGroup(FundingGroup fundingGroup) {
        this.fundingGroup = fundingGroup;
    }
}

// Employee class
class Employee {
    private EmployeeType type;
    private String name;
    private String email;
    private String id;
    private String number;
    private List<Project> projects;
    private Department department;

    public Employee(String name, String email, String id, String number, EmployeeType type) {
        this.name = name;
        this.email = email;
        this.id = id;
        this.number = number;
        this.type = type;
        this.projects = new ArrayList<>();
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

// Department class
class Department {
    private String id;
    private String email;
    private List<Employee> employees;
    private List<Project> projects;

    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
        employee.setDepartment(this);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }

    /**
     * Calculate the average budget of all projects in this department.
     * @return The average budget.
     */
    public double calculateAverageBudget() {
        if (projects.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Project project : projects) {
            total += project.getBudget();
        }
        return total / projects.size();
    }

    /**
     * Retrieve the funding group types of all community projects in this department.
     * @return A list of FundingGroupType for community projects.
     */
    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> fundingTypes = new ArrayList<>();
        for (Project project : projects) {
            if (project instanceof CommunityProject) {
                FundingGroup fundingGroup = ((CommunityProject) project).getFundingGroup();
                if (fundingGroup != null) {
                    fundingTypes.add(fundingGroup.getType());
                }
            }
        }
        return fundingTypes;
    }
}

// Company class
class Company {
    private List<Department> departments;

    public Company() {
        this.departments = new ArrayList<>();
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    /**
     * Calculate the total budget of all projects in the company.
     * @return The total budget.
     */
    public double calculateTotalBudget() {
        double totalBudget = 0.0;
        for (Department department : departments) {
            for (Project project : department/projects) {
                totalBudget += project.getBudget();
            }
        }
        return totalBudget;
    }

    /**
     * Count the total number of employees working on production projects in the company.
     * @return The number of employees.
     */
    public int countEmployeesInProductionProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project instanceof ProductionProject) {
                    count += project.getWorkingEmployees().size();
                }
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:22:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OPMS_sample4\src\FJC.java:336: 错误: 找不到符号
            for (Project project : department/projects) {
                                              ^
  符号:   变量 projects
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
