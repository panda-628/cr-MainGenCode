/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    // Getter and setter methods for all private properties

    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees in the company.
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
     * @return The number of rented vehicles in the company.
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
        List<String> employeeNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAssignedVehicle() != null) {
                employeeNames.add(employee.getName());
            }
        }
        return employeeNames;
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle assignedVehicle;

    // Getter and setter methods for all private properties

    // Additional helper method to assign a vehicle to an employee
public Employee() {
    }
    public void assignVehicle(Vehicle vehicle) {
        this.assignedVehicle = vehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    // Getter and setter methods for all private properties

    // Additional helper method to assign a driver to a vehicle
public Vehicle() {
    }
    public void assignDriver(Employee driver) {
        this.driver = driver;
    }
}

/**
 * Enum representing the type of an employee (full-time or part-time).
 */
 enum EmployeeType {
    FULL_TIME, PART_TIME
}

/**
 * Enum representing the type of a vehicle (owned or rented).
 */
 enum VehicleType {
    OWNED, RENTED
}
/*=== COMPILE LOG ===
2025-06-29 14:26:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:29: 错误: 找不到符号
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:57: 错误: 找不到符号
    public List<String> getEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:18: 错误: 找不到符号
            if (employee.getType() == EmployeeType.FULL_TIME) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                                                                        ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:33: 错误: 找不到符号
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
                                                ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:46: 错误: 找不到符号
            if (vehicle.getType() == VehicleType.RENTED) {
                       ^
  符号:   方法 getType()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:58: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:58: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:60: 错误: 找不到符号
            if (employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample8\src\FJC.java:61: 错误: 找不到符号
                employeeNames.add(employee.getName());
                                          ^
  符号:   方法 getName()
  位置: 类型为Employee的变量 employee
15 个错误
=== END COMPILE LOG ===*/
