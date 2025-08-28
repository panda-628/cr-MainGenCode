 enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

 enum VehicleType {
    OWNED,
    RENTED
}

 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
        this.driver = null;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
    }
}

 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

public Employee() {
        this.vehicle = null;
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
        this.vehicle = null;
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        this.vehicles.add(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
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
     * Retrieves the registration numbers of vehicles driven by part-time employees.
     * @return A list of registration numbers. Empty if no part-time drivers.
     */
    public List<String> findVehiclesByPartTimeDrivers() {
        List<String> registrations = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrations.add(vehicle.getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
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
     * Retrieves the names of employees currently driving a vehicle.
     * @return A list of employee names. Empty if none are driving.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                names.add(employee.getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:04:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:76: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:77: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:89: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:93: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:123: 错误: 找不到符号
    public List<String> findVehiclesByPartTimeDrivers() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:152: 错误: 找不到符号
    public List<String> findEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:81: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:82: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:124: 错误: 找不到符号
        List<String> registrations = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:124: 错误: 找不到符号
        List<String> registrations = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:153: 错误: 找不到符号
        List<String> names = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\OFDS_sample7\src\FJC.java:153: 错误: 找不到符号
        List<String> names = new ArrayList<>();
                                 ^
  符号:   类 ArrayList
  位置: 类 Company
12 个错误
=== END COMPILE LOG ===*/
