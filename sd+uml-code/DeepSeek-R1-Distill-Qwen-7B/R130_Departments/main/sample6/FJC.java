import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        departments = new ArrayList<>();
        employees = new ArrayList<>();
    }

    public boolean addDepartment(Department d) {
        if (departments.contains(d)) {
            return false;
        }
        departments.add(d);
        return true;
    }

    public boolean deleteDepartment(Department d) {
        if (!departments.contains(d)) {
            return false;
        }
        if (d.hasManager()) {
            return false;
        }
        List<Office> offices = d.getOffices();
        for (Office o : offices) {
            int index = offices.indexOf(o);
            if (index >= 0) {
                offices.remove(index);
            }
        }
        if (!d.getManager().equals(null)) {
            employees.remove(d.getManager());
        }
        departments.remove(d);
        return true;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department d : departments) {
            if (!d.hasManager()) {
                result.add(d);
            }
        }
        if (result.isEmpty()) {
            return null;
        }
        return result;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public boolean assignManager(Employee e, Department d) {
        if (employees.contains(e)) {
            if (d.hasManager()) {
                return false;
            }
            d.setManager(e);
            return true;
        } else {
            return false;
        }
    }
}

 class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;

    public Department(List<Office> offices, Office headquarter, Employee manager) {
        this.offices = new ArrayList<>(offices);
        this.headquarter = headquarter;
        this.manager = manager;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public void assignOfficeAsHeadquarter(Office o) {
        if (offices.contains(o)) {
            headquarter = o;
        } else {
            return false;
        }
    }

    public boolean hasManager() {
        return manager != null;
    }

    public void deleteOffice(Office o) {
        if (offices.contains(o)) {
            int index = offices.indexOf(o);
            if (index >= 0) {
                offices.remove(index);
            }
        }
        if (o == headquarter) {
            headquarter = null;
        }
    }

    public void setOffice(Office o) {
        if (!offices.isEmpty()) {
            int index = offices.size() - 1;
            offices.set(index, o);
        }
    }

    public void setHeadquarter(Office o) {
        headquarter = o;
    }

    public void setManager(Employee e) {
        manager = e;
    }
}

 class Office {
    private String name;
    private int year;
    private int floor;
    private int location;
    private int officeNumber;

    public Office(String name, int year, int floor, int location, int officeNumber) {
        this.name = name;
        this.year = year;
        this.floor = floor;
        this.location = location;
        this.officeNumber = officeNumber;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public int getFloor() {
        return floor;
    }

    public int getLocation() {
        return location;
    }

    public int getOfficeNumber() {
        return officeNumber;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:08:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:55: 错误: 找不到符号
    public List<Employee> getEmployees() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:59: 错误: 找不到符号
    public boolean assignManager(Employee e, Department d) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:75: 错误: 找不到符号
    private Employee manager;
            ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:77: 错误: 找不到符号
    public Department(List<Office> offices, Office headquarter, Employee manager) {
                                                                ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:87: 错误: 找不到符号
    public Employee getManager() {
           ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:130: 错误: 找不到符号
    public void setManager(Employee e) {
                           ^
  符号:   类 Employee
  位置: 类 Department
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R130_Departments_sample6\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
8 个错误
=== END COMPILE LOG ===*/
