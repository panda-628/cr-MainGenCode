import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages employees and vehicles for food delivery.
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(Employee::isFullTime).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees, or an empty list if none.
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
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(Vehicle::isRented).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees driving a vehicle, or an empty list if none.
     */
    public List<String> findDrivers() {
        List<String> driverNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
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
 * Represents an employee of the company who can be a driver.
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

/**
 * Represents a vehicle used for food delivery.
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

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:31:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
