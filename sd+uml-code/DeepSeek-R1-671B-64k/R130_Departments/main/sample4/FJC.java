 class Employee {
    private Department managedDepartment;

    public Department getManagedDepartment() {
        return managedDepartment;
    }

    public void setManagedDepartment(Department managedDepartment) {
        this.managedDepartment = managedDepartment;
    }
}

 class Office {
    private Department department;

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}

import java.util.ArrayList;
import java.util.List;

 class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns the specified office as the headquarter of this department.
     * The office must be part of the department's offices. If the department
     * already has a headquarter, this method returns false.
     * @param office The office to set as headquarter.
     * @return true if the headquarter was assigned successfully, false if the
     *         office is not part of the department or the department already has a headquarter.
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (office == null) {
            headquarter = null;
            return true;
        }
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
            return true;
        }
        return false;
    }

    public List<Office> getOffices() {
        return new ArrayList<>(offices);
    }

    public void setOffice(Office office) {
        if (!offices.contains(office)) {
            offices.add(office);
            office.setDepartment(this);
        }
    }

    public boolean deleteOffice(Office office) {
        if (offices.remove(office)) {
            office.setDepartment(null);
            if (office.equals(headquarter)) {
                headquarter = null;
            }
            return true;
        }
        return false;
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    /**
     * Checks if this department has a manager assigned.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes the specified department from the company.
     * Removes all offices associated with the department, including the headquarter.
     * Also removes the department's manager and any employees associated with the department from the company.
     * @param department The department to delete.
     * @return true if the department was successfully deleted, false if the department does not exist.
     */
    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            List<Office> officesToRemove = new ArrayList<>(department.getOffices());
            for (Office office : officesToRemove) {
                department.deleteOffice(office);
            }
            department.assignOfficeAsHeadquarter(null);
            Employee manager = department.getManager();
            if (manager != null) {
                employees.remove(manager);
                manager.setManagedDepartment(null);
                department.setManager(null);
            }
            return true;
        }
        return false;
    }

    /**
     * Lists all departments in the company that do not have a manager assigned.
     * @return A list of departments without managers, or null if all departments have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> departmentsWithoutManager = departments.stream()
            .filter(d -> !d.hasManager())
            .collect(Collectors.toList());
        return departmentsWithoutManager.isEmpty() ? null : departmentsWithoutManager;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Assigns an employee as the manager of a specified department.
     * The employee must be part of the company's employees, and the department must not already have a manager.
     * @param employee The employee to assign as manager.
     * @param department The department to assign the manager to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee) || !departments.contains(department)) {
            return false;
        }
        if (department.getManager() != null || employee.getManagedDepartment() != null) {
            return false;
        }
        department.setManager(employee);
        employee.setManagedDepartment(department);
        return true;
    }

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public boolean addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            return false;
        }
        employees.add(employee);
        return true;
    }

    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:57:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample4\src\FJC.java:25: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample4\src\FJC.java:26: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample4\src\FJC.java:96: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample4\src\FJC.java:97: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R130_Departments_sample4\src\FJC.java:98: 错误: 需要 class、interface、enum 或 record
import java.util.stream.Collectors;
^
5 个错误
=== END COMPILE LOG ===*/
