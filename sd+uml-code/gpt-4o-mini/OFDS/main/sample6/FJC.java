import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages employees and vehicles for food delivery.
 */
class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    public String getName() {
        return name;
    }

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
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees, or an empty list if no such employees exist.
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
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees who are currently driving a vehicle, or an empty list if no employees are driving.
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setCompany(this); // Maintain bidirectional relationship
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        vehicle.setCompany(this); // Maintain bidirectional relationship
    }
}

/**
 * Enumeration representing the type of employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents an employee in the food delivery system.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;
    private Company company;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EmployeeType getType() {
        return type;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void setCurrentVehicle(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
        if (currentVehicle != null) {
            currentVehicle.setCurrentDriver(this); // Maintain bidirectional relationship
        }
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

/**
 * Abstract class representing a vehicle.
 */
abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;
    private Company company;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public void setCurrentDriver(Employee currentDriver) {
        this.currentDriver = currentDriver; // Maintain bidirectional relationship
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}

/**
 * Represents an owned vehicle in the food delivery system.
 */
class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle in the food delivery system.
 */
class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-30 12:40:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
