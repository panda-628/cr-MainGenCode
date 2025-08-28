import java.util.*;

/**
 * Represents a Company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Getter for the company's name.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the company's name.
     * @param name The name of the company to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Counts the number of full-time employees in the company.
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
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME && employee.getCurrentDriver() != null) {
                registrationNumbers.add(employee.getCurrentDriver().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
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
        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentDriver() != null) {
                names.add(employee.getName());
            }
        }
        return names;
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
}

/**
 * Represents an Employee in the Online Food Delivery System.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriver;

    /**
     * Getter for the employee's name.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the employee's name.
     * @param name The name of the employee to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the employee's type.
     * @return The type of the employee (part-time or full-time).
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Setter for the employee's type.
     * @param type The type of the employee to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Getter for the vehicle currently driven by the employee.
     * @return The vehicle currently driven by the employee.
     */
    public Vehicle getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Setter for the vehicle currently driven by the employee.
     * @param currentDriver The vehicle to set as the current driver.
     */
    public void setCurrentDriver(Vehicle currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents a Vehicle in the Online Food Delivery System.
 */
abstract class Vehicle {
    private String registrationNumber;

    /**
     * Getter for the vehicle's registration number.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Setter for the vehicle's registration number.
     * @param registrationNumber The registration number of the vehicle to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Setter for the vehicle's current driver.
     * @param currentDriver The vehicle to set as the current driver.
     */
    public abstract void setCurrentDriver(Employee currentDriver);
}

/**
 * Represents an Owned Vehicle in the Online Food Delivery System.
 */
class OwnedVehicle extends Vehicle {
    @Override
    public void setCurrentDriver(Employee currentDriver) {
        // Implementation for setting the current driver of an owned vehicle
    }
}

/**
 * Represents a Rented Vehicle in the Online Food Delivery System.
 */
class RentedVehicle extends Vehicle {
    @Override
    public void setCurrentDriver(Employee currentDriver) {
        // Implementation for setting the current driver of a rented vehicle
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:93: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:116: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:124: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:32: 错误: 找不到符号
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
                                                                   ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:42: 错误: 找不到符号
            if (employee.getType() == EmployeeType.PART_TIME && employee.getCurrentDriver() != null) {
                                      ^
  符号:   变量 EmployeeType
  位置: 类 Company
5 个错误
=== END COMPILE LOG ===*/
