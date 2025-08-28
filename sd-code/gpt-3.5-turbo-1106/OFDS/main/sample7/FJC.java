/**
 * Class representing a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    // Getter and setter methods for name, employees, and vehicles

    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees in the company.
     */
public Company() {
    }
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType().equals("full-time")) {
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
            if (employee.getType().equals("part-time") && employee.getAssignedVehicle() != null) {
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
            if (vehicle.getType().equals("rented")) {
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
 * Class representing an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private String type;
    private Vehicle assignedVehicle;

    // Getter and setter methods for name, type, and assignedVehicle

    // Additional method to assign a vehicle to the employee
public Employee() {
    }
    public void assignVehicle(Vehicle vehicle) {
        this.assignedVehicle = vehicle;
    }
}

/**
 * Class representing a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private String type;
    private Employee driver;

    // Getter and setter methods for registrationNumber, type, and driver
public Vehicle() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:29: 错误: 找不到符号
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:57: 错误: 找不到符号
    public List<String> getEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:18: 错误: 找不到符号
            if (employee.getType().equals("full-time")) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:30: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType().equals("part-time") && employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getType()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:32: 错误: 找不到符号
            if (employee.getType().equals("part-time") && employee.getAssignedVehicle() != null) {
                                                                  ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:33: 错误: 找不到符号
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
                                                ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:46: 错误: 找不到符号
            if (vehicle.getType().equals("rented")) {
                       ^
  符号:   方法 getType()
  位置: 类型为Vehicle的变量 vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:58: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:58: 错误: 找不到符号
        List<String> employeeNames = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:60: 错误: 找不到符号
            if (employee.getAssignedVehicle() != null) {
                        ^
  符号:   方法 getAssignedVehicle()
  位置: 类型为Employee的变量 employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample7\src\FJC.java:61: 错误: 找不到符号
                employeeNames.add(employee.getName());
                                          ^
  符号:   方法 getName()
  位置: 类型为Employee的变量 employee
15 个错误
=== END COMPILE LOG ===*/
