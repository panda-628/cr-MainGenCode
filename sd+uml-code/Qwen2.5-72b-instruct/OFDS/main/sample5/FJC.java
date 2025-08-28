import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Gets the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The name of the company.
     */
    public void setName(String name) {
        this.name = name;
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
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Returns an empty list if no part-time employee is driving.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(v -> v instanceof RentedVehicle)
                .count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of employee names. Returns an empty list if no employee is driving.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                driverNames.add(driver.getName());
            }
        }
        return driverNames;
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee.
     * @param type The type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the vehicle assigned to the employee.
     * @return The assigned vehicle.
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Assigns a vehicle to the employee as the driver.
     * @param vehicle The vehicle to assign.
     */
    public void assignVehicle(Vehicle vehicle) {
        if (this.vehicle != null) {
            this.vehicle.removeDriver();
        }
        this.vehicle = vehicle;
        if (vehicle != null) {
            vehicle.assignDriver(this);
        }
    }

    /**
     * Removes the vehicle assignment from the employee.
     */
    public void removeVehicle() {
        if (vehicle != null) {
            vehicle.removeDriver();
            vehicle = null;
        }
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The registration number.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Gets the current driver of the vehicle.
     * @return The current driver.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Assigns a driver to the vehicle.
     * @param driver The driver to assign.
     */
    public void assignDriver(Employee driver) {
        if (currentDriver != null) {
            currentDriver.removeVehicle();
        }
        currentDriver = driver;
        driver.assignVehicle(this);
    }

    /**
     * Removes the current driver from the vehicle.
     */
    public void removeDriver() {
        if (currentDriver != null) {
            currentDriver.removeVehicle();
            currentDriver = null;
        }
    }
}

/**
 * Represents an owned vehicle in the Online Food Delivery System.
 */
 class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle in the Online Food Delivery System.
 */
 class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Enum representing the type of an employee.
 */
 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-07-02 15:27:35
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OFDS_sample10\src\FJC.java:187: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
1 个错误
=== END COMPILE LOG ===*/
