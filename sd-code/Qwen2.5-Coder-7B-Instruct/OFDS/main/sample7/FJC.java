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
     * Constructs a Company with a name, initial list of employees, and initial list of vehicles.
     *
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
     * Count the number of full-time employees in the company.
     *
     * @return The number of full-time employees.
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
     * Find the registration numbers of all vehicles driven by part-time employees.
     *
     * @return A list of vehicle registration numbers.
     */
    public List<String> getRentedVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof PartTimeEmployee) {
                for (Vehicle vehicle : employee.getVehicles()) {
                    if (vehicle.isRented()) {
                        registrationNumbers.add(vehicle.getRegistrationNumber());
                    }
                }
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in the company.
     *
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.isRented()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the names of all employees who are currently driving a vehicle.
     *
     * @return A list of employee names.
     */
    public List<String> getEmployeesDrivingVehicles() {
        List<String> employeeNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.isDrivingVehicle()) {
                employeeNames.add(employee.getName());
            }
        }
        return employeeNames;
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
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
public abstract class Employee {
    private String name;
    private List<Vehicle> vehicles;

    /**
     * Constructs an Employee with a name and initial list of vehicles.
     *
     * @param name The name of the employee.
     */
public Employee() {
        this.vehicles = new ArrayList<>();
    }
    public Employee(String name) {
        this.name = name;
        this.vehicles = new ArrayList<>();
    }

    /**
     * Checks if the employee is currently driving a vehicle.
     *
     * @return true if the employee is driving a vehicle, false otherwise.
     */
    public boolean isDrivingVehicle() {
        return vehicles.stream().anyMatch(Vehicle::isRented);
    }

    /**
     * Assigns a vehicle to the employee.
     *
     * @param vehicle The vehicle to assign to the employee.
     */
    public void assignVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the employee.
     *
     * @param vehicle The vehicle to remove from the employee.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}

/**
 * Represents a part-time employee in the Online Food Delivery System.
 */
 class PartTimeEmployee extends Employee {
public PartTimeEmployee() {
    }
    public PartTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a full-time employee in the Online Food Delivery System.
 */
 class FullTimeEmployee extends Employee {
public FullTimeEmployee() {
    }
    public FullTimeEmployee(String name) {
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
     * Constructs a Vehicle with a registration number and initial driver.
     *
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
     * Checks if the vehicle is rented.
     *
     * @return true if the vehicle is rented, false otherwise.
     */
    public boolean isRented() {
        return driver != null;
    }

    /**
     * Returns the driver of the vehicle.
     *
     * @return The driver of the vehicle.
     */
    public Employee getDriver() {
        return driver;
    }

    /**
     * Assigns a driver to the vehicle.
     *
     * @param driver The driver to assign to the vehicle.
     */
    public void setDriver(Employee driver) {
        this.driver = driver;
    }

    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

/**
 * Represents an owned vehicle in the Online Food Delivery System.
 */
 class OwnedVehicle extends Vehicle {
public OwnedVehicle() {
    }
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle in the Online Food Delivery System.
 */
 class RentedVehicle extends Vehicle {
public RentedVehicle() {
    }
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:116: 错误: 类 Employee 是公共的, 应在名为 Employee.java 的文件中声明
public abstract class Employee {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample7\src\FJC.java:196: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
2 个错误
=== END COMPILE LOG ===*/
public Employee() {
}
public Vehicle() {
}
