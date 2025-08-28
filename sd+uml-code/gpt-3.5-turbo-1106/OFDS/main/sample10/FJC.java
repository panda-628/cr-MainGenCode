import java.util.ArrayList;
import java.util.List;

/**
 * Online Food Delivery System (OFDS) is used by many companies for delivering food at the doorstep.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Get the name of the company.
     * @return The name of the company.
     */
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

    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees.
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
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * Return empty list if no employee.
     * @return A list of registration numbers of vehicles driven by part-time employees.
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
     * Count the number of rented vehicles in the company.
     * @return The number of rented vehicles.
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
     * Find the names of all employees who are currently driving a vehicle in the company.
     * Return empty list if no employee driving a vehicle.
     * @return A list of names of employees currently driving a vehicle.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getCurrentDriver() != null) {
                driverNames.add(vehicle.getCurrentDriver().getName());
            }
        }
        return driverNames;
    }

    // Other methods and properties can be added as per the requirements
}

/**
 * The type of an employee can be a part-time employee or a full-time employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Employees are hired for food delivery. Each employee has a name and a type (part-time or full-time).
 */
class Employee {
    private String name;
    private EmployeeType type;

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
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
 * Vehicles are managed by the company for food delivery. Each vehicle has a registration number.
 */
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    /**
     * Get the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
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
     * Get the current driver of the vehicle.
     * @return The current driver of the vehicle.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Set the current driver of the vehicle.
     * @param currentDriver The current driver of the vehicle.
     */
    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver;
    }
}

/**
 * Owned vehicles are a type of vehicle managed by the company.
 */
class OwnedVehicle extends Vehicle {
    // Additional attributes and methods specific to owned vehicles can be added here if necessary
}

/**
 * Rented vehicles are a type of vehicle managed by the company.
 */
class RentedVehicle extends Vehicle {
    // Additional attributes and methods specific to rented vehicles can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-29 03:39:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
