import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Get the name of the company.
     * @return The name of the company.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the company.
     * @param name The name of the company.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Add an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setCompany(this); // Maintain back-reference
    }

    /**
     * Remove an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setCompany(null); // Clear back-reference
    }

    /**
     * Add a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        vehicle.setCompany(this); // Maintain back-reference
    }

    /**
     * Remove a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        vehicle.setCompany(null); // Clear back-reference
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
     * Find the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Returns an empty list if no part-time drivers exist.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrationNumbers.add(vehicle.getRegistrationNumber());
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
     * Find the names of all employees who are currently driving a vehicle.
     * @return A list of employee names. Returns an empty list if no employees are driving vehicles.
     */
    public List<String> getCurrentDriversNames() {
        List<String> driverNames = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                driverNames.add(driver.getName());
            }
        }
        return driverNames;
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Company company; // Back-reference to the company

    /**
     * Get the name of the employee.
     * @return The name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the employee.
     * @param name The name of the employee.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the type of the employee.
     * @return The type of the employee (FULL_TIME or PART_TIME).
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the type of the employee.
     * @param type The type of the employee (FULL_TIME or PART_TIME).
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the company associated with the employee.
     * @return The company associated with the employee.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Set the company associated with the employee.
     * @param company The company to associate with the employee.
     */
    public void setCompany(Company company) {
        this.company = company;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver; // Optional: The driver currently assigned to the vehicle
    private Company company; // Back-reference to the company

    /**
     * Get the registration number of the vehicle.
     * @return The registration number of the vehicle.
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Set the registration number of the vehicle.
     * @param registrationNumber The registration number of the vehicle.
     */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /**
     * Get the current driver of the vehicle.
     * @return The current driver of the vehicle, or null if no driver is assigned.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Assign a driver to the vehicle.
     * @param driver The driver to assign.
     */
    public void assignDriver(Employee driver) {
        if (this.currentDriver != null) {
            this.currentDriver = null; // Remove previous driver
        }
        this.currentDriver = driver;
        if (driver != null) {
            driver.setCompany(this.company); // Ensure driver belongs to the same company
        }
    }

    /**
     * Remove the current driver from the vehicle.
     */
    public void removeDriver() {
        this.currentDriver = null;
    }

    /**
     * Get the company associated with the vehicle.
     * @return The company associated with the vehicle.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Set the company associated with the vehicle.
     * @param company The company to associate with the vehicle.
     */
    public void setCompany(Company company) {
        this.company = company;
    }
}

/**
 * Represents an owned vehicle in the Online Food Delivery System.
 */
 class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle in the Online Food Delivery System.
 */
 class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Enum representing the type of an employee.
 */
 enum EmployeeType {
    FULL_TIME,
    PART_TIME
}
/*=== COMPILE LOG ===
2025-07-02 15:27:45
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OFDS_sample9\src\FJC.java:183: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
1 个错误
=== END COMPILE LOG ===*/
