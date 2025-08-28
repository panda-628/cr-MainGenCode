import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    /**
     * Constructs a new Company with the given name.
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

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if ("full-time".equalsIgnoreCase(employee.getType())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers. Returns an empty list if no part-time employees are driving vehicles.
     */
    public List<String> getRegistrationNumbersOfVehiclesDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if ("part-time".equalsIgnoreCase(employee.getType()) && employee.getAssignedVehicle() != null) {
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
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
            if ("rented".equalsIgnoreCase(vehicle.getType())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of employee names. Returns an empty list if no employees are driving vehicles.
     */
    public List<String> getNamesOfEmployeesDrivingVehicles() {
        List<String> employeeNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAssignedVehicle() != null) {
                employeeNames.add(employee.getName());
            }
        }
        return employeeNames;
    }

    // Getters and Setters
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
        employees.add(employee);
    }

    /**
     * Adds a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private String type; // "full-time" or "part-time"
    private Vehicle assignedVehicle;

    /**
     * Constructs a new Employee with the given name and type.
     * @param name The name of the employee.
     * @param type The type of the employee ("full-time" or "part-time").
     */
public Employee() {
    }
    public Employee(String name, String type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Assigns a vehicle to the employee.
     * @param vehicle The vehicle to assign.
     */
    public void assignVehicle(Vehicle vehicle) {
        if (this.assignedVehicle != null) {
            this.assignedVehicle.removeDriver();
        }
        this.assignedVehicle = vehicle;
        if (vehicle != null) {
            vehicle.assignDriver(this);
        }
    }

    /**
     * Removes the assigned vehicle from the employee.
     */
    public void removeVehicle() {
        if (this.assignedVehicle != null) {
            this.assignedVehicle.removeDriver();
            this.assignedVehicle = null;
        }
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    public void setAssignedVehicle(Vehicle assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private String type; // "owned" or "rented"
    private Employee driver;

    /**
     * Constructs a new Vehicle with the given registration number and type.
     * @param registrationNumber The registration number of the vehicle.
     * @param type The type of the vehicle ("owned" or "rented").
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, String type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    /**
     * Assigns a driver to the vehicle.
     * @param driver The driver to assign.
     */
    public void assignDriver(Employee driver) {
        if (this.driver != null) {
            this.driver.removeVehicle();
        }
        this.driver = driver;
        if (driver != null) {
            driver.setAssignedVehicle(this);
        }
    }

    /**
     * Removes the driver from the vehicle.
     */
    public void removeDriver() {
        if (this.driver != null) {
            this.driver.setAssignedVehicle(null);
            this.driver = null;
        }
    }

    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:26:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
