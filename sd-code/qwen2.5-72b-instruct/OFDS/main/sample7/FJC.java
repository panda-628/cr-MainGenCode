import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a new Company with the given name.
     * @param name The name of the company.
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
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.isFullTime()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && !driver.isFullTime()) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.isRented()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees driving vehicles.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> employeeNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null) {
                employeeNames.add(driver.getName());
            }
        }
        return employeeNames;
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
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private boolean isFullTime; // true for full-time, false for part-time
    private Vehicle vehicle; // The vehicle this employee is driving

    /**
     * Constructs a new Employee with the given name and employment type.
     * @param name The name of the employee.
     * @param isFullTime Whether the employee is full-time.
     */
public Employee() {
        this.vehicle = null;
    }
    public Employee(String name, boolean isFullTime) {
        this.name = name;
        this.isFullTime = isFullTime;
        this.vehicle = null;
    }

    /**
     * Assigns this employee as the driver of a vehicle.
     * @param vehicle The vehicle to assign.
     */
    public void assignVehicle(Vehicle vehicle) {
        if (this.vehicle != null) {
            this.vehicle.detachDriver(); // Detach from the current vehicle
        }
        this.vehicle = vehicle;
        vehicle.setDriver(this); // Maintain back-reference
    }

    /**
     * Detaches this employee from their current vehicle.
     */
    public void detachVehicle() {
        if (this.vehicle != null) {
            this.vehicle.detachDriver();
            this.vehicle = null;
        }
    }

    /**
     * Checks if the employee is full-time.
     * @return True if the employee is full-time, false otherwise.
     */
    public boolean isFullTime() {
        return isFullTime;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private boolean isRented; // true for rented, false for owned
    private Employee driver; // The employee driving this vehicle

    /**
     * Constructs a new Vehicle with the given registration number and type.
     * @param registrationNumber The registration number of the vehicle.
     * @param isRented Whether the vehicle is rented.
     */
public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber, boolean isRented) {
        this.registrationNumber = registrationNumber;
        this.isRented = isRented;
        this.driver = null;
    }

    /**
     * Sets the driver of this vehicle.
     * @param driver The employee to set as the driver.
     */
    public void setDriver(Employee driver) {
        if (this.driver != null) {
            this.driver.detachVehicle(); // Detach the current driver
        }
        this.driver = driver;
        if (driver != null) {
            driver.assignVehicle(this); // Maintain back-reference
        }
    }

    /**
     * Detaches the current driver from this vehicle.
     */
    public void detachDriver() {
        if (this.driver != null) {
            this.driver.setVehicle(null);
            this.driver = null;
        }
    }

    /**
     * Checks if the vehicle is rented.
     * @return True if the vehicle is rented, false otherwise.
     */
    public boolean isRented() {
        return isRented;
    }

    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Employee getDriver() {
        return driver;
    }

    public void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:31:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
