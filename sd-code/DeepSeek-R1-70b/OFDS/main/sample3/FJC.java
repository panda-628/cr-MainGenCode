import java.util.ArrayList;
import java.util.List;

 enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

 enum VehicleType {
    OWNED,
    RENTED
}

class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

public Vehicle() {
        this.driver = null;
    }
    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
        this.driver = null;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public Employee getDriver() {
        return driver;
    }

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

class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

public Employee() {
        this.vehicle = null;
    }
    public Employee(String name, EmployeeType type) {
        this.name = name;
        this.type = type;
        this.vehicle = null;
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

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

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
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
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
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
     * Finds the names of all employees who are currently driving a vehicle in the company.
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
2025-06-29 19:15:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
