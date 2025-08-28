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

    public String getName() {
        return name;
    }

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
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Count the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(e -> e.isFullTime()).count();
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers or an empty list if no part-time employees drive vehicles.
     */
    public List<String> findPartTimeEmployeeVehicleRegistrations() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (!employee.isFullTime() && employee.getVehicle() != null) {
                registrationNumbers.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(v -> v.isRented()).count();
    }

    /**
     * Find the names of all employees who are currently driving a vehicle.
     * @return A list of employee names or an empty list if no employee is driving a vehicle.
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
    private boolean fullTime;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, boolean fullTime) {
        this.name = name;
        this.fullTime = fullTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isFullTime() {
        return fullTime;
    }

    public void setFullTime(boolean fullTime) {
        this.fullTime = fullTime;
    }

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
    private boolean rented;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, boolean rented) {
        this.registrationNumber = registrationNumber;
        this.rented = rented;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:33:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
