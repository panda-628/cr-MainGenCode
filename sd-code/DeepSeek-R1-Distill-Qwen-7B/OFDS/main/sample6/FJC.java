package ofds;

import java.util.*;

 class Company {
    private String name;
    private Set<Employee> employees;
    private Set<Vehicle> vehicles;

public Company() {
        this.employees = new HashSet<>();
        this.vehicles = new HashSet<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new HashSet<>();
        this.vehicles = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public Set<Vehicles> getVehiclesDrivenByPartTime() {
        // Find all vehicles driven by part-time employees in the company
        return Stream.of(employees)
                .filter(e -> e.getType() == Employee.TYPE_PART_TIME)
                .flatMap(e -> Stream.of(e.getVehicles()))
                .collect(Collectors.toSet());
    }

    public int countFullTimeEmployees() {
        // Count the number of full-time employees in the company
        return (int) employees.stream()
                .filter(e -> e.getType() == Employee.TYPE_FULL_TIME)
                .count();
    }

    public int countRentedVehicles() {
        // Count the number of rented vehicles in the company
        return (int) vehicles.stream()
                .filter(v -> v.getType() == Vehicle.TYPE_RENTED)
                .count();
    }

    public Set<Employee> getActiveDrivers() {
        // Find all employees who are currently driving a vehicle in the company
        return Stream.of(employees)
                .filter(e -> !e.getVehicles().isEmpty())
                .collect(Collectors.toSet());
    }
}

 class Employee {
    private String name;
    private EmployeeType type;

public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public Set<Vehicles> getVehicles() {
        return vehicles;
    }
}

 class Vehicle {
    private String registrationNumber;
    private VehicleType type;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public void addCompany(Company company) {
        companies.add(company);
    }

    public void removeCompany(Company company) {
        companies.remove(company);
    }

    public Set<Company> getAssociatedCompanies() {
        return companies;
    }
}

 enum EmployeeType {
    FULL_TIME, PART_TIME;

    private EmployeeType(String type) {
        this.type = type;
    }

    private static EmployeeType FULL_TIME() {
        return EmployeeType.valueOf("FULL-TIME");
    }

    private static EmployeeType PART_TIME() {
        return EmployeeType.valueOf("PART-TIME");
    }

    public String getType() {
        return type;
    }

    public static EmployeeType OF(TIME time) {
        return time == "FULL-TIME" ? FULL_TIME() : PART_TIME();
    }
}

 enum VehicleType {
    OWED, RENTED;

    private VehicleType(String type) {
        this.type = type;
    }

    private static VehicleType OWED() {
        return VehicleType.valueOf("OWNED");
    }

    private static VehicleType RENTED() {
        return VehicleType.valueOf("RENTED");
    }

    public String getType() {
        return type;
    }

    public static VehicleType OF(TYPE type) {
        return type == "OWNED" ? OWED() : RENTED();
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:13:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:44: 错误: 找不到符号
    public Set<Vehicles> getVehiclesDrivenByPartTime() {
               ^
  符号:   类 Vehicles
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:177: 错误: 找不到符号
    public static VehicleType OF(TYPE type) {
                                 ^
  符号:   类 TYPE
  位置: 类 VehicleType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:99: 错误: 找不到符号
    public Set<Vehicles> getVehicles() {
               ^
  符号:   类 Vehicles
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:153: 错误: 找不到符号
    public static EmployeeType OF(TIME time) {
                                  ^
  符号:   类 TIME
  位置: 类 EmployeeType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:46: 错误: 找不到符号
        return Stream.of(employees)
               ^
  符号:   变量 Stream
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:47: 错误: 找不到符号
                .filter(e -> e.getType() == Employee.TYPE_PART_TIME)
                                                    ^
  符号:   变量 TYPE_PART_TIME
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:48: 错误: 找不到符号
                .flatMap(e -> Stream.of(e.getVehicles()))
                              ^
  符号:   变量 Stream
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:49: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:55: 错误: 找不到符号
                .filter(e -> e.getType() == Employee.TYPE_FULL_TIME)
                                                    ^
  符号:   变量 TYPE_FULL_TIME
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:62: 错误: 找不到符号
                .filter(v -> v.getType() == Vehicle.TYPE_RENTED)
                                                   ^
  符号:   变量 TYPE_RENTED
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:68: 错误: 找不到符号
        return Stream.of(employees)
               ^
  符号:   变量 Stream
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:70: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:92: 错误: 找不到符号
        vehicles.add(vehicle);
        ^
  符号:   变量 vehicles
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:96: 错误: 找不到符号
        vehicles.remove(vehicle);
        ^
  符号:   变量 vehicles
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:100: 错误: 找不到符号
        return vehicles;
               ^
  符号:   变量 vehicles
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:122: 错误: 找不到符号
        companies.add(company);
        ^
  符号:   变量 companies
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:126: 错误: 找不到符号
        companies.remove(company);
        ^
  符号:   变量 companies
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:130: 错误: 找不到符号
        return companies;
               ^
  符号:   变量 companies
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:159: 错误: 无法将枚举 VehicleType中的构造器 VehicleType应用到给定类型;
    OWED, RENTED;
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:159: 错误: 无法将枚举 VehicleType中的构造器 VehicleType应用到给定类型;
    OWED, RENTED;
          ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:162: 错误: 找不到符号
        this.type = type;
            ^
  符号: 变量 type
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:174: 错误: 找不到符号
        return type;
               ^
  符号:   变量 type
  位置: 类 VehicleType
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:135: 错误: 无法将枚举 EmployeeType中的构造器 EmployeeType应用到给定类型;
    FULL_TIME, PART_TIME;
    ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:135: 错误: 无法将枚举 EmployeeType中的构造器 EmployeeType应用到给定类型;
    FULL_TIME, PART_TIME;
               ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:138: 错误: 找不到符号
        this.type = type;
            ^
  符号: 变量 type
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:150: 错误: 找不到符号
        return type;
               ^
  符号:   变量 type
  位置: 类 EmployeeType
26 个错误
=== END COMPILE LOG ===*/
