import java.util.ArrayList;
import java.util.List;

/**
 * Represents the type of employment (part-time or full-time).
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents the type of vehicle (owned or rented).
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

    /**
     * Constructs an Employee with the specified name and type.
     *
     * @param name the name of the employee
     * @param type the employment type (PART_TIME or FULL_TIME)
     */
public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and Setters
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
     * Sets the vehicle assigned to this employee while maintaining bidirectional consistency.
     * Removes existing vehicle assignment before setting new one.
     *
     * @param vehicle the vehicle to be assigned
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }

        Vehicle oldVehicle = this.vehicle;
        this.vehicle = vehicle;

        if (oldVehicle != null && oldVehicle.getDriver() == this) {
            oldVehicle.setDriver(null);
        }

        if (vehicle != null && vehicle.getDriver() != this) {
            vehicle.setDriver(this);
        }
    }
}

/**
 * Represents a vehicle used for food delivery.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    /**
     * Constructs a Vehicle with the specified registration number and type.
     *
     * @param registrationNumber the vehicle's registration number
     * @param type the vehicle type (OWNED or RENTED)
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    // Getters and Setters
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
     * Sets the driver for this vehicle while maintaining bidirectional consistency.
     * Removes existing driver assignment before setting new one.
     *
     * @param driver the employee to be assigned as driver
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }

        Employee oldDriver = this.driver;
        this.driver = driver;

        if (oldDriver != null && oldDriver.getVehicle() == this) {
            oldDriver.setVehicle(null);
        }

        if (driver != null && driver.getVehicle() != this) {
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

    /**
     * Constructs a Company with the specified name.
     *
     * @param name the name of the company
     */
public Company() {
    }
    public Company(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = new ArrayList<>(vehicles);
    }

    /**
     * Adds an employee to the company.
     *
     * @param employee the employee to add
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Removes an employee from the company and clears their vehicle assignment.
     *
     * @param employee the employee to remove
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        if (employee.getVehicle() != null) {
            employee.getVehicle().setDriver(null);
        }
    }

    /**
     * Adds a vehicle to the company.
     *
     * @param vehicle the vehicle to add
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Removes a vehicle from the company and clears its driver assignment.
     *
     * @param vehicle the vehicle to remove
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        if (vehicle.getDriver() != null) {
            vehicle.getDriver().setVehicle(null);
        }
    }

    // Computational Methods
    
    /**
     * Counts the number of full-time employees in the company.
     *
     * @return the count of full-time employees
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
     *
     * @return list of registration numbers (empty if none found)
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> registrations = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME && 
                employee.getVehicle() != null) {
                registrations.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Counts the number of rented vehicles in the company.
     *
     * @return the count of rented vehicles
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
     * Finds names of employees currently assigned to drive vehicles.
     *
     * @return list of employee names (empty if none found)
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> driverNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                driverNames.add(employee.getName());
            }
        }
        return driverNames;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:47:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
