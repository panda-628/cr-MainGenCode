/**
 * Class representing a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    // Getter and Setter methods for name, employees, and vehicles

    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees in the company.
     */
public Company() {
    }
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType().equals(EmployeeType.FULL_TIME)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType().equals(EmployeeType.PART_TIME)) {
                for (Vehicle vehicle : vehicles) {
                    if (vehicle.getDriver().equals(employee)) {
                        registrationNumbers.add(vehicle.getRegistrationNumber());
                    }
                }
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The number of rented vehicles in the company.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getType().equals(VehicleType.RENTED)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees who are currently driving a vehicle.
     */
    public List<String> getNamesOfEmployeesDrivingVehicle() {
        List<String> employeeNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getDriver() != null) {
                employeeNames.add(vehicle.getDriver().getName());
            }
        }
        return employeeNames;
    }
}

/**
 * Class representing an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;

    // Getter and Setter methods for name and type
public Employee() {
    }
}

/**
 * Enum representing the type of an employee.
 */
 enum EmployeeType {
    FULL_TIME, PART_TIME
}

/**
 * Class representing a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    // Getter and Setter methods for registrationNumber, type, and driver
public Vehicle() {
    }
}

/**
 * Enum representing the type of a vehicle.
 */
 enum VehicleType {
    OWNED, RENTED
}
/*=== COMPILE LOG ===
2025-06-29 14:26:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:29: 错误: 找不到符号
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:61: 错误: 找不到符号
    public List<String> getNamesOfEmployeesDrivingVehicle() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:18: 错误: 找不到符号
            if (employee.getType().equals(EmployeeType.FULL_TIME)) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType().equals(EmployeeType.PART_TIME)) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:34: 错误: 找不到符号
                    if (vehicle.getDriver().equals(employee)) {
                               ^
  符号:   方法 getDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:35: 错误: 找不到符号
                        registrationNumbers.add(vehicle.getRegistrationNumber());
                                                       ^
  符号:   方法 getRegistrationNumber()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:50: 错误: 找不到符号
            if (vehicle.getType().equals(VehicleType.RENTED)) {
                       ^
  符号:   方法 getType()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:62: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:62: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:64: 错误: 找不到符号
            if (vehicle.getDriver() != null) {
                       ^
  符号:   方法 getDriver()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample4\src\FJC.java:65: 错误: 找不到符号
                employeeNames.add(vehicle.getDriver().getName());
                                         ^
  符号:   方法 getDriver()
  位置: 类型为Vehicle的变量 vehicle
15 个错误
=== END COMPILE LOG ===*/
