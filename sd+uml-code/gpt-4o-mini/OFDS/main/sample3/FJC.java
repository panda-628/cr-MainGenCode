import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System (OFDS).
 */
class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Get the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the company.
     * @param name The name to set for the company.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Count the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME && employee.getCurrentVehicle() != null) {
                registrationNumbers.add(employee.getCurrentVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees currently driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentVehicle() != null) {
                driverNames.add(employee.getName());
            }
        }
        return driverNames;
    }

    // Methods to manage employees and vehicles
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

/**
 * Represents an employee in the Online Food Delivery System (OFDS).
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;

    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name to set for the employee.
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
     * @param type The type to set for the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the current vehicle assigned to this employee.
     * @return The current vehicle, or null if none is assigned.
     */
    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    /**
     * Assign a vehicle to this employee.
     * @param vehicle The vehicle to assign.
     */
    public void assignVehicle(Vehicle vehicle) {
        this.currentVehicle = vehicle;
    }
}

/**
 * Abstract class representing a vehicle in the Online Food Delivery System (OFDS).
 */
abstract class Vehicle {
    private String registrationNumber;

    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Get the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Set the registration number of the vehicle.
     * @param registrationNumber The registration number to set.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

/**
 * Represents an owned vehicle in the Online Food Delivery System (OFDS).
 */
class OwnedVehicle extends Vehicle {
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle in the Online Food Delivery System (OFDS).
 */
class RentedVehicle extends Vehicle {
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Enumeration representing employee types in the Online Food Delivery System (OFDS).
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-06-30 12:31:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
