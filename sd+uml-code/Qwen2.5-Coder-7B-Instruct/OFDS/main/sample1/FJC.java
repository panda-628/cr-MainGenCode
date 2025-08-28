import java.util.ArrayList;
import java.util.List;

/**
 * Represents an online food delivery company.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Gets the name of the company.
     *
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     *
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Counts the number of full-time employees in the company.
     *
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                              .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                              .count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     *
     * @return A list of registration numbers or an empty list if no part-time drivers.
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
     *
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                              .filter(v -> v instanceof RentedVehicle)
                              .count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     *
     * @return A list of employee names or an empty list if no drivers.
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

    /**
     * Adds an employee to the company.
     *
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Adds a vehicle to the company.
     *
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

/**
 * Represents an employee with a type (part-time or full-time).
 */
 class Employee {
    private String name;
    private EmployeeType type;

    /**
     * Gets the name of the employee.
     *
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     *
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the employee (part-time or full-time).
     *
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee (part-time or full-time).
     *
     * @param type The type to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Represents a vehicle with a registration number and a current driver.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    /**
     * Gets the registration number of the vehicle.
     *
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     *
     * @param registrationNumber The registration number to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Gets the current driver of the vehicle.
     *
     * @return The current driver of the vehicle.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the current driver of the vehicle.
     *
     * @param driver The driver to set.
     */
    public void setCurrentDriver(Employee driver) {
        if (this.currentDriver != null) {
            this.currentDriver.setCurrentDriver(null);
        }
        this.currentDriver = driver;
        if (driver != null) {
            driver.setCurrentDriver(this);
        }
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
/*=== COMPILE LOG ===
2025-06-28 21:00:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:150: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:108: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:133: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:142: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:37: 错误: 找不到符号
                              .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                                                          ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:50: 错误: 找不到符号
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                                                      ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:188: 错误: 找不到符号
            this.currentDriver.setCurrentDriver(null);
                              ^
  符号:   方法 setCurrentDriver(<空值>)
  位置: 类型为Employee的变量 currentDriver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:192: 错误: 找不到符号
            driver.setCurrentDriver(this);
                  ^
  符号:   方法 setCurrentDriver(Vehicle)
  位置: 类型为Employee的变量 driver
8 个错误
=== END COMPILE LOG ===*/
