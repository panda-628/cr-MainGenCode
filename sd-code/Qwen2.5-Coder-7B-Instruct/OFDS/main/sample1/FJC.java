/**
 * Represents a company in the online food delivery system.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Creates a new company with the specified name.
     * @param name The name of the company.
     */
public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        this.employees.remove(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        this.vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        this.vehicles.remove(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(e -> e instanceof FullTimeEmployee).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of driven vehicles. Returns an empty list if no employee is driving a vehicle.
     */
    public List<String> findDrivenVehiclesByPartTimeEmployees() {
        return employees.stream()
                .filter(e -> e instanceof PartTimeEmployee)
                .flatMap(e -> e.getDrivenVehicles().stream())
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of employee names. Returns an empty list if no employee is driving a vehicle.
     */
    public List<String> findEmployeesDrivingVehicles() {
        return employees.stream()
                .flatMap(e -> e.getDrivenVehicles().stream())
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}

/**
 * Represents an employee in the company.
 */
public abstract class Employee {
    private String name;
    private List<Vehicle> drivenVehicles = new ArrayList<>();

    /**
     * Creates a new employee with the specified name.
     * @param name The name of the employee.
     */
public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    /**
     * Adds a vehicle to the employee's list of driven vehicles.
     * @param vehicle The vehicle to add.
     */
    public void addDrivenVehicle(Vehicle vehicle) {
        this.drivenVehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the employee's list of driven vehicles.
     * @param vehicle The vehicle to remove.
     */
    public void removeDrivenVehicle(Vehicle vehicle) {
        this.drivenVehicles.remove(vehicle);
    }

    /**
     * Returns the list of vehicles driven by the employee.
     * @return The list of driven vehicles.
     */
    public List<Vehicle> getDrivenVehicles() {
        return drivenVehicles;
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
}

/**
 * Represents a part-time employee in the company.
 */
 class PartTimeEmployee extends Employee {
public PartTimeEmployee() {
    }
    public PartTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a full-time employee in the company.
 */
 class FullTimeEmployee extends Employee {
public FullTimeEmployee() {
    }
    public FullTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a vehicle in the company.
 */
public abstract class Vehicle {
    private String registrationNumber;

    /**
     * Creates a new vehicle with the specified registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
public Vehicle() {
    }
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

/**
 * Represents an owned vehicle in the company.
 */
 class OwnedVehicle extends Vehicle {
public OwnedVehicle() {
    }
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle in the company.
 */
 class RentedVehicle extends Vehicle {
public RentedVehicle() {
    }
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:119: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:193: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:63: 错误: 找不到符号
public Employee() {
    }
    public List<String> findDrivenVehiclesByPartTimeEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:83: 错误: 找不到符号
    public List<String> findEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:99: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:103: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:107: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:111: 错误: 找不到符号
    public void setVehicles(List<Vehicle> vehicles) {
                            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:121: 错误: 找不到符号
    private List<Vehicle> drivenVehicles = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:151: 错误: 找不到符号
    public List<Vehicle> getDrivenVehicles() {
           ^
  符号:   类 List
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:15: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:16: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:68: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:87: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample1\src\FJC.java:121: 错误: 找不到符号
    private List<Vehicle> drivenVehicles = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Employee
17 个错误
=== END COMPILE LOG ===*/
== END COMPILE LOG ===*/
