import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private EmployeeType type;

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
     * @return The type of the employee (FULL_TIME or PART_TIME).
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
}

/**
 * Represents a vehicle in the company.
 */
abstract class Vehicle {
    private String registrationNumber;

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Checks if the vehicle is currently driven by the given employee.
     * @param employee The employee to check.
     * @return true if the vehicle is currently driven by the employee, false otherwise.
     */
    public boolean isCurrentlyDrivenBy(Employee employee) {
        return currentDriver == employee;
    }

    private Employee currentDriver = null;

    /**
     * Sets the current driver of the vehicle.
     * @param driver The employee who is now driving the vehicle.
     */
    public void setCurrentDriver(Employee driver) {
        this.currentDriver = driver;
    }

    /**
     * Clears the current driver of the vehicle.
     */
    public void clearCurrentDriver() {
        this.currentDriver = null;
    }
}

/**
 * Represents an owned vehicle in the company.
 */
class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle in the company.
 */
class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a company with employees and vehicles.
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
     * Counts the number of full-time employees.
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return vehicles.stream()
                .filter(v -> v.isCurrentlyDrivenBy(employees.stream()
                        .filter(e -> e.getType() == EmployeeType.PART_TIME)
                        .findFirst()
                        .orElse(null)))
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees currently driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        return employees.stream()
                .filter(e -> e.isCurrentlyDrivingAVehicle())
                .map(Employee::getName)
                .collect(Collectors.toList());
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
}

/**
 * Represents the type of an employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-06-28 21:00:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample3\src\FJC.java:167: 错误: 找不到符号
                .filter(e -> e.isCurrentlyDrivingAVehicle())
                              ^
  符号:   方法 isCurrentlyDrivingAVehicle()
  位置: 类型为Employee的变量 e
1 个错误
=== END COMPILE LOG ===*/
