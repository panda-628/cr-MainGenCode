/**
 * Class representing a Company.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Get the name of the company.
     * @return The name of the company.
     */
public Company() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the company.
     * @param name The name of the company.
     */
    public void setName(String name) {
        this.name = name;
    }

    // Other getter and setter methods for employees and vehicles

    /**
     * Count the number of full-time employees in the company.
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
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getDriver() != null && vehicle.getDriver().getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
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
            if (vehicle.getVehicleType() == VehicleType.RENTED) {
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
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getDriver() != null) {
                drivingEmployees.add(vehicle.getDriver().getName());
            }
        }
        return drivingEmployees;
    }
}

/**
 * Enum representing the type of an employee.
 */
enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

/**
 * Class representing an Employee.
 */
 class Employee {
    private String name;
    private EmployeeType type;

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
public Employee() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the type of the employee.
     * @param type The type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }
}

/**
 * Enum representing the type of a vehicle.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Class representing a Vehicle.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType vehicleType;
    private Employee driver;

    /**
     * Get the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
public Vehicle() {
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Set the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Get the type of the vehicle.
     * @return The type of the vehicle.
     */
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    /**
     * Set the type of the vehicle.
     * @param vehicleType The type of the vehicle.
     */
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    /**
     * Get the driver of the vehicle.
     * @return The driver of the vehicle.
     */
    public Employee getDriver() {
        return driver;
    }

    /**
     * Set the driver of the vehicle.
     * @param driver The driver of the vehicle.
     */
    public void setDriver(Employee driver) {
        this.driver = driver;
    }
}
/*=== COMPILE LOG ===
2025-06-29 14:26:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:45: 错误: 找不到符号
    public List<String> getRegistrationNumbersOfPartTimeEmployeeVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:73: 错误: 找不到符号
    public List<String> getEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:46: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:46: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:74: 错误: 找不到符号
        List<String> drivingEmployees = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\OFDS_sample3\src\FJC.java:74: 错误: 找不到符号
        List<String> drivingEmployees = new ArrayList<>();
                                            ^
  符号:   类 ArrayList
  位置: 类 Company
10 个错误
=== END COMPILE LOG ===*/
