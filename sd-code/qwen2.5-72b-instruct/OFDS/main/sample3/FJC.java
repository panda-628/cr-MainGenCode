import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a new Company with the given name.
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

    /**
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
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
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof PartTimeEmployee && employee.getAssignedVehicle() != null) {
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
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
     * @return A list of names of employees who are driving a vehicle.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> employeeNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getDriver() != null) {
                employeeNames.add(vehicle.getDriver().getName());
            }
        }
        return employeeNames;
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
public abstract class Employee {
    private String name;
    private Vehicle assignedVehicle;

    /**
     * Constructs a new Employee with the given name.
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

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    /**
     * Assigns a vehicle to the employee and updates the vehicle's driver.
     * @param vehicle The vehicle to assign.
     */
    public void assignVehicle(Vehicle vehicle) {
        if (this.assignedVehicle != null) {
            this.assignedVehicle.setDriver(null); // Remove previous assignment
        }
        this.assignedVehicle = vehicle;
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

/**
 * Represents a full-time employee.
 */
 class FullTimeEmployee extends Employee {
public FullTimeEmployee() {
    }
    public FullTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a part-time employee.
 */
 class PartTimeEmployee extends Employee {
public PartTimeEmployee() {
    }
    public PartTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee driver;

    /**
     * Constructs a new Vehicle with the given registration number.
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

    public Employee getDriver() {
        return driver;
    }

    /**
     * Sets the driver of the vehicle and updates the employee's assigned vehicle.
     * @param driver The employee to assign as the driver.
     */
    public void setDriver(Employee driver) {
        if (this.driver != null) {
            this.driver.assignVehicle(null); // Remove previous assignment
        }
        this.driver = driver;
        if (driver != null) {
            driver.assignVehicle(this);
        }
    }
}

/**
 * Represents an owned vehicle.
 */
 class OwnedVehicle extends Vehicle {
public OwnedVehicle() {
    }
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle.
 */
 class RentedVehicle extends Vehicle {
public RentedVehicle() {
    }
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:17:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OFDS_sample3\src\FJC.java:123: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OFDS_sample3\src\FJC.java:184: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Vehicle() {
}
