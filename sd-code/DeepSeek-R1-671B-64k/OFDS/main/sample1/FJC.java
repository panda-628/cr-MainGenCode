import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the type of employment for an employee.
 */
enum EmployeeType {
    FULL_TIME, 
    PART_TIME
}

/**
 * Represents the ownership type of a vehicle.
 */
enum VehicleType {
    OWNED, 
    RENTED
}

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

public Company() {
    }
    public Company(String name) {
        this.name = name;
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
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found).
     */
    public List<String> getVehiclesDrivenByPartTimeEmployees() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getAssignedVehicle() != null)
                .map(e -> e.getAssignedVehicle().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream()
                .filter(v -> v.getType() == VehicleType.RENTED)
                .count();
    }

    /**
     * Finds names of employees currently assigned to drive vehicles.
     * @return List of employee names (empty if none found).
     */
    public List<String> getNamesOfDrivers() {
        return employees.stream()
                .filter(e -> e.getAssignedVehicle() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle assignedVehicle;

public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    /**
     * Sets the assigned vehicle with bidirectional relationship management.
     * @param vehicle The vehicle to assign to this employee.
     */
    public void setAssignedVehicle(Vehicle vehicle) {
        if (this.assignedVehicle == vehicle) {
            return;
        }

        Vehicle previousVehicle = this.assignedVehicle;
        this.assignedVehicle = vehicle;

        if (previousVehicle != null && previousVehicle.getDriver() == this) {
            previousVehicle.setDriver(null);
        }

        if (vehicle != null && vehicle.getDriver() != this) {
            vehicle.setDriver(this);
        }
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public Employee getDriver() {
        return driver;
    }

    /**
     * Sets the driver with bidirectional relationship management.
     * @param driver The employee to assign as driver for this vehicle.
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }

        Employee previousDriver = this.driver;
        this.driver = driver;

        if (previousDriver != null && previousDriver.getAssignedVehicle() == this) {
            previousDriver.setAssignedVehicle(null);
        }

        if (driver != null && driver.getAssignedVehicle() != this) {
            driver.setAssignedVehicle(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:50:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
