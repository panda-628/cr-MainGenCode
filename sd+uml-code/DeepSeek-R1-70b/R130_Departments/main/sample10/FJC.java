import java.util.ArrayList;
import java.util.List;

class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof Employee)) return false;
        Employee employee = (Employee) obj;
        return this.name.equals(employee.getName());
    }
}

class Office {
    private String location;

    public Office(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof Office)) return false;
        Office office = (Office) obj;
        return this.location.equals(office.getLocation());
    }
}

class Department {
    private List<Office> offices;
    private Office headquarter;
    private Employee manager;
    private List<Employee> employees;

    public Department() {
        this.offices = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public boolean assignOfficeAsHeadquarter(Office office) {
        if (offices.contains(office)) {
            this.headquarter = office;
            return true;
        }
        return false;
    }

    public boolean hasManager() {
        return this.manager != null;
    }

    public boolean deleteEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (employee.equals(this.manager)) {
                this.manager = null;
            }
            return true;
        }
        return false;
    }

    public boolean deleteOffice(Office office) {
        if (offices.remove(office)) {
            if (office.equals(this.headquarter)) {
                this.headquarter = null;
            }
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
        }
    }

    public Office getHeadquarter() {
        return headquarter;
    }

    public void setHeadquarter(Office headquarter) {
        this.headquarter = headquarter;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }
}

class Company {
    private List<Department> departments;
    private List<Employee> employees;

    public Company() {
        this.departments = new ArrayList<>();
        this.employees = new ArrayList<>();
    }

    public boolean addDepartment(Department department) {
        if (!departments.contains(department)) {
            departments.add(department);
            return true;
        }
        return false;
    }

    public boolean deleteDepartment(Department department) {
        if (departments.remove(department)) {
            for (Employee emp : department.getEmployees()) {
                employees.remove(emp);
            }
            department.getEmployees().clear();
            department.getOffices().clear();
            department.setHeadquarter(null);
            department.setManager(null);
            return true;
        }
        return false;
    }

    public List<Department> listDepartmentsWithoutManager() {
        List<Department> result = new ArrayList<>();
        for (Department dept : departments) {
            if (dept.getManager() == null) {
                result.add(dept);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean assignManager(Employee employee, Department department) {
        if (employees.contains(employee) && departments.contains(department)) {
            if (department.getManager() == null) {
                department.setManager(employee);
                return true;
            }
        }
        return false;
    }

    public List<Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:24:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
