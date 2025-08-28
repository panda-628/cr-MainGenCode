import java.util.ArrayList;
import java.util.List;

enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

enum VehicleType {
    OWNED,
    RENTED
}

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
     * Sets the vehicle assigned to this employee.
     * Maintains bidirectional relationship by updating:
     * - The previous vehicle's driver (if any) will be unassigned
     * - The new vehicle's driver will be set to this employee
     * @param vehicle The vehicle to assign to this employee
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }
        
        Vehicle previousVehicle = this.vehicle;
        this.vehicle = vehicle;
        
        if (previousVehicle != null) {
            previousVehicle.setDriver(null);
        }
        
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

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
     * Sets the driver assigned to this vehicle.
     * Maintains bidirectional relationship by updating:
     * - The previous driver's vehicle (if any) will be unassigned
     * - The new driver's vehicle will be set to this vehicle
     * @param driver The employee to assign as driver of this vehicle
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }
        
        Employee previousDriver = this.driver;
        this.driver = driver;
        
        if (previousDriver != null) {
            previousDriver.setVehicle(null);
        }
        
        if (driver != null) {
            driver.setVehicle(this);
        }
    }
}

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

    /**
     * Sets the list of employees for this company.
     * Maintains data integrity by:
     * - Removing employees not in the new list from their vehicles
     * @param employees The new list of employees
     */
    public void setEmployees(List<Employee> employees) {
        List<Employee> removedEmployees = new ArrayList<>(this.employees);
        removedEmployees.removeAll(employees);
        
        for (Employee e : removedEmployees) {
            if (e.getVehicle() != null) {
                e.setVehicle(null);
            }
        }
        
        this.employees = new ArrayList<>(employees);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Sets the list of vehicles for this company.
     * Maintains data integrity by:
     * - Removing vehicles not in the new list from their drivers
     * @param vehicles The new list of vehicles
     */
    public void setVehicles(List<Vehicle> vehicles) {
        List<Vehicle> removedVehicles = new ArrayList<>(this.vehicles);
        removedVehicles.removeAll(vehicles);
        
        for (Vehicle v : removedVehicles) {
            if (v.getDriver() != null) {
                v.setDriver(null);
            }
        }
        
        this.vehicles = new ArrayList<>(vehicles);
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (employee.getVehicle() != null) {
                employee.setVehicle(null);
            }
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicles.remove(vehicle)) {
            if (vehicle.getDriver() != null) {
                vehicle.setDriver(null);
            }
        }
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The count of full-time employees
     */
    public long countFullTimeEmployees() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found)
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getDriver() != null && 
                vehicle.getDriver().getType() == EmployeeType.PART_TIME) {
                result.add(vehicle.getRegistrationNumber());
            }
        }
        return result;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles
     */
    public long countRentedVehicles() {
        return vehicles.stream()
                .filter(v -> v.getType() == VehicleType.RENTED)
                .count();
    }

    /**
     * Finds names of employees currently assigned to vehicles.
     * @return List of employee names (empty if none found)
     */
    public List<String> findNamesOfDrivers() {
        List<String> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                result.add(employee.getName());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:49:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
