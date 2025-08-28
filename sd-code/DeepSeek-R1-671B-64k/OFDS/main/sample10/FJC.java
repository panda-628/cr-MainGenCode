import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 enum EmployeeType {
    PART_TIME, FULL_TIME
}

 enum VehicleType {
    OWNED, RENTED
}

 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and Setters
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

    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Assigns a vehicle to this employee, updating bidirectional references.
     * Removes existing vehicle assignment if present.
     * 
     * @param vehicle The vehicle to assign (null to remove current assignment)
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }
        Vehicle previousVehicle = this.vehicle;
        this.vehicle = null;
        if (previousVehicle != null) {
            previousVehicle.setDriver(null);
        }
        this.vehicle = vehicle;
        if (vehicle != null && vehicle.getDriver() != this) {
            vehicle.setDriver(this);
        }
    }
}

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

    // Getters and Setters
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
     * Assigns a driver to this vehicle, updating bidirectional references.
     * Removes existing driver assignment if present.
     * 
     * @param driver The employee to assign as driver (null to remove current driver)
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }
        Employee previousDriver = this.driver;
        this.driver = null;
        if (previousDriver != null) {
            previousDriver.setVehicle(null);
        }
        this.driver = driver;
        if (driver != null && driver.getVehicle() != this) {
            driver.setVehicle(this);
        }
    }
}

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    // Getters and Setters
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

    // Helper methods to add employees/vehicles
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    // Computational methods

    /**
     * Counts the number of full-time employees in the company.
     * @return Count of full-time employees.
     * @logic Filters employees by FULL_TIME type and counts matches.
     */
    public long countFullTimeEmployees() {
        return employees.stream()
                .filter(emp -> emp.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none).
     * @logic Checks vehicles driven by employees with PART_TIME type.
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        return vehicles.stream()
                .filter(v -> v.getDriver() != null && v.getDriver().getType() == EmployeeType.PART_TIME)
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return Count of rented vehicles.
     * @logic Filters vehicles by RENTED type and counts matches.
     */
    public long countRentedVehicles() {
        return vehicles.stream()
                .filter(v -> v.getType() == VehicleType.RENTED)
                .count();
    }

    /**
     * Finds names of employees currently driving vehicles.
     * @return List of employee names (empty if none).
     * @logic Checks employees with assigned vehicles.
     */
    public List<String> findEmployeesDrivingVehicles() {
        return employees.stream()
                .filter(emp -> emp.getVehicle() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:47:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
