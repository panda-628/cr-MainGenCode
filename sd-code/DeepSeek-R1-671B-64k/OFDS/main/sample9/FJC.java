import java.util.ArrayList;
import java.util.List;

/**
 * Represents the type of employment for an employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents the type of vehicle ownership.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Represents an employee in the company.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

public Employee() {
    }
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

    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Sets the vehicle assigned to this employee while maintaining bidirectional integrity.
     * @param vehicle The vehicle to assign, or null to unassign
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }

        Vehicle prevVehicle = this.vehicle;
        this.vehicle = vehicle;

        if (prevVehicle != null) {
            prevVehicle.setDriver(null);
        }

        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

/**
 * Represents a vehicle owned or rented by the company.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public Employee getDriver() {
        return driver;
    }

    /**
     * Sets the driver for this vehicle while maintaining bidirectional integrity.
     * @param driver The employee to assign as driver, or null to unassign
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }

        Employee prevDriver = this.driver;
        this.driver = driver;

        if (prevDriver != null) {
            prevDriver.setVehicle(null);
        }

        if (driver != null) {
            driver.setVehicle(this);
        }
    }
}

/**
 * Represents a company in the Online Food Delivery System.
 */
class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

public Company() {
    }
    public Company(String name) {
        this.name = name;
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

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Adds an employee to the company.
     * @param employee The employee to add
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company and unassigns their vehicle.
     * @param employee The employee to remove
     */
    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setVehicle(null);
        }
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company and unassigns its driver.
     * @param vehicle The vehicle to remove
     */
    public void removeVehicle(Vehicle vehicle) {
        if (vehicles.remove(vehicle)) {
            vehicle.setDriver(null);
        }
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found)
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> regNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                regNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return regNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getType() == VehicleType.RENTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds names of employees currently driving vehicles.
     * @return List of employee names (empty if none found)
     */
    public List<String> findEmployeesDrivingVehicle() {
        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                names.add(employee.getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:45:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
