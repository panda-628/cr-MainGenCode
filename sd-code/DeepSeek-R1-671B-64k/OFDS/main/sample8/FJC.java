import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Enums for types
enum EmployeeType {
    PART_TIME, FULL_TIME
}

enum VehicleType {
    OWNED, RENTED
}

class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

public Company() {
    }
    public Company(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    // Employee management
    public void addEmployee(Employee employee) {
        if (employee == null || employees.contains(employee)) {
            return;
        }
        employees.add(employee);
        employee.setCompany(this);
    }

    public void removeEmployee(Employee employee) {
        if (employee == null) {
            return;
        }
        if (employees.remove(employee)) {
            employee.setCompany(null);
        }
    }

    // Vehicle management
    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null || vehicles.contains(vehicle)) {
            return;
        }
        vehicles.add(vehicle);
        vehicle.setCompany(this);
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        if (vehicles.remove(vehicle)) {
            vehicle.setCompany(null);
        }
    }

    /**
     * Count the number of full-time employees in this company.
     * @return The count of full-time employees.
     */
    public long countFullTimeEmployees() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Find registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found).
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME)
                .filter(e -> e.getVehicle() != null)
                .map(e -> e.getVehicle().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Count the number of rented vehicles in this company.
     * @return The count of rented vehicles.
     */
    public long countRentedVehicles() {
        return vehicles.stream()
                .filter(v -> v.getType() == VehicleType.RENTED)
                .count();
    }

    /**
     * Find names of employees currently driving a vehicle.
     * @return List of employee names (empty if none found).
     */
    public List<String> findEmployeesDrivingVehicles() {
        return employees.stream()
                .filter(e -> e.getVehicle() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}

class Employee {
    private String name;
    private EmployeeType type;
    private Company company;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and setters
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Assigns a vehicle to this employee and updates bidirectional relationships.
     * @param vehicle The vehicle to assign (null to unassign).
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }

        Vehicle oldVehicle = this.vehicle;
        this.vehicle = null; // Break link to avoid recursion

        if (oldVehicle != null) {
            oldVehicle.setDriver(null);
        }

        this.vehicle = vehicle;
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Company company;
    private Employee driver;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    // Getters and setters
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Employee getDriver() {
        return driver;
    }

    /**
     * Assigns a driver to this vehicle and updates bidirectional relationships.
     * @param driver The employee to assign as driver (null to unassign).
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }

        Employee oldDriver = this.driver;
        this.driver = null; // Break link to avoid recursion

        if (oldDriver != null) {
            oldDriver.setVehicle(null);
        }

        this.driver = driver;
        if (driver != null) {
            driver.setVehicle(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:46:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
