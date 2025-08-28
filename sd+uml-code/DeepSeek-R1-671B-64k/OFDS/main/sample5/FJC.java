import java.util.ArrayList;
import java.util.List;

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

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee emp : employees) {
            if (emp.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Retrieves the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Returns an empty list if no such vehicles exist.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                result.add(vehicle.getRegistrationNumber());
            }
        }
        return result;
    }

    /**
     * Counts the number of rented vehicles in the company.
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
     * Retrieves the names of all employees currently driving a vehicle.
     * @return A list of employee names. Returns an empty list if no drivers are currently assigned.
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
        if (currentVehicle == vehicle) return;
        
        if (currentVehicle != null) {
            currentVehicle.setCurrentDriver(null);
        }
        
        currentVehicle = vehicle;
        
        if (vehicle != null && vehicle.getCurrentDriver() != this) {
            vehicle.setCurrentDriver(this);
        }
    }
}

enum EmployeeType {
    PART_TIME,
    FULL_TIME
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
        if (currentDriver == newDriver) return;
        
        if (currentDriver != null) {
            currentDriver.setCurrentVehicle(null);
        }
        
        currentDriver = newDriver;
        
        if (newDriver != null) {
            newDriver.setCurrentVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle {
    // No additional attributes
}

class RentedVehicle extends Vehicle {
    // No additional attributes
}
/*=== COMPILE LOG ===
2025-06-27 12:27:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
