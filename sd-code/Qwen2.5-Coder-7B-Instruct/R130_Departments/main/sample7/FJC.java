import java.util.*;

 class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    /**
     * Adds a department to the company.
     * @param dept The department to add.
     * @return True if the department was added successfully, false otherwise.
     */
    public boolean addDepartment(Department dept) {
        return departments.add(dept);
    }

    /**
     * Removes a department from the company.
     * @param dept The department to remove.
     * @return True if the department was removed successfully, false otherwise.
     */
    public boolean removeDepartment(Department dept) {
        if (!departments.remove(dept)) {
            return false;
        }
        dept.removeOffice(dept.getHeadquarters());
        dept.setManager(null);
        return true;
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * @param dept The department to assign the manager to.
     * @param emp The employee to assign as the manager.
     * @return True if the manager was assigned successfully, false otherwise.
     */
    public boolean assignManager(Department dept, Employee emp) {
        if (dept.hasManager() || !employees.contains(emp)) {
            return false;
        }
        dept.setManager(emp);
        return true;
    }

    /**
     * Assigns an office as the headquarters for a department.
     * @param dept The department to assign the headquarters to.
     * @param office The office to assign as the headquarters.
     * @return True if the headquarters was assigned successfully, false otherwise.
     */
    public boolean assignHeadquarters(Department dept, Office office) {
        if (!dept.getOffices().contains(office)) {
            return false;
        }
        dept.setHeadquarters(office);
        office.setIsHeadquarters(true);
        return true;
    }

    /**
     * Lists the departments of the company that have not been assigned a manager.
     * @return A list of departments without a manager, or null if all departments have a manager.
     */
    public List<Department> getDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (!dept.hasManager()) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

 class Department {
    private List<Office> offices;
    private Office headquarters;
    private Employee manager;

    public Department() {
        this.offices = new ArrayList<>();
        this.headquarters = null;
        this.manager = null;
    }

    /**
     * Adds an office to the department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Removes an office from the department.
     * @param office The office to remove.
     */
    public void removeOffice(Office office) {
        offices.remove(office);
        if (office == headquarters) {
            setHeadquarters(null);
        }
    }

    /**
     * Sets an employee as the manager of the department.
     * @param emp The employee to assign as the manager.
     */
    public void setManager(Employee emp) {
        this.manager = emp;
    }

    /**
     * Returns the headquarters office.
     * @return The headquarters office, or null if there is no headquarters.
     */
    public Office getHeadquarters() {
        return headquarters;
    }

    /**
     * Checks if the department has a manager assigned.
     * @return True if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

 class Office {
    private boolean isHeadquarters;

    public Office() {
        this.isHeadquarters = false;
    }

    /**
     * Sets whether the office is the headquarters for a department.
     * @param isHeadquarters True if the office is the headquarters, false otherwise.
     */
    public void setIsHeadquarters(boolean isHeadquarters) {
        this.isHeadquarters = isHeadquarters;
    }
}

 class Employee {
    // No specific methods required for computational requirements
public Employee() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:56: 错误: 找不到符号
        if (!dept.getOffices().contains(office)) {
                 ^
  符号:   方法 getOffices()
  位置: 类型为Department的变量 dept
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:59: 错误: 找不到符号
        dept.setHeadquarters(office);
            ^
  符号:   方法 setHeadquarters(Office)
  位置: 类型为Department的变量 dept
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R130_Departments_sample7\src\FJC.java:105: 错误: 找不到符号
            setHeadquarters(null);
            ^
  符号:   方法 setHeadquarters(<空值>)
  位置: 类 Department
3 个错误
=== END COMPILE LOG ===*/
