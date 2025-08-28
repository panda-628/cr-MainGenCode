/**
 * Represents an employee of a company.
 */
public abstract class Employee {
    private String name;
    private Vehicle vehicle;

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
public Employee() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the vehicle the employee is driving.
     * @return The vehicle the employee is driving.
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Sets the vehicle the employee is driving.
     * @param vehicle The vehicle the employee is driving.
     */
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Checks if the employee is full-time.
     * @return True if the employee is full-time, false otherwise.
     */
    public abstract boolean isFullTime();
}

/**
 * Represents a part-time employee.
 */
 class PartTimeEmployee extends Employee {
    @Override
public PartTimeEmployee() {
    }
    public boolean isFullTime() {
        return false;
    }
}

/**
 * Represents a full-time employee.
 */
 class FullTimeEmployee extends Employee {
    @Override
public FullTimeEmployee() {
    }
    public boolean isFullTime() {
        return true;
    }
}

/**
 * Represents a vehicle used by a company.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee driver;

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
public Vehicle() {
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Gets the employee driving the vehicle.
     * @return The employee driving the vehicle.
     */
    public Employee getDriver() {
        return driver;
    }

    /**
     * Sets the employee driving the vehicle.
     * @param driver The employee driving the vehicle.
     */
    public void setDriver(Employee driver) {
        this.driver = driver;
    }

    /**
     * Checks if the vehicle is rented.
     * @return True if the vehicle is rented, false otherwise.
     */
    public abstract boolean isRented();
}

/**
 * Represents an owned vehicle.
 */
 class OwnedVehicle extends Vehicle {
    @Override
public OwnedVehicle() {
    }
    public boolean isRented() {
        return false;
    }
}

/**
 * Represents a rented vehicle.
 */
 class RentedVehicle extends Vehicle {
    @Override
public RentedVehicle() {
    }
    public boolean isRented() {
        return true;
    }
}

/**
 * Represents a company with employees and vehicles.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Gets the name of the company.
     * @return The name of the company.
     */
public Company() {
    }
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The name of the company.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the list of employees.
     * @return The list of employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets the list of employees.
     * @param employees The list of employees.
     */
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Gets the list of vehicles.
     * @return The list of vehicles.
     */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Sets the list of vehicles.
     * @param vehicles The list of vehicles.
     */
    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(Employee::isFullTime).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers.
     */
    public List<String> findVehicleRegistrationsForPartTimeEmployees() {
        return employees.stream()
                .filter(e -> e instanceof PartTimeEmployee)
                .map(e -> e.getVehicle() != null ? e.getVehicle().getRegistrationNumber() : null)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(Vehicle::isRented).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of employee names.
     */
    public List<String> findEmployeesDrivingVehicles() {
        return vehicles.stream()
                .map(Vehicle::getDriver)
                .filter(Objects::nonNull)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:4: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:70: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:138: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:139: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:161: 错误: 找不到符号
public Employee() {
    }
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:169: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:177: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:185: 错误: 找不到符号
    public void setVehicles(List<Vehicle> vehicles) {
                            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:201: 错误: 找不到符号
    public List<String> findVehicleRegistrationsForPartTimeEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:221: 错误: 找不到符号
    public List<String> findEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:205: 错误: 找不到符号
                .filter(Objects::nonNull)
                        ^
  符号:   变量 Objects
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:206: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:224: 错误: 找不到符号
                .filter(Objects::nonNull)
                        ^
  符号:   变量 Objects
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample2\src\FJC.java:226: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
14 个错误
=== END COMPILE LOG ===*/
== END COMPILE LOG ===*/
