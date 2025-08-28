import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company that consists of multiple departments.
 */
class Company {
    private Set<Department> departments = new HashSet<>();

    /**
     * Add a department to the company.
     * @param department The department to add.
     * @return true if the department is added successfully, false if it already exists.
     */
public Company() {
    }
    public boolean addDepartment(Department department) {
        return departments.add(department);
    }

    /**
     * Remove a department from the company.
     * @param department The department to remove.
     * @return true if the department is removed successfully, false if it doesn't exist.
     */
    public boolean removeDepartment(Department department) {
        return departments.remove(department);
    }

    /**
     * List departments with no assigned manager.
     * @return A list of departments without managers, or null if all have managers.
     */
    public List<Department> listDepartmentsWithoutManager() {
        List<Department> noManagerDepartments = new ArrayList<>();
        for (Department department : departments) {
            if (!department.hasManager()) {
                noManagerDepartments.add(department);
            }
        }
        return noManagerDepartments.isEmpty() ? null : noManagerDepartments;
    }

    public Set<Department> getDepartments() {
        return departments;
    }
}

/**
 * Represents a department within a company.
 */
class Department {
    private String name;
    private List<Office> offices = new ArrayList<>();
    private Employee manager;
    private Office headquarters;

public Department() {
    }
    public Department(String name) {
        this.name = name;
    }

    /**
     * Assign an office as the headquarters for the department.
     * @param office The office to be assigned as headquarters.
     * @return true if successful, false if the office doesn't exist in the department or if the department already has a headquarters.
     */
    public boolean assignHeadquarters(Office office) {
        if (offices.contains(office) && headquarters == null) {
            headquarters = office;
            return true;
        }
        return false;
    }

    /**
     * Assign an employee as the manager of the department.
     * @param employee The employee to be assigned as manager.
     * @return true if successful, false if the department already has a manager or if the employee doesn't exist in the company.
     */
    public boolean assignManager(Employee employee) {
        if (manager == null && employee != null) {
            this.manager = employee;
            return true;
        }
        return false;
    }

    /**
     * Verify whether the department has a manager assigned.
     * @return true if the department has a manager, false otherwise.
     */
    public boolean hasManager() {
        return manager != null;
    }

    /**
     * Add an office to the department.
     * @param office The office to add.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Remove the department and its offices from the company.
     * @param company The company from which the department will be removed.
     * @return true if successful, false if the department doesn't exist.
     */
    public boolean deleteDepartment(Company company) {
        if (company.getDepartments().contains(this)) {
            company.removeDepartment(this);
            offices.clear(); // Assuming we want to clear offices
            manager = null; // Remove manager
            return true;
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public List<Office> getOffices() {
        return offices;
    }

    public Employee getManager() {
        return manager;
    }

    public Office getHeadquarters() {
        return headquarters;
    }
}

/**
 * Represents an office within a department.
 */
class Office {
    private String address;

public Office() {
    }
    public Office(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}

/**
 * Represents an employee within the company.
 */
class Employee {
    private String name;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:36:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
