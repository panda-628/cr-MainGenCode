/**
 * Represents the type of an employee.
 */
 enum EmployeeType {
    FULL_TIME, PART_TIME
}

/**
 * Represents the type of a vehicle.
 */
 enum VehicleType {
    OWNED, RENTED
}

/**
 * Represents a vehicle.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    /**
     * Constructs a new vehicle with the given registration number and type.
     * @param registrationNumber The registration number of the vehicle.
     * @param type The type of the vehicle.
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    /**
     * Sets the type of the vehicle.
     * @param type The type of the vehicle.
     */
    public void setVehicleType(VehicleType type) {
        this.type = type;
    }

    /**
     * Returns the type of the vehicle.
     * @return The type of the vehicle.
     */
    public VehicleType getVehicleType() {
        return type;
    }

    /**
     * Sets the driver of the vehicle.
     * @param driver The driver of the vehicle.
     */
    public void setDriver(Employee driver) {
        this.driver = driver;
    }

    /**
     * Returns the driver of the vehicle.
     * @return The driver of the vehicle.
     */
    public Employee getDriver() {
        return driver;
    }
}

/**
 * Represents an employee.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

    /**
     * Constructs a new employee with the given name and type.
     * @param name The name of the employee.
     * @param type The type of the employee.
     */
public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Sets the type of the employee.
     * @param type The type of the employee.
     */
    public void setEmployeeType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Returns the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getEmployeeType() {
        return type;
    }

    /**
     * Assigns a vehicle to the employee as a driver.
     * @param vehicle The vehicle to be assigned.
     */
    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        vehicle.setDriver(this);
    }

    /**
     * Removes the assigned vehicle from the employee.
     */
    public void removeVehicle() {
        if (vehicle != null) {
            vehicle.setDriver(null);
            this.vehicle = null;
        }
    }
}

/**
 * Represents a company.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a new company with the given name.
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
     * Counts the number of full-time employees.
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeesCount() {
        return (int) employees.stream().filter(e -> e.getEmployeeType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeVehicleRegistrations() {
        return employees.stream()
                .filter(e -> e.getEmployeeType() == EmployeeType.PART_TIME && e.getVehicle() != null)
                .map(e -> e.getVehicle().getRegistrationNumber())
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles.
     * @return The number of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v.getVehicleType() == VehicleType.RENTED).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees driving a vehicle.
     */
    public List<String> getDrivingEmployeeNames() {
        return employees.stream()
                .filter(e -> e.getVehicle() != null)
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
/*=== COMPILE LOG ===
2025-06-29 22:32:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:125: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:126: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:150: 错误: 找不到符号
    public List<String> getPartTimeVehicleRegistrations() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:169: 错误: 找不到符号
    public List<String> getDrivingEmployeeNames() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:134: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:135: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:154: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:172: 错误: 方法引用无效
                .map(Employee::getName)
                     ^
  找不到符号
    符号:   方法 getName()
    位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:173: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
9 个错误
=== END COMPILE LOG ===*/
