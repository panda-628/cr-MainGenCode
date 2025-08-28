/**
 * Represents an Employee in the OFDS system.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriver;

    /**
     * Initializes a new instance of Employee with the specified name and type.
     * @param name The name of the employee.
     * @param type The type of the employee (PART_TIME or FULL_TIME).
     */
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Gets the name of the employee.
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
     * Gets the type of the employee.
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
     * Gets the current vehicle being driven by this employee.
     * @return The current vehicle being driven by this employee, or null if not driving.
     */
    public Vehicle getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the current vehicle being driven by this employee.
     * @param currentDriver The vehicle to be driven by this employee.
     */
    public void setCurrentDriver(Vehicle currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents a Vehicle in the OFDS system.
 */
public abstract class Vehicle {
    private String registrationNumber;

    /**
     * Initializes a new instance of Vehicle with the specified registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Gets the registration number of the vehicle.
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
 * Represents an OwnedVehicle in the OFDS system.
 */
 class OwnedVehicle extends Vehicle {
    /**
     * Initializes a new instance of OwnedVehicle with the specified registration number.
     * @param registrationNumber The registration number of the owned vehicle.
     */
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a RentedVehicle in the OFDS system.
 */
 class RentedVehicle extends Vehicle {
    /**
     * Initializes a new instance of RentedVehicle with the specified registration number.
     * @param registrationNumber The registration number of the rented vehicle.
     */
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a Company in the OFDS system.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Initializes a new instance of Company with the specified name.
     * @param name The name of the company.
     */
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Gets the name of the company.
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
     * Gets the count of full-time employees in the company.
     * @return The count of full-time employees in the company.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Gets the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees. Returns an empty list if no such employee exists.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getCurrentDriver() != null)
                .map(e -> e.getCurrentDriver().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Gets the count of rented vehicles in the company.
     * @return The count of rented vehicles in the company.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Gets the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees who are currently driving a vehicle. Returns an empty list if no such employee exists.
     */
    public List<String> getCurrentDriversNames() {
        return employees.stream()
                .filter(e -> e.getCurrentDriver() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to be added.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to be removed.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to be added.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company.
     * @param vehicle The vehicle to be removed.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }
}

/**
 * Enumerates the types of employees in the OFDS system.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-06-28 21:00:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:71: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:130: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:131: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:171: 错误: 找不到符号
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:190: 错误: 找不到符号
    public List<String> getCurrentDriversNames() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:139: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:140: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:175: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample8\src\FJC.java:194: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
9 个错误
=== END COMPILE LOG ===*/
