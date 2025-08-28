import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the type of an employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents a vehicle with a registration number.
 */
abstract class Vehicle {
    private String registrationNumber;

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The registration number to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

/**
 * Represents an owned vehicle.
 */
class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle.
 */
class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents an employee who can be part-time or full-time.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriver;

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name of the employee to set.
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
     * @param type The type of the employee to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the current driver of the vehicle.
     * @return The current driver of the vehicle.
     */
    public Vehicle getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the current driver of the vehicle.
     * @param currentDriver The current driver of the vehicle to set.
     */
    public void setCurrentDriver(Vehicle currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents a company with employees and vehicles.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Gets the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The name of the company to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Initializes the list of employees.
     */
    public void initEmployees() {
        this.employees = new ArrayList<>();
    }

    /**
     * Initializes the list of vehicles.
     */
    public void initVehicles() {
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
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in a company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME && employee.getCurrentDriver() != null) {
                registrationNumbers.add(employee.getCurrentDriver().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in a company.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in a company.
     * @return A list of names of employees driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getCurrentDriver() != null) {
                names.add(vehicle.getCurrentDriver().getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:199: 错误: 找不到符号
            if (vehicle.getCurrentDriver() != null) {
                       ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:200: 错误: 找不到符号
                names.add(vehicle.getCurrentDriver().getName());
                                 ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
2 个错误
=== END COMPILE LOG ===*/
