import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                .filter(employee -> employee.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Retrieves the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Returns empty list if none exist.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return vehicles.stream()
                .filter(vehicle -> {
                    Employee driver = vehicle.getCurrentDriver();
                    return driver != null && driver.getType() == EmployeeType.PART_TIME;
                })
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(vehicle -> vehicle instanceof RentedVehicle)
                .count();
    }

    /**
     * Finds names of all employees currently driving any vehicle.
     * @return A list of unique employee names. Returns empty list if none are driving.
     */
    public List<String> getCurrentDriversNames() {
        return vehicles.stream()
                .map(Vehicle::getCurrentDriver)
                .filter(Objects::nonNull)
                .map(Employee::getName)
                .distinct()
                .collect(Collectors.toList());
    }
}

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

    public void setCurrentVehicle(Vehicle vehicle) {
        if (this.currentVehicle == vehicle) return;
        
        Vehicle previousVehicle = this.currentVehicle;
        this.currentVehicle = vehicle;
        
        if (previousVehicle != null) {
            previousVehicle.setCurrentDriver(null);
        }
        if (vehicle != null) {
            vehicle.setCurrentDriver(this);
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

    public void setCurrentDriver(Employee driver) {
        if (this.currentDriver == driver) return;
        
        Employee previousDriver = this.currentDriver;
        this.currentDriver = driver;
        
        if (previousDriver != null) {
            previousDriver.setCurrentVehicle(null);
        }
        if (driver != null) {
            driver.setCurrentVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle {
    // No additional attributes specified
}

class RentedVehicle extends Vehicle {
    // No additional attributes specified
}
/*=== COMPILE LOG ===
2025-06-27 12:28:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
