// Company.java
/**
 * Represents a company that uses an Online Food Delivery System.
 * @author Qwen
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Creates a new Company with the specified name.
     * @param name The name of the company.
     */
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Returns the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The new name of the company.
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
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getCurrentDriver() != null)
                .map(e -> e.getCurrentDriver().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        return employees.stream()
                .filter(e -> e.getCurrentDriver() != null)
                .map(e -> e.getName())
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
        if (employee.getCurrentDriver() != null) {
            employee.setCurrentDriver(null);
        }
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

// Employee.java
/**
 * Represents an employee who works for a company.
 * @author Qwen
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriver;

    /**
     * Creates a new Employee with the specified name and type.
     * @param name The name of the employee.
     * @param type The type of the employee (FULL_TIME or PART_TIME).
     */
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Returns the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The new name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee.
     * @param type The new type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Returns the vehicle currently driven by the employee.
     * @return The vehicle currently driven by the employee or null if no vehicle is driven.
     */
    public Vehicle getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the vehicle currently driven by the employee.
     * @param currentDriver The vehicle to set as the current driver.
     */
    public void setCurrentDriver(Vehicle currentDriver) {
        this.currentDriver = currentDriver;
    }
}

// EmployeeType.java
/**
 * Enum representing the type of an employee.
 * @author Qwen
 */
 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

// Vehicle.java
/**
 * Abstract class representing a vehicle.
 * @author Qwen
 */
public abstract class Vehicle {
    private String registrationNumber;

    /**
     * Creates a new Vehicle with the specified registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Returns the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The new registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

// OwnedVehicle.java
/**
 * Class representing an owned vehicle.
 * @author Qwen
 */
 class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

// RentedVehicle.java
/**
 * Class representing a rented vehicle.
 * @author Qwen
 */
 class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-28 21:00:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:195: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:8: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:9: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:49: 错误: 找不到符号
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:68: 错误: 找不到符号
    public List<String> getCurrentDriversNames() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:17: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:18: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:53: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:72: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:228: 错误: 无法将类 Vehicle中的构造器 Vehicle应用到给定类型;
 class OwnedVehicle extends Vehicle {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:237: 错误: 无法将类 Vehicle中的构造器 Vehicle应用到给定类型;
 class RentedVehicle extends Vehicle {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
11 个错误
=== END COMPILE LOG ===*/
