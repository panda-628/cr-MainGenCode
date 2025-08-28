package com. university.model;

import java.util.ArrayList;
import java.util.List;

 class Company {
    private final List<Department> departments;
    private final double totalBudget;

    public Company() {
        this.departments = new ArrayList<>();
        this.totalBudget = 0.0;
    }

    public void addDepartment(Department department) {
        this.departments.add(department);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public double getAverageBudget() {
        if (departments.isEmpty()) {
            return 0.0;
        }
        return totalBudget / departments.size();
    }

    public int identifyAvailableProjects() {
        int count = 0;
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project.getSiteCode() == "production") {
                    count++;
                }
            }
        }
        return count;
    }

    public List<FundingGroupType> getFundingGroupTypeCommunityProjects() {
        List<FundingGroupType> types = new ArrayList<>();
        for (Department department : departments) {
            for (Project project : department.getProjects()) {
                if (project.getTitle().contains("Community")) {
                    types.add(project.getFundingGroupType());
                }
            }
        }
        return types;
    }
}

 class Department {
    private final String id;
    private final String email;
    private final List<Employee> employees;
    private final List<Project> projects;

    public Department(String id, String email) {
        this.id = id;
        this.email = email;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void addProject(Project project) {
        this.projects.add(project);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setID(String id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

 class Employee {
    private enum EmployeeType {
        TEMPORARY, PERMANENT
    }

    private String name;
    private String email;
    private String ID;
    private String number;
    private EmployeeType type;

    public Employee(String name, String email, String ID, String number) {
        this.name = name;
        this.email = email;
        this.ID = ID;
        this.number = number;
        this.type = EmployeeType.TEMPORARY;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getTypeId() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getID() {
        return ID;
    }

    public String getNumber() {
        return number;
    }
}

 enum FundingGroupType {
    PRIVATE,
    GOVERNMENT,
   _MIXED
}

 enum FundingGroupTypeCommunity {
    PRIVATE,
    GOVERNMENT,
   _MIXED
}

 class Project {
    private final String title;
    private final Date budgetDate;
    private final String deadline;
    private final String budget;
    private final String description;
    private final String category;

    public Project(String title, String budget, String deadline, String description, String category) {
        this.title = title;
        this.budget = budget;
        this.deadline = deadline;
        this.description = description;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getBudget() {
        return budget;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}

 class ProductionProject extends Project {
    private final String siteCode;

    public ProductionProject(String siteCode) {
        this.siteCode = siteCode;
    }

    public String getSiteCode() {
        return siteCode;
    }
}

 class ResearchProject extends Project {}

 class EducationProject extends Project {}

 class CommunityProject extends Project {
    private final FundingGroupTypeCommunity fundingGroup;

    public CommunityProject(FundingGroupTypeCommunity fundingGroup) {
        super(fundingGroup.getFundingGroupTypeCommunity());
        this.fundingGroup = fundingGroup;
    }

    public FundingGroupTypeCommunity getFundingGroupType() {
        return fundingGroup.getFundingGroupTypeCommunity();
    }

    public String getFundingGroupType() {
        return fundingGroup.getFundingGroupTypeCommunity();
    }
}

 class FundingGroup extends Project {
    private final FundingGroupType fundingGroupType;

    public FundingGroup(String fundingGroupType) {
        super(fundingGroupType.toString());
        this.fundingGroupType = fundingGroupType;
    }

    public String getFundingGroupType() {
        return fundingGroupType.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:02:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:171: 错误: 找不到符号
    private final Date budgetDate;
                  ^
  符号:   类 Date
  位置: 类 Project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:254: 错误: 已在类 CommunityProject中定义了方法 getFundingGroupType()
    public String getFundingGroupType() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:38: 错误: 找不到符号
                if (project.getSiteCode() == "production") {
                           ^
  符号:   方法 getSiteCode()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:51: 错误: 找不到符号
                    types.add(project.getFundingGroupType());
                                     ^
  符号:   方法 getFundingGroupType()
  位置: 类型为Project的变量 project
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:89: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:93: 错误: 无法为 final 变量 email 分配值
        this.email = email;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:137: 错误: 不兼容的类型: EmployeeType无法转换为String
        return type;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:206: 错误: 无法为 final 变量 title 分配值
        this.title = title;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:210: 错误: 无法为 final 变量 budget 分配值
        this.budget = budget;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:214: 错误: 无法为 final 变量 deadline 分配值
        this.deadline = deadline;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:218: 错误: 无法为 final 变量 description 分配值
        this.description = description;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:222: 错误: 无法为 final 变量 category 分配值
        this.category = category;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:229: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
    public ProductionProject(String siteCode) {
                                              ^
  需要: String,String,String,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:238: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
 class ResearchProject extends Project {}
 ^
  需要: String,String,String,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:240: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
 class EducationProject extends Project {}
 ^
  需要: String,String,String,String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:246: 错误: 找不到符号
        super(fundingGroup.getFundingGroupTypeCommunity());
                          ^
  符号:   方法 getFundingGroupTypeCommunity()
  位置: 类型为FundingGroupTypeCommunity的变量 fundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:251: 错误: 找不到符号
        return fundingGroup.getFundingGroupTypeCommunity();
                           ^
  符号:   方法 getFundingGroupTypeCommunity()
  位置: 类型为FundingGroupTypeCommunity的变量 fundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:255: 错误: 找不到符号
        return fundingGroup.getFundingGroupTypeCommunity();
                           ^
  符号:   方法 getFundingGroupTypeCommunity()
  位置: 类型为FundingGroupTypeCommunity的变量 fundingGroup
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:263: 错误: 无法将类 Project中的构造器 Project应用到给定类型;
        super(fundingGroupType.toString());
        ^
  需要: String,String,String,String,String
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OPMS_sample1\src\FJC.java:264: 错误: 不兼容的类型: String无法转换为FundingGroupType
        this.fundingGroupType = fundingGroupType;
                                ^
20 个错误
=== END COMPILE LOG ===*/
