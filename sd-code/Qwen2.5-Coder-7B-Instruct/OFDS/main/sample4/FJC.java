import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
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
     * Counts the number of full-time employees in a company.
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.isFullTime()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in a company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeEmployeeDrivenVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.isPartTime() && employee.isDrivingVehicle()) {
                registrationNumbers.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in a company.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.isRented()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in a company.
     * @return A list of employee names currently driving a vehicle.
     */
    public List<String> getEmployeesCurrentlyDrivingVehicle() {
        List<String> employeeNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.isDrivingVehicle()) {
                employeeNames.add(employee.getName());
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
    private boolean isFullTime;
    private boolean isPartTime;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, boolean isFullTime, boolean isPartTime) {
        this.name = name;
        this.isFullTime = isFullTime;
        this.isPartTime = isPartTime;
    }

    /**
     * Checks if the employee is full-time.
     * @return True if the employee is full-time, false otherwise.
     */
    public boolean isFullTime() {
        return isFullTime;
    }

    /**
     * Checks if the employee is part-time.
     * @return True if the employee is part-time, false otherwise.
     */
    public boolean isPartTime() {
        return isPartTime;
    }

    /**
     * Checks if the employee is currently driving a vehicle.
     * @return True if the employee is driving a vehicle, false otherwise.
     */
    public boolean isDrivingVehicle() {
        return vehicle != null;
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
    private boolean isOwned;
    private boolean isRented;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, boolean isOwned, boolean isRented) {
        this.registrationNumber = registrationNumber;
        this.isOwned = isOwned;
        this.isRented = isRented;
    }

    /**
     * Checks if the vehicle is owned.
     * @return True if the vehicle is owned, false otherwise.
     */
    public boolean isOwned() {
        return isOwned;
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
}

/**
 * Represents a driver in the Online Food Delivery System.
 */
 class Driver extends Employee {
public Driver() {
    }
    public Driver(String name, boolean isFullTime, boolean isPartTime) {
        super(name, isFullTime, isPartTime);
    }

    /**
     * Returns the name of the driver.
     * @return The driver's name.
     */
    public String getDriverName() {
        return getName();
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:47:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
