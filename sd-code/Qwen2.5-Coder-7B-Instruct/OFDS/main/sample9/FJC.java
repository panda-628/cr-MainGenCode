import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a vehicle with a registration number and type.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Driver driver;

    /**
     * Constructor for Vehicle.
     * @param registrationNumber The vehicle's registration number.
     * @param type The vehicle's type (owned or rented).
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    /**
     * Get the registration number of the vehicle.
     * @return The registration number.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Set the registration number of the vehicle.
     * @param registrationNumber The registration number.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Get the type of the vehicle.
     * @return The vehicle type.
     */
    public VehicleType getType() {
        return type;
    }

    /**
     * Set the type of the vehicle.
     * @param type The vehicle type.
     */
    public void setType(VehicleType type) {
        this.type = type;
    }

    /**
     * Get the driver of the vehicle.
     * @return The driver.
     */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Set the driver of the vehicle.
     * @param driver The driver.
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}

/**
 * Enum representing the type of a vehicle.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Represents a company with employees and vehicles.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructor for Company.
     * @param name The company's name.
     */
public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Get the company's name.
     * @return The company's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the company's name.
     * @param name The company's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the list of employees.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Set the list of employees.
     * @param employees The list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Get the list of vehicles.
     * @return The list of vehicles.
     */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Set the list of vehicles.
     * @param vehicles The list of vehicles.
     */
    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Count the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers.
     */
    public List<String> findPartTimeDriverVehicleRegistrationNumbers() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getDriver() != null)
                .map(e -> e.getDriver().getVehicle().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(v -> v.getType() == VehicleType.RENTED).count();
    }

    /**
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of employee names.
     */
    public List<String> findEmployeesDrivingVehicle() {
        return vehicles.stream()
                .filter(v -> v.getDriver() != null)
                .map(v -> v.getDriver().getEmployee().getName())
                .collect(Collectors.toList());
    }
}

/**
 * Enum representing the type of an employee.
 */
enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

/**
 * Represents an employee with a name and type.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Driver driver;

    /**
     * Constructor for Employee.
     * @param name The employee's name.
     * @param type The employee's type.
     */
public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Get the employee's name.
     * @return The employee's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the employee's name.
     * @param name The employee's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the employee's type.
     * @return The employee's type.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the employee's type.
     * @param type The employee's type.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the driver role of the employee.
     * @return The driver role.
     */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Set the driver role of the employee.
     * @param driver The driver role.
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Check if the employee is a driver.
     * @return True if the employee is a driver, false otherwise.
     */
    public boolean isDriver() {
        return driver != null;
    }
}

/**
 * Represents a driver role.
 */
 class Driver {
    private Employee employee;
    private Vehicle vehicle;

    /**
     * Constructor for Driver.
     * @param employee The employee who is a driver.
     * @param vehicle The vehicle driven by the employee.
     */
public Driver() {
    }
    public Driver(Employee employee, Vehicle vehicle) {
        this.employee = employee;
        this.vehicle = vehicle;
        employee.setDriver(this);
        vehicle.setDriver(this);
    }

    /**
     * Get the employee who is a driver.
     * @return The employee.
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Set the employee who is a driver.
     * @param employee The employee.
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Get the vehicle driven by the employee.
     * @return The vehicle.
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Set the vehicle driven by the employee.
     * @param vehicle The vehicle.
     */
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:43:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
