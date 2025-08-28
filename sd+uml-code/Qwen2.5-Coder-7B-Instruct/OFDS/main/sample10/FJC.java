import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a Company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Creates a new Company with the given name.
     * @param name The name of the company.
     */
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Returns the name of the company.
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
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        // Clear driver vehicle reference if it was set
        if (employee.getCurrentDriverVehicle() != null) {
            employee.getCurrentDriverVehicle().setCurrentDriver(null);
        }
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        // Clear driver reference if it was set
        if (vehicle.getCurrentDriver() != null) {
            vehicle.getCurrentDriver().setCurrentDriverVehicle(null);
        }
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getCurrentDriverVehicle() != null)
                .map(Employee::getCurrentDriverVehicle)
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(v -> v instanceof RentedVehicle)
                .count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of employee names.
     */
    public List<String> getCurrentDriversNames() {
        return employees.stream()
                .filter(e -> e.getCurrentDriverVehicle() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}

/**
 * Represents an Employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriverVehicle;

    /**
     * Creates a new Employee with the given name and type.
     * @param name The name of the employee.
     * @param type The type of the employee (PART_TIME or FULL_TIME).
     */
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
        this.currentDriverVehicle = null;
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

    /**
     * Returns the type of the employee.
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
     * Returns the vehicle the employee is currently driving.
     * @return The current driver vehicle, or null if not driving.
     */
    public Vehicle getCurrentDriverVehicle() {
        return currentDriverVehicle;
    }

    /**
     * Sets the vehicle the employee is currently driving.
     * @param currentDriverVehicle The vehicle the employee is driving, or null if not driving.
     */
    public void setCurrentDriverVehicle(Vehicle currentDriverVehicle) {
        this.currentDriverVehicle = currentDriverVehicle;
        if (currentDriverVehicle != null) {
            currentDriverVehicle.setCurrentDriver(this);
        } else {
            if (this.currentDriverVehicle != null) {
                this.currentDriverVehicle.setCurrentDriver(null);
            }
        }
    }
}

/**
 * Represents a Vehicle in the Online Food Delivery System.
 */
abstract class Vehicle {
    private String registrationNumber;

    /**
     * Creates a new Vehicle with the given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        this.currentDriver = null;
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

    private Employee currentDriver;

    /**
     * Returns the employee currently driving the vehicle.
     * @return The current driver of the vehicle, or null if not driven.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the employee currently driving the vehicle.
     * @param currentDriver The employee driving the vehicle, or null if not driven.
     */
    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents an Owned Vehicle in the Online Food Delivery System.
 */
 class OwnedVehicle extends Vehicle {
    /**
     * Creates a new OwnedVehicle with the given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a Rented Vehicle in the Online Food Delivery System.
 */
 class RentedVehicle extends Vehicle {
    /**
     * Creates a new RentedVehicle with the given registration number.
     * @param registrationNumber The registration number of the vehicle.
     */
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:126: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:134: 错误: 找不到符号
    public Employee(String name, EmployeeType type) {
                                 ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:160: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:168: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:84: 错误: 找不到符号
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
                                                                   ^
  符号:   变量 EmployeeType
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample10\src\FJC.java:93: 错误: 找不到符号
                .filter(e -> e.getType() == EmployeeType.PART_TIME && e.getCurrentDriverVehicle() != null)
                                            ^
  符号:   变量 EmployeeType
  位置: 类 Company
6 个错误
=== END COMPILE LOG ===*/
