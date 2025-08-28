/**
 * Represents a company in the Online Food Delivery System (OFDS).
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    // Getter and setter methods for name, employees, and vehicles

    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
public Company() {
    }
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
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
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getType() == VehicleType.RENTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees currently driving a vehicle.
     */
    public List<String> getEmployeesDrivingVehicles() {
        List<String> drivingEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAssignedVehicle() != null) {
                drivingEmployees.add(employee.getName());
            }
        }
        return drivingEmployees;
    }
}

/**
 * Represents an employee in the Online Food Delivery System (OFDS).
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle assignedVehicle;

    // Getter and setter methods for name, type, and assignedVehicle

    // Other methods as needed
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
 * Represents a vehicle in the Online Food Delivery System (OFDS).
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;

    // Getter and setter methods for registrationNumber and type

    // Other methods as needed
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
2025-06-29 14:26:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:29: 错误: 找不到符号
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:57: 错误: 找不到符号
    public List<String> getEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:18: 错误: 找不到符号
            if (employee.getType() == EmployeeType.FULL_TIME) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                                                                        ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:33: 错误: 找不到符号
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
                                                ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:46: 错误: 找不到符号
            if (vehicle.getType() == VehicleType.RENTED) {
                       ^
  符号:   方法 getType()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:58: 错误: 找不到符号
        List<String> drivingEmployees = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:58: 错误: 找不到符号
        List<String> drivingEmployees = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:60: 错误: 找不到符号
            if (employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample1\src\FJC.java:61: 错误: 找不到符号
                drivingEmployees.add(employee.getName());
                                             ^
  符号:   方法 getName()
  位置: 类型为Employee的变量 employee
15 个错误
=== END COMPILE LOG ===*/
