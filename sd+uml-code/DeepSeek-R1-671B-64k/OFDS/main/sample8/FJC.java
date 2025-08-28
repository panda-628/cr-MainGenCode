import java.util.ArrayList;
import java.util.List;

enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;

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

    public void setCurrentVehicle(Vehicle newVehicle) {
        if (this.currentVehicle == newVehicle) return;

        Vehicle previousVehicle = this.currentVehicle;
        this.currentVehicle = newVehicle;

        if (previousVehicle != null) {
            previousVehicle.setCurrentDriver(null);
        }

        if (newVehicle != null) {
            newVehicle.setCurrentDriver(this);
        }
    }
}

abstract class Vehicle {
    private String registrationNumber;
    private Employee currentDriver;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public void setCurrentDriver(Employee newDriver) {
        if (this.currentDriver == newDriver) return;

        Employee previousDriver = this.currentDriver;
        this.currentDriver = newDriver;

        if (previousDriver != null) {
            previousDriver.setCurrentVehicle(null);
        }

        if (newDriver != null) {
            newDriver.setCurrentVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle { }

class RentedVehicle extends Vehicle { }

 class Company {
    private String name;
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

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
     * @return The total count of employees with FULL_TIME type.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers. Empty list if no matches found.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> results = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                results.add(vehicle.getRegistrationNumber());
            }
        }
        return results;
    }

    /**
     * Counts rented vehicles in the company.
     * @return The total count of RentedVehicle instances.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(v -> v instanceof RentedVehicle)
                .count();
    }

    /**
     * Retrieves names of employees currently assigned to drive vehicles.
     * @return List of driver names. Empty list if no active drivers.
     */
    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                names.add(driver.getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:27:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
