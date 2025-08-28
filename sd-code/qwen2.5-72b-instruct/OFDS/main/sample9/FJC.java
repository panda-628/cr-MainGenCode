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
     * Constructor for the Company class.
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
     * Adds an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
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
        vehicles.add(vehicle);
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
            if (employee.getType().equals("Full-Time")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findRegistrationNumbersOfVehiclesDrivenByPartTimeEmployees() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType().equals("Part-Time") && employee.getAssignedVehicle() != null) {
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
            if (vehicle.getType().equals("Rented")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees driving vehicles.
     */
    public List<String> findNamesOfEmployeesDrivingVehicles() {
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
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private String type; // "Full-Time" or "Part-Time"
    private Vehicle assignedVehicle;

    /**
     * Constructor for the Employee class.
     * @param name The name of the employee.
     * @param type The type of the employee ("Full-Time" or "Part-Time").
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
            this.assignedVehicle.setDriver(null); // Clear previous assignment
        }
        this.assignedVehicle = vehicle;
        if (vehicle != null) {
            vehicle.setDriver(this); // Update vehicle's driver reference
        }
    }

    /**
     * Removes the assigned vehicle from the employee.
     */
    public void removeAssignedVehicle() {
        if (this.assignedVehicle != null) {
            this.assignedVehicle.setDriver(null); // Clear vehicle's driver reference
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
        this.assignVehicle(assignedVehicle);
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
 class Vehicle {
    private String registrationNumber;
    private String type; // "Owned" or "Rented"
    private Employee driver;

    /**
     * Constructor for the Vehicle class.
     * @param registrationNumber The registration number of the vehicle.
     * @param type The type of the vehicle ("Owned" or "Rented").
     */
public Vehicle() {
    }
    public Vehicle(String registrationNumber, String type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    /**
     * Sets the driver of the vehicle.
     * @param driver The driver to assign.
     */
    public void setDriver(Employee driver) {
        if (this.driver != null) {
            this.driver.removeAssignedVehicle(); // Clear previous assignment
        }
        this.driver = driver;
        if (driver != null) {
            driver.assignVehicle(this); // Update employee's vehicle reference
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
        this.setDriver(driver);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:17:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\OFDS_sample9\src\FJC.java:257: 错误: 已在类 Vehicle中定义了方法 setDriver(Employee)
    public void setDriver(Employee driver) {
                ^
1 个错误
=== END COMPILE LOG ===*/
