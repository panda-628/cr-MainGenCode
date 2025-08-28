import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing the type of an employee.
 */
enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enum representing the type of a vehicle.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Represents an employee in the system.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

    /**
     * Constructs an Employee with the given name and type.
     * 
     * @param name   The name of the employee.
     * @param type   The type of the employee (FULL_TIME or PART_TIME).
     */
public Employee() {
        this.vehicle = null;
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
        this.vehicle = null;
    }

    // Getters and setters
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
     * Sets the vehicle this employee is driving. Maintains bidirectional references.
     * 
     * @param vehicle The vehicle to assign to this employee.
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle != vehicle) {
            if (this.vehicle != null) {
                this.vehicle.setDriver(null);
            }
            this.vehicle = vehicle;
            if (vehicle != null) {
                vehicle.setDriver(this);
            }
        }
    }
}

/**
 * Represents a vehicle in the system.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    /**
     * Constructs a Vehicle with the given registration number and type.
     * 
     * @param registrationNumber The registration number of the vehicle.
     * @param type              The type of the vehicle (OWNED or RENTED).
     */
public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
        this.driver = null;
    }

    // Getters and setters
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
     * Sets the driver of this vehicle. Maintains bidirectional references.
     * 
     * @param driver The employee driving this vehicle.
     */
    public void setDriver(Employee driver) {
        if (this.driver != driver) {
            if (this.driver != null) {
                this.driver.setVehicle(null);
            }
            this.driver = driver;
            if (driver != null) {
                driver.setVehicle(this);
            }
        }
    }
}

/**
 * Represents a company in the Online Food Delivery System.
 */
class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a Company with the given name.
     * 
     * @param name The name of the company.
     */
public Company() {
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    // Getters and setters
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
     * Counts the number of full-time employees in the company.
     * 
     * @return The number of full-time employees.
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
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * 
     * @return A list of registration numbers. Empty list if no part-time employees are driving vehicles.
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
     * 
     * @return The number of rented vehicles.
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
     * Finds the names of all employees who are currently driving a vehicle.
     * 
     * @return A list of employee names. Empty list if no employees are driving vehicles.
     */
    public List<String> findEmployeesDrivingVehicles() {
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
2025-06-29 19:21:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
