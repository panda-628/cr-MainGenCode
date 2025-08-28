/**
 * Represents an online food delivery system company.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a Company with a given name.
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
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof FullTimeEmployee) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers, or an empty list if no part-time employees are driving.
     */
    public List<String> findPartTimeEmployeeDrivenVehicles() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof PartTimeEmployee && employee.getVehicle() != null) {
                registrationNumbers.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of employee names, or an empty list if no employees are driving.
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
    private Vehicle vehicle;

    /**
     * Constructs an Employee with a given name.
     * @param name The name of the employee.
     */
public Employee() {
        this.vehicle = null;
    }
    public Employee(String name) {
        this.name = name;
        this.vehicle = null;
    }

    /**
     * Assigns a vehicle to the employee.
     * @param vehicle The vehicle to assign.
     */
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }

    /**
     * Returns the vehicle assigned to the employee.
     * @return The vehicle assigned to the employee.
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    // Getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a full-time employee in the company.
 */
 class FullTimeEmployee extends Employee {
    /**
     * Constructs a FullTimeEmployee with a given name.
     * @param name The name of the full-time employee.
     */
public FullTimeEmployee() {
    }
    public FullTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a part-time employee in the company.
 */
 class PartTimeEmployee extends Employee {
    /**
     * Constructs a PartTimeEmployee with a given name.
     * @param name The name of the part-time employee.
     */
public PartTimeEmployee() {
    }
    public PartTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a vehicle in the company.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee driver;

    /**
     * Constructs a Vehicle with a given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        this.driver = null;
    }

    /**
     * Assigns a driver to the vehicle.
     * @param driver The driver to assign.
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

    // Getter and setter
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

/**
 * Represents an owned vehicle in the company.
 */
 class OwnedVehicle extends Vehicle {
    /**
     * Constructs an OwnedVehicle with a given registration number.
     * @param registrationNumber The registration number of the owned vehicle.
     */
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
    /**
     * Constructs a RentedVehicle with a given registration number.
     * @param registrationNumber The registration number of the rented vehicle.
     */
public RentedVehicle() {
    }
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:104: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:175: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:37: 错误: 找不到符号
public Employee() {
    }
    public List<String> findPartTimeEmployeeDrivenVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:65: 错误: 找不到符号
    public List<String> findEmployeesDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:84: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:88: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:92: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:96: 错误: 找不到符号
    public void setVehicles(List<Vehicle> vehicles) {
                            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:15: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:16: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:38: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:38: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:66: 错误: 找不到符号
        List<String> names = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample6\src\FJC.java:66: 错误: 找不到符号
        List<String> names = new ArrayList<>();
                                 ^
  符号:   类 ArrayList
  位置: 类 Company
16 个错误
=== END COMPILE LOG ===*/
== END COMPILE LOG ===*/
