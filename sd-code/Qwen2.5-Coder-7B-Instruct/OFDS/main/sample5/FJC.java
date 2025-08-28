/**
 * Represents a company in the online food delivery system.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;
    private List<DeliveryVehicleAssignment> assignments;

    /**
     * Constructs a Company with a given name.
     * @param name The name of the company.
     */
public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(e -> e instanceof FullTimeEmployee).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers.
     */
    public List<String> findVehicleRegistrationNumbersDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (DeliveryVehicleAssignment assignment : assignments) {
            if (assignment.getEmployee() instanceof PartTimeEmployee) {
                registrationNumbers.add(assignment.getVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(v -> v.isRented()).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of employee names.
     */
    public List<String> findEmployeesCurrentlyDrivingVehicles() {
        List<String> names = new ArrayList<>();
        for (DeliveryVehicleAssignment assignment : assignments) {
            names.add(assignment.getEmployee().getName());
        }
        return names;
    }

    // Getters and Setters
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

    public List<DeliveryVehicleAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<DeliveryVehicleAssignment> assignments) {
        this.assignments = assignments;
    }
}

/**
 * Represents an employee in the online food delivery system.
 */
public abstract class Employee {
    private String name;

    /**
     * Constructs an Employee with a given name.
     * @param name The name of the employee.
     */
public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a full-time employee in the online food delivery system.
 */
 class FullTimeEmployee extends Employee {
    // Full-time employee specific properties and methods
public FullTimeEmployee() {
    }
}

/**
 * Represents a part-time employee in the online food delivery system.
 */
 class PartTimeEmployee extends Employee {
    // Part-time employee specific properties and methods
public PartTimeEmployee() {
    }
}

/**
 * Represents a vehicle in the online food delivery system.
 */
public abstract class Vehicle {
    private String registrationNumber;

    /**
     * Constructs a Vehicle with a given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Checks if the vehicle is rented.
     * @return True if the vehicle is rented, false otherwise.
     */
    public abstract boolean isRented();

    /**
     * Checks if the vehicle is owned.
     * @return True if the vehicle is owned, false otherwise.
     */
    public abstract boolean isOwned();
}

/**
 * Represents an owned vehicle in the online food delivery system.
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

    @Override
    public boolean isRented() {
        return false;
    }

    @Override
    public boolean isOwned() {
        return true;
    }
}

/**
 * Represents a rented vehicle in the online food delivery system.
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

    @Override
    public boolean isRented() {
        return true;
    }

    @Override
    public boolean isOwned() {
        return false;
    }
}

/**
 * Represents a vehicle assignment in the online food delivery system.
 */
 class DeliveryVehicleAssignment {
    private Vehicle vehicle;
    private Employee employee;

    /**
     * Constructs a DeliveryVehicleAssignment with a given vehicle and employee.
     * @param vehicle The vehicle assigned to the employee.
     * @param employee The employee assigned to the vehicle.
     */
public DeliveryVehicleAssignment() {
    }
    public DeliveryVehicleAssignment(Vehicle vehicle, Employee employee) {
        this.vehicle = vehicle;
        this.employee = employee;
    }

    // Getters and Setters
    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:33:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:100: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:138: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:6: 错误: 找不到符号
    private List<Employee> employees;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:7: 错误: 找不到符号
    private List<Vehicle> vehicles;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:8: 错误: 找不到符号
    private List<DeliveryVehicleAssignment> assignments;
            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:33: 错误: 找不到符号
public Employee() {
    }
    public List<String> findVehicleRegistrationNumbersDrivenByPartTimeEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:55: 错误: 找不到符号
    public List<String> findEmployeesCurrentlyDrivingVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:72: 错误: 找不到符号
    public List<Employee> getEmployees() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:76: 错误: 找不到符号
    public void setEmployees(List<Employee> employees) {
                             ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:80: 错误: 找不到符号
    public List<Vehicle> getVehicles() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:84: 错误: 找不到符号
    public void setVehicles(List<Vehicle> vehicles) {
                            ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:88: 错误: 找不到符号
    public List<DeliveryVehicleAssignment> getAssignments() {
           ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:92: 错误: 找不到符号
    public void setAssignments(List<DeliveryVehicleAssignment> assignments) {
                               ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:16: 错误: 找不到符号
        this.employees = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:17: 错误: 找不到符号
        this.vehicles = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:18: 错误: 找不到符号
        this.assignments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:34: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:34: 错误: 找不到符号
        List<String> registrationNumbers = new ArrayList<>();
                                               ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:56: 错误: 找不到符号
        List<String> names = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:56: 错误: 找不到符号
        List<String> names = new ArrayList<>();
                                 ^
  符号:   类 ArrayList
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:124: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
 class FullTimeEmployee extends Employee {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample5\src\FJC.java:131: 错误: 无法将类 Employee中的构造器 Employee应用到给定类型;
 class PartTimeEmployee extends Employee {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
22 个错误
=== END COMPILE LOG ===*/
== END COMPILE LOG ===*/
public FullTimeEmployee() {
}
public PartTimeEmployee() {
}
