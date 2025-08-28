import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Department> departments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    /**
     * Adds a department to the company.
     * @param department The department to add
     * @return true if the department was added, false if it already exists
     */
    public boolean addDepartment(Department department) {
        if (departments.contains(department)) {
            return false;
        }
        departments.add(department);
        return true;
    }

    /**
     * Deletes a department from the company, removing its offices and employees (including the manager).
     * @param department The department to delete
     * @return true if the department was deleted, false if it does not exist in the company
     */
    public boolean deleteDepartment(Department department) {
        if (!departments.contains(department)) {
            return false;
        }
        departments.remove(department);

        Employee manager = department.getManager();
        if (manager != null) {
            employees.remove(manager);
            department.setManager(null);
        }

        List<Office> offices = new ArrayList<>(department.getOffices());
        for (Office office : offices) {
            department.deleteOffice(office);
        }

        return true;
    }

    /**
     * Lists departments without assigned managers.
     * @return List of departments with no managers, null if all have managers
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    /**
     * Assigns an employee as manager of a department.
     * @param employee Employee to assign
     * @param department Target department
     * @return true if successful, false if employee not found or department already managed
     */
    public boolean assignManager(Employee employee, Department department) {
        if (!employees.contains(employee)) {
            return false;
        }
        if (department.getManager() != null) {
            return false;
        }
        department.setManager(employee);
        return true;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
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

class Department {
    private List<Office> offices = new ArrayList<>();
    private Office headquarter;
    private Employee manager;

    /**
     * Assigns an office as department headquarters.
     * @param office Office to designate
     * @return true if valid office and no existing headquarters
     */
    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office) && headquarter == null) {
            headquarter = office;
            return true;
        }
        return false;
    }

    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Removes an employee (manager) from the department.
     * @param employee Target employee
     * @return true if manager was removed
     */
    public boolean deleteEmployee(Employee employee) {
        if (manager != null && manager.equals(employee)) {
            manager.setManagedDepartment(null);
            manager = null;
            return true;
        }
        return false;
    }

    /**
     * Removes an office from the department.
     * @param office Office to remove
     * @return true if office was found and removed
     */
    public boolean deleteOffice(Office office) {
        boolean removed = offices.remove(office);
        if (removed) {
            office.setDepartment(null);
            if (headquarter == office) {
                headquarter = null;
            }
        }
        return removed;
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

    public Office getHeadquarter() {
        return headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        if (this.manager != null) {
            this.manager.setManagedDepartment(null);
        }
        this.manager = manager;
        if (manager != null) {
            manager.setManagedDepartment(this);
        }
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

class Employee {
    private Department managedDepartment;

    public Department getManagedDepartment() {
        return managedDepartment;
    }

    public void setManagedDepartment(Department managedDepartment) {
        this.managedDepartment = managedDepartment;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:56:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
