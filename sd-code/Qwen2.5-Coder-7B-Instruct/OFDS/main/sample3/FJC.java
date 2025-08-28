import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a Company in the Online Food Delivery System.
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
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(Employee::isFullTime).count();
    }

    /**
     * Get registration numbers of all vehicles driven by part-time employees.
     * @return A list of vehicle registration numbers.
     */
    public List<String> getVehicleRegistrationNumbersByPartTimeEmployees() {
        return vehicles.stream()
                .filter(Vehicle::isRented)
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(Vehicle::isRented).count();
    }

    /**
     * Get names of all employees who are currently driving a vehicle.
     * @return A list of driver names.
     */
    public List<String> getDrivers() {
        return employees.stream()
                .filter(Employee::isDriver)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    public List<Vehicle> getVehicles() { return vehicles; }
    public void setVehicles(List<Vehicle> vehicles) { this.vehicles = vehicles; }
}

/**
 * Represents an Employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private boolean isFullTime;
    private boolean isDriver;
    private Driver driver;

public Employee() {
        this.isDriver = false;
        this.driver = null;
    }
    public Employee(String name, boolean isFullTime) {
        this.name = name;
        this.isFullTime = isFullTime;
        this.isDriver = false;
        this.driver = null;
    }

    /**
     * Check if the employee is a full-time employee.
     * @return true if the employee is full-time, false otherwise.
     */
    public boolean isFullTime() { return isFullTime; }

    /**
     * Check if the employee is a part-time employee.
     * @return true if the employee is part-time, false otherwise.
     */
    public boolean isPartTime() { return !isFullTime; }

    /**
     * Check if the employee is a driver.
     * @return true if the employee is a driver, false otherwise.
     */
    public boolean isDriver() { return isDriver; }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isFullTime() { return isFullTime; }
    public void setFullTime(boolean fullTime) { isFullTime = fullTime; }
    public boolean isDriver() { return isDriver; }
    public void setDriver(boolean driver) { isDriver = driver; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}

/**
 * Represents a Vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private boolean isOwned;
    private boolean isRented;
    private Driver driver;

public Vehicle() {
        this.isRented = false;
        this.driver = null;
    }
    public Vehicle(String registrationNumber, boolean isOwned) {
        this.registrationNumber = registrationNumber;
        this.isOwned = isOwned;
        this.isRented = false;
        this.driver = null;
    }

    /**
     * Check if the vehicle is owned.
     * @return true if the vehicle is owned, false otherwise.
     */
    public boolean isOwned() { return isOwned; }

    /**
     * Check if the vehicle is rented.
     * @return true if the vehicle is rented, false otherwise.
     */
    public boolean isRented() { return isRented; }

    /**
     * Get the registration number of the vehicle.
     * @return The registration number.
     */
    public String getRegistrationNumber() { return registrationNumber; }

    // Getters and Setters
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    public boolean isOwned() { return isOwned; }
    public void setOwned(boolean owned) { isOwned = owned; }
    public boolean isRented() { return isRented; }
    public void setRented(boolean rented) { isRented = rented; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}

/**
 * Represents a Driver in the Online Food Delivery System.
 */
 class Driver {
    private Employee employee;
    private Vehicle vehicle;

public Driver() {
    }
    public Driver(Employee employee, Vehicle vehicle) {
        this.employee = employee;
        this.vehicle = vehicle;
    }

    /**
     * Get the name of the driver.
     * @return The driver's name.
     */
    public String getDriverName() { return employee.getName(); }

    /**
     * Get the vehicle the driver is assigned to.
     * @return The vehicle.
     */
    public Vehicle getVehicle() { return vehicle; }

    // Getters and Setters
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:145: 错误: 已在类 Vehicle中定义了方法 getRegistrationNumber()
    public String getRegistrationNumber() { return registrationNumber; }
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:147: 错误: 已在类 Vehicle中定义了方法 isOwned()
    public boolean isOwned() { return isOwned; }
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:149: 错误: 已在类 Vehicle中定义了方法 isRented()
    public boolean isRented() { return isRented; }
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:182: 错误: 已在类 Driver中定义了方法 getVehicle()
    public Vehicle getVehicle() { return vehicle; }
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:102: 错误: 已在类 Employee中定义了方法 isFullTime()
    public boolean isFullTime() { return isFullTime; }
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:104: 错误: 已在类 Employee中定义了方法 isDriver()
    public boolean isDriver() { return isDriver; }
                   ^
6 个错误
=== END COMPILE LOG ===*/
