import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments;
    private List<Office> offices;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public boolean addDepartment(Department dept) {
        for (Department d : departments) {
            if (d.equals(dept)) {
                return false;
            }
        }
        departments.add(dept);
        if (dept.getOffices().isEmpty()) {
            if (!offices.isEmpty()) {
                Office head = offices.iterator().next();
                dept.setHeadquarters(head);
                offices.remove(head);
            }
        }
        for (Employee e : dept.getEmployees()) {
            employees.add(e);
        }
        return true;
    }

    public boolean deleteDepartment(Department dept) {
        for (Department d : departments) {
            if (d.equals(dept)) {
                departments.remove(d);
                if (d.getHeadquarters() != null) {
                    offices.remove(d.getHeadquarters());
                }
                for (Employee e : getEmployees()) {
                    if (e.getDepartment() == d) {
                        employees.remove(e);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> list = new ArrayList<>();
        for (Department d : departments) {
            if (!d.getManager()) {
                list.add(d);
            }
        }
        return list;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void assignManager(Employee e, Employee manager) {
        for (Employee emp : employees) {
            if (emp.getManager() == null && emp.equals(manager)) {
                emp.setManager(manager);
                return;
            }
        }
    }

    public List<Department> getDepartments() {
        return departments;
    }
}

 class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees;

    public Department(Department[] offices) {
        this.offices = new ArrayList<>();
        for (Office office : offices) {
            this.offices.add(office);
        }
    }

    public void assignOfficeAsHeadquarter(Office office) {
        for (Office currentHead : offices) {
            if (currentHead.equals(office)) {
                headquarter = office;
                return;
            }
        }
        if (!offices.isEmpty()) {
            Office firstOffice = offices.iterator().next();
            headquarter = firstOffice;
            offices.remove(firstOffice);
        }
    }

    public Office getHeadquarters() {
        return headquarter;
    }

    public boolean hasManager() {
        return manager != null;
    }

    public void deleteOffice(Office office) {
        for (Office o : offices) {
            if (o.equals(office)) {
                offices.remove(o);
                return;
            }
        }
    }

    public List<Office> getOffices() {
        return offices.toArray(new Office[0]);
    }
}

 class Employee {
    private Department department;
    private Office office;
    private List<Employee> employees;

    public Employee(Department dept, Office office) {
        this.department = dept;
        this.office = office;
        employees = new ArrayList<>();
    }

    public Department getDepartment() {
        return department;
    }

    public Office getOffice() {
        return office;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void assignManager(Employee e) {
        for (Employee emp : getEmployees()) {
            if (emp.equals(e)) {
                manager = e;
                return;
            }
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:09:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:6: 错误: 找不到符号
    private List<Office> offices;
                 ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:132: 错误: 找不到符号
    private Office office;
            ^
  符号:   类 Office
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:135: 错误: 找不到符号
    public Employee(Department dept, Office office) {
                                     ^
  符号:   类 Office
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:145: 错误: 找不到符号
    public Office getOffice() {
           ^
  符号:   类 Office
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:82: 错误: 找不到符号
    private List<Office> offices;
                 ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:83: 错误: 找不到符号
    private Office headquarter;
            ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:94: 错误: 找不到符号
    public void assignOfficeAsHeadquarter(Office office) {
                                          ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:108: 错误: 找不到符号
    public Office getHeadquarters() {
           ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:116: 错误: 找不到符号
    public void deleteOffice(Office office) {
                             ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:125: 错误: 找不到符号
    public List<Office> getOffices() {
                ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:24: 错误: 找不到符号
                Office head = offices.iterator().next();
                ^
  符号:   类 Office
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:29: 错误: 找不到符号
        for (Employee e : dept.getEmployees()) {
                              ^
  符号:   方法 getEmployees()
  位置: 类型为Department的变量 dept
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:56: 错误: 找不到符号
            if (!d.getManager()) {
                  ^
  符号:   方法 getManager()
  位置: 类型为Department的变量 d
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:69: 错误: 找不到符号
            if (emp.getManager() == null && emp.equals(manager)) {
                   ^
  符号:   方法 getManager()
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:70: 错误: 找不到符号
                emp.setManager(manager);
                   ^
  符号:   方法 setManager(Employee)
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:89: 错误: 找不到符号
        for (Office office : offices) {
             ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:95: 错误: 找不到符号
        for (Office currentHead : offices) {
             ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:102: 错误: 找不到符号
            Office firstOffice = offices.iterator().next();
            ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:117: 错误: 找不到符号
        for (Office o : offices) {
             ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:126: 错误: 找不到符号
        return offices.toArray(new Office[0]);
                                   ^
  符号:   类 Office
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample5\src\FJC.java:156: 错误: 找不到符号
                manager = e;
                ^
  符号:   变量 manager
  位置: 类 Employee
21 个错误
=== END COMPILE LOG ===*/
