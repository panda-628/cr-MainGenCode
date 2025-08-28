import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

public Company() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Returns the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee e : employees) {
            if (e.getType().equals("FT")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns a list of registration numbers of vehicles driven by part-time employees.
     * @return A list of registration numbers, null if none.
     */
    public List<String> partTimeVehicleRegistrations() {
        Set<String> registrations = new HashSet<>();
        for (Employee e : employees) {
            if (e.getType().equals("PT")) {
                for (Vehicle v : e.getAssignedVehicles()) {
                    registrations.add(v.getRegistration());
                }
            }
        }
        return new ArrayList<>(registrations);
    }

    /**
     * Returns the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v.getType().equals("Rented")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the names of all employees who are currently driving a vehicle.
     * @return A list of employee names, null if none.
     */
    public List<String> activeDriverNames() {
        List<String> names = new ArrayList<>();
        for (Employee e : employees) {
            if (!e.getAssignedVehicles().isEmpty()) {
                names.add(e.getName());
            }
        }
        return names;
    }
}

 class Employee {
    private String name;
    private String type;
    private List<Vehicle> assignedVehicles;

public Employee() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Vehicle> getAssignedVehicles() {
        return assignedVehicles;
    }

    public void setAssignedVehicles(List<Vehicle> assignedVehicles) {
        this.assignedVehicles = assignedVehicles;
    }
}

 class Vehicle {
    private String registration;
    private String type;
    private List<Employee> assignedEmployees;

public Vehicle() {
    }
    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Employee> getAssignedEmployees() {
        return assignedEmployees;
    }

    public void setAssignedEmployees(List<Employee> assignedEmployees) {
        this.assignedEmployees = assignedEmployees;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:28:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
