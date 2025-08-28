import java.util.ArrayList;
import java.util.List;

/**
 * Online Food Delivery System (OFDS) is used by many companies for delivering food at the doorstep.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Count the number of full-time employees in a company.
     *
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
     *
     * @return A list of registration numbers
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
     *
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
     *
     * @return A list of employee names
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

enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

class Employee {
    private String name;
    private EmployeeType type;

    // Getter and setter methods
}

abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    // Getter and setter methods
}

class OwnedVehicle extends Vehicle {
    // Additional attributes and methods can be added here if necessary
}

class RentedVehicle extends Vehicle {
    // Additional attributes and methods can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-29 03:22:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:20: 错误: 找不到符号
            if (employee.getType() == EmployeeType.FULL_TIME) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:35: 错误: 找不到符号
            if (vehicle.getCurrentDriver() != null && vehicle.getCurrentDriver().getType() == EmployeeType.PART_TIME) {
                       ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:35: 错误: 找不到符号
            if (vehicle.getCurrentDriver() != null && vehicle.getCurrentDriver().getType() == EmployeeType.PART_TIME) {
                                                             ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:36: 错误: 找不到符号
                registrationNumbers.add(vehicle.getRegistrationNumber());
                                               ^
  符号:   方法 getRegistrationNumber()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:65: 错误: 找不到符号
            if (vehicle.getCurrentDriver() != null) {
                       ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\OFDS_sample6\src\FJC.java:66: 错误: 找不到符号
                driverNames.add(vehicle.getCurrentDriver().getName());
                                       ^
  符号:   方法 getCurrentDriver()
  位置: 类型为Vehicle的变量 vehicle
6 个错误
=== END COMPILE LOG ===*/
