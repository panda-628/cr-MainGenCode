import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter for employees
    public List<Employee> getEmployees() {
        return employees;
    }

    // Getter for vehicles
    public List<Vehicle> getVehicles() {
        return vehicles;
    }
    
    /**
     * Count the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.isFullTime()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findPartTimeEmployeeVehicleRegistrations() {
        List<String> registrations = new ArrayList<>();
        for (Employee employee : employees) {
            if (!employee.isFullTime() && employee.getVehicle() != null) {
                registrations.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Count the number of rented vehicles in the company.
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
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees currently driving a vehicle.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> drivingEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                drivingEmployees.add(employee.getName());
            }
        }
        return drivingEmployees;
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
class Employee {
    private String name;
    private boolean isFullTime;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, boolean isFullTime) {
        this.name = name;
        this.isFullTime = isFullTime;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for isFullTime
    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    // Getter and Setter for vehicle
    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
class Vehicle {
    private String registrationNumber;
    private boolean isRented;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, boolean isRented) {
        this.registrationNumber = registrationNumber;
        this.isRented = isRented;
    }

    // Getter and Setter for registrationNumber
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    // Getter and Setter for isRented
    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean isRented) {
        this.isRented = isRented;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:39:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
