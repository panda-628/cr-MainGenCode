import java.util.ArrayList;
import java.util.List;

/**
 * Online Food Delivery System (OFDS) is used by many companies for delivering food at the doorstep.
 * Each company has a name. In addition, companies hire employees for food delivery.
 * The type of an employee can be a part-time employee or a full-time employee.
 * Each employee has a name.
 * The system also allows the company to manage multiple vehicles.
 * Each vehicle has a registration number.
 * Also, the type of a vehicle can be an owned vehicle or a rented vehicle.
 * An employee may be assigned to a vehicle as a driver for food delivery.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Count the number of full-time employees in a company.
     * @return The number of full-time employees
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
     * Find the registration numbers of all vehicles driven by part-time employees in a company.
     * @return A list of registration numbers of vehicles driven by part-time employees
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getCurrentDriver() != null && vehicle.getCurrentDriver().getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in a company.
     * @return The number of rented vehicles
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
     * Find the names of all employees who are currently driving a vehicle in a company.
     * @return A list of names of employees currently driving a vehicle
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getCurrentDriver() != null) {
                driverNames.add(vehicle.getCurrentDriver().getName());
            }
        }
        return driverNames;
    }

    // Getter and setter methods
}

/**
 * Employee class representing an employee for food delivery.
 */
class Employee {
    private String name;
    private EmployeeType type;

    // Getter and setter methods

}

enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Abstract class representing a vehicle for food delivery.
 */
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    // Getter and setter methods

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Class representing an owned vehicle for food delivery.
 */
class OwnedVehicle extends Vehicle {
    // Additional attributes and methods can be added here if necessary
}

/**
 * Class representing a rented vehicle for food delivery.
 */
class RentedVehicle extends Vehicle {
    // Additional attributes and methods can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-29 03:22:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:26: 错误: 找不到符号
            if (employee.getType() == EmployeeType.FULL_TIME) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:40: 错误: 找不到符号
            if (vehicle.getCurrentDriver() != null && vehicle.getCurrentDriver().getType() == EmployeeType.PART_TIME) {
                                                                                ^
  符号:   方法 getType()
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:41: 错误: 找不到符号
                registrationNumbers.add(vehicle.getRegistrationNumber());
                                               ^
  符号:   方法 getRegistrationNumber()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:69: 错误: 找不到符号
                driverNames.add(vehicle.getCurrentDriver().getName());
                                                          ^
  符号:   方法 getName()
  位置: 类 Employee
4 个错误
=== END COMPILE LOG ===*/
