import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
 */
 class Company {
    private String name;
    private final List<Employee> employees = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();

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
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setCompany(this);
        }
    }

    /**
     * Remove an employee from the company.
     * @param employee The employee to remove.
     */
    public void removeEmployee(Employee employee) {
        if (employees.contains(employee)) {
            employees.remove(employee);
            employee.setCompany(null);
        }
    }

    /**
     * Add a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
            vehicle.setCompany(this);
        }
    }

    /**
     * Remove a vehicle from the company.
     * @param vehicle The vehicle to remove.
     */
    public void removeVehicle(Vehicle vehicle) {
        if (vehicles.contains(vehicle)) {
            vehicles.remove(vehicle);
            vehicle.setCompany(null);
        }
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
     * @return A list of registration numbers. Returns an empty list if no such vehicles exist.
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
     * @return A list of employee names. Returns an empty list if no employees are driving.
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
 * Represents an employee in the system.
 */
 class Employee {
    private String name;
    private EmployeeType type;
    private Company company;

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
     * @return The type of the employee.
     */
    public EmployeeType getType() {
        return type;
    }

    /**
     * Set the type of the employee.
     * @param type The type of the employee.
     */
    public void setType(EmployeeType type) {
        this.type = type;
    }

    /**
     * Get the company the employee belongs to.
     * @return The company the employee belongs to.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Set the company the employee belongs to.
     * @param company The company the employee belongs to.
     */
    public void setCompany(Company company) {
        this.company = company;
    }
}

/**
 * Represents a vehicle in the system.
 */
public abstract class Vehicle {
    private String registrationNumber;
    private Company company;
    private Employee currentDriver;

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
     * Get the company the vehicle belongs to.
     * @return The company the vehicle belongs to.
     */
    public Company getCompany() {
        return company;
    }

    /**
     * Set the company the vehicle belongs to.
     * @param company The company the vehicle belongs to.
     */
    public void setCompany(Company company) {
        this.company = company;
    }

    /**
     * Get the current driver of the vehicle.
     * @return The current driver of the vehicle.
     */
    public Employee getCurrentDriver() {
        return currentDriver;
    }

    /**
     * Assign a driver to the vehicle.
     * @param driver The driver to assign.
     */
    public void assignDriver(Employee driver) {
        if (this.currentDriver != driver) {
            if (this.currentDriver != null) {
                this.currentDriver = null; // Remove old driver
            }
            this.currentDriver = driver;
            if (driver != null) {
                driver.setCompany(this.company); // Ensure driver belongs to the same company
            }
        }
    }

    /**
     * Remove the current driver from the vehicle.
     */
    public void removeDriver() {
        if (this.currentDriver != null) {
            this.currentDriver = null;
        }
    }
}

/**
 * Represents an owned vehicle.
 */
 class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Represents a rented vehicle.
 */
 class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

/**
 * Enum representing the type of an employee.
 */
 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-07-02 15:27:37
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\OFDS_sample12\src\FJC.java:191: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
1 个错误
=== END COMPILE LOG ===*/
