import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing types of employees.
 */
enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enum representing types of vehicles.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;

    /**
     * Constructs an Employee with the given name and type.
     * @param name The name of the employee.
     * @param type The type of the employee (full-time or part-time).
     */
public Employee() {
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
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

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void setCurrentVehicle(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

    /**
     * Constructs a Vehicle with the given registration number and type.
     * @param registrationNumber The registration number of the vehicle.
     * @param type The type of the vehicle (owned or rented).
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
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

    public void setDriver(Employee driver) {
        this.driver = driver;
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
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
        }
    }

    /**
     * Removes an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    /**
     * Removes a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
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
     * @return List of registration numbers (empty list if none found).
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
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
     * Finds names of employees currently driving a vehicle.
     * @return List of employee names (empty list if none found).
     */
    public List<String> findEmployeesDrivingVehicle() {
        List<String> employeeNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentVehicle() != null) {
                employeeNames.add(employee.getName());
            }
        }
        return employeeNames;
    }

    /**
     * Assigns a driver to a vehicle and maintains bidirectional relationship.
     * @param employee The employee to assign as driver.
     * @param vehicle The vehicle to be driven.
     * @throws IllegalArgumentException if employee/vehicle doesn't belong to company.
     */
    public void assignDriverToVehicle(Employee employee, Vehicle vehicle) {
        if (!employees.contains(employee) || !vehicles.contains(vehicle)) {
            throw new IllegalArgumentException("Employee or vehicle not in company");
        }
        // Clear existing assignments
        if (employee.getCurrentVehicle() != null) {
            employee.getCurrentVehicle().setDriver(null);
        }
        if (vehicle.getDriver() != null) {
            vehicle.getDriver().setCurrentVehicle(null);
        }
        
        // Set new assignments
        employee.setCurrentVehicle(vehicle);
        vehicle.setDriver(employee);
    }

    /**
     * Removes driver assignment from a vehicle and maintains bidirectional relationship.
     * @param employee The employee to unassign.
     * @param vehicle The vehicle to unassign from.
     * @throws IllegalArgumentException if employee isn't driving the vehicle.
     */
    public void unassignDriverFromVehicle(Employee employee, Vehicle vehicle) {
        if (employee.getCurrentVehicle() != vehicle || vehicle.getDriver() != employee) {
            throw new IllegalArgumentException("Invalid driver-vehicle assignment");
        }
        employee.setCurrentVehicle(null);
        vehicle.setDriver(null);
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:45:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
