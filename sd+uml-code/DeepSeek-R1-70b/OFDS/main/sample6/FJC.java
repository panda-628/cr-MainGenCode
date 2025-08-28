/**
 * Represents an employee in the Online Food Delivery System.
 * An employee can be either part-time or full-time.
 */
class Employee {
    private String name;
    private EmployeeType type;

    /**
     * Constructs an Employee with the given name and type.
     * @param name The name of the employee.
     * @param type The type of the employee.
     */
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The new name of the employee.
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
     * @param type The new type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Enumerates the possible types of employees.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Abstract base class for all vehicles in the system.
 */
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    /**
     * Constructs a Vehicle with the given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        this.currentDriver = null;
    }

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The new registration number.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Gets the current driver of the vehicle.
     * @return The current driver, or null if none.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the current driver of the vehicle.
     * @param currentDriver The new current driver.
     */
    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents an owned vehicle in the system.
 */
class OwnedVehicle extends Vehicle {
    /**
     * Constructs an OwnedVehicle with the given registration number.
     * @param registrationNumber The registration number.
     */
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle in the system.
 */
class RentedVehicle extends Vehicle {
    /**
     * Constructs a RentedVehicle with the given registration number.
     * @param registrationNumber The registration number.
     */
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 * A company manages employees and vehicles, and provides methods to compute various metrics.
 */
class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a Company with the given name.
     * @param name The name of the company.
     */
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Gets the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The new name of the company.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        this.vehicles.add(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers; empty if none.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrations = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrations.add(vehicle.getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees currently driving a vehicle.
     * @return A list of employee names; empty if none.
     */
    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                names.add(driver.getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:10:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample6\src\FJC.java:135: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\OFDS_sample6\src\FJC.java:136: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
