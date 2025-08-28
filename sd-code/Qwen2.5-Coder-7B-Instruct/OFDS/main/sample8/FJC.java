import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company and has a name, a list of employees, and a list of vehicles.
 */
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

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        vehicle.setDriver(null); // Clear driver reference
    }

    /**
     * Returns the number of full-time employees.
     * @return The number of full-time employees.
     */
    public int getNumberOfFullTimeEmployees() {
        return (int) employees.stream().filter(e -> "full-time".equals(e.getEmployeeType())).count();
    }

    /**
     * Returns a list of registration numbers of vehicles driven by part-time employees.
     * @return The list of registration numbers.
     */
    public List<String> getRegistrationNumbersOfPartTimeEmployeesDrivenVehicles() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && "part-time".equals(driver.getEmployeeType())) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Returns the number of rented vehicles.
     * @return The number of rented vehicles.
     */
    public int getNumberOfRentedVehicles() {
        return (int) vehicles.stream().filter(v -> "rented".equals(v.getVehicleType())).count();
    }

    /**
     * Returns a list of names of employees currently driving a vehicle.
     * @return The list of names.
     */
    public List<String> getNamesOfEmployeesDrivingVehicles() {
        List<String> names = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null) {
                names.add(driver.getName());
            }
        }
        return names;
    }
}

/**
 * Represents an employee and has a name, an employee type (part-time or full-time), and a list of vehicles they are assigned to.
 */
 class Employee {
    private String name;
    private String employeeType;
    private List<Vehicle> assignedVehicles;

public Employee() {
        this.assignedVehicles = new ArrayList<>();
    }
    public Employee(String name, String employeeType) {
        this.name = name;
        this.employeeType = employeeType;
        this.assignedVehicles = new ArrayList<>();
    }

    /**
     * Sets the employee's name.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the employee's name.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the employee's type (part-time or full-time).
     * @param type The type to set.
     */
    public void setEmployeeType(String type) {
        this.employeeType = type;
    }

    /**
     * Returns the employee's type (part-time or full-time).
     * @return The type of the employee.
     */
    public String getEmployeeType() {
        return employeeType;
    }

    /**
     * Adds a vehicle to the employee's list of assigned vehicles.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        assignedVehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the employee's list of assigned vehicles.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        assignedVehicles.remove(vehicle);
    }
}

/**
 * Represents a vehicle and has a registration number, a vehicle type (owned or rented), and a driver.
 */
 class Vehicle {
    private String registrationNumber;
    private String vehicleType;
    private Employee driver;

public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        this.driver = null;
    }

    /**
     * Sets the vehicle's registration number.
     * @param registrationNumber The registration number to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Returns the vehicle's registration number.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the vehicle's type (owned or rented).
     * @param type The type to set.
     */
    public void setVehicleType(String type) {
        this.vehicleType = type;
    }

    /**
     * Returns the vehicle's type (owned or rented).
     * @return The type of the vehicle.
     */
    public String getVehicleType() {
        return vehicleType;
    }

    /**
     * Sets the driver of the vehicle.
     * @param driver The driver to set.
     */
    public void setDriver(Employee driver) {
        this.driver = driver;
    }

    /**
     * Returns the driver of the vehicle.
     * @return The driver of the vehicle.
     */
    public Employee getDriver() {
        return driver;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:46:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
