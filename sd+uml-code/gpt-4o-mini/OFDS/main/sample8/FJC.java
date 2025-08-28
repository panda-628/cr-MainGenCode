import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages employees and vehicles for food delivery.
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
     * @return A list of registration numbers or an empty list if no part-time employees are driving.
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
     * @return A list of names of current drivers or an empty list if no employee is driving a vehicle.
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
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

/**
 * Enumeration defining the types of employees.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents an employee working for the company.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle; // Vehicle currently assigned to the employee

    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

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
    }
}

/**
 * Abstract class representing a vehicle.
 */
abstract class Vehicle {
    private String registrationNumber;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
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
2025-06-30 12:32:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
