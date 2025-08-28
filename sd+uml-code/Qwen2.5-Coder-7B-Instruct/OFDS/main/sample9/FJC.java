import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that has employees and vehicles.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructor to initialize the company.
     * @param name The name of the company.
     */
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Getter for the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the company.
     * @param name The name of the company to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getCurrentDriver() != null && vehicle.getCurrentDriver().getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of employee names.
     */
    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentVehicle() != null) {
                names.add(employee.getName());
            }
        }
        return names;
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
}

/**
 * Enumeration for the type of employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents an employee with a name and type.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;

    /**
     * Constructor to initialize the employee.
     * @param name The name of the employee.
     * @param type The type of the employee.
     */
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Getter for the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the name of the employee.
     * @param name The name of the employee to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the type of the employee.
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Setter for the type of the employee.
     * @param type The type of the employee to set.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Getter for the current vehicle the employee is driving.
     * @return The current vehicle.
     */
    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    /**
     * Setter for the current vehicle the employee is driving.
     * @param currentVehicle The current vehicle to set.
     */
    public void setCurrentVehicle(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
        if (currentVehicle != null) {
            currentVehicle.setCurrentDriver(this);
        } else {
            if (this.currentVehicle != null) {
                this.currentVehicle.setCurrentDriver(null);
            }
        }
    }
}

/**
 * Represents a vehicle with a registration number.
 */
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    /**
     * Constructor to initialize the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Getter for the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Setter for the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Getter for the current driver of the vehicle.
     * @return The current driver of the vehicle.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Setter for the current driver of the vehicle.
     * @param currentDriver The current driver of the vehicle to set.
     */
    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Represents an owned vehicle.
 */
 class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle.
 */
 class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-28 21:00:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample9\src\FJC.java:232: 错误: 无法将类 Vehicle中的构造器 Vehicle应用到给定类型;
 class OwnedVehicle extends Vehicle {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample9\src\FJC.java:239: 错误: 无法将类 Vehicle中的构造器 Vehicle应用到给定类型;
 class RentedVehicle extends Vehicle {
 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
2 个错误
=== END COMPILE LOG ===*/
