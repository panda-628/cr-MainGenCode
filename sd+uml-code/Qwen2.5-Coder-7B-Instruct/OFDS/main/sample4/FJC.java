import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Company which can manage employees and vehicles.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Gets the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the company.
     * @param name The name of the company.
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
     * Finds the registration numbers of all vehicles driven by part-time employees in a company.
     * @return A list of registration numbers. Returns an empty list if no employee is driving a vehicle.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME) {
                Vehicle vehicle = employee.getCurrentDriver();
                if (vehicle != null) {
                    registrationNumbers.add(vehicle.getRegistrationNumber());
                }
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in a company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream().filter(v -> v instanceof RentedVehicle).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in a company.
     * @return A list of employee names. Returns an empty list if no employee is driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Employee employee : employees) {
            Vehicle vehicle = employee.getCurrentDriver();
            if (vehicle != null) {
                driverNames.add(employee.getName());
            }
        }
        return driverNames;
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
 * Enum representing the type of employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents an Employee which can be part-time or full-time.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentDriver;

    /**
     * Gets the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the employee (part-time or full-time).
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Sets the type of the employee (part-time or full-time).
     * @param type The type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Gets the current driver of the employee.
     * @return The current driver of the employee, or null if not driving.
     */
    public Vehicle getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Sets the current driver of the employee.
     * @param currentDriver The current driver of the employee.
     */
    public void setCurrentDriver(Vehicle currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Abstract class representing a Vehicle.
 */
abstract class Vehicle {
    private String registrationNumber;

    /**
     * Gets the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Checks if the vehicle is currently driven by an employee.
     * @return true if the vehicle is currently driven, false otherwise.
     */
    public boolean isCurrentlyDrivenByEmployee() {
        return getCurrentDriver() != null;
    }

    /**
     * Gets the current driver of the vehicle.
     * @return The current driver of the vehicle, or null if not driven.
     */
    public abstract Employee getCurrentDriver();
}

/**
 * Represents an OwnedVehicle, which is a type of Vehicle.
 */
 class OwnedVehicle extends Vehicle {
    @Override
    public Employee getCurrentDriver() {
        return null; // Owned vehicles do not drive themselves
    }
}

/**
 * Represents a RentedVehicle, which is a type of Vehicle.
 */
 class RentedVehicle extends Vehicle {
    @Override
    public Employee getCurrentDriver() {
        return super.getCurrentDriver();
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:00:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\OFDS_sample4\src\FJC.java:211: 错误: 无法直接访问Vehicle中的抽象方法 getCurrentDriver()
        return super.getCurrentDriver();
                    ^
1 个错误
=== END COMPILE LOG ===*/
