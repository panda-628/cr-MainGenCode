import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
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
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers. Returns an empty list if there are no such vehicles.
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
     * Finds the names of all employees currently driving vehicles in the company.
     * @return A list of employee names. Returns an empty list if no employees are driving.
     */
    public List<String> getCurrentDriversNames() {
        Set<String> names = new HashSet<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null) {
                names.add(driver.getName());
            }
        }
        return new ArrayList<>(names);
    }
}

enum EmployeeType {
    PART_TIME, FULL_TIME
}

class Employee {
    private String name;
    private EmployeeType type;
    private List<Vehicle> drivenVehicles = new ArrayList<>();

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

    List<Vehicle> getDrivenVehicles() {
        return Collections.unmodifiableList(drivenVehicles);
    }

    void addDrivenVehicle(Vehicle vehicle) {
        if (!drivenVehicles.contains(vehicle)) {
            drivenVehicles.add(vehicle);
        }
    }

    void removeDrivenVehicle(Vehicle vehicle) {
        drivenVehicles.remove(vehicle);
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
        if (currentDriver == newDriver) {
            return;
        }
        if (currentDriver != null) {
            currentDriver.removeDrivenVehicle(this);
        }
        currentDriver = newDriver;
        if (currentDriver != null) {
            currentDriver.addDrivenVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle {
    // No additional attributes in the model
}

class RentedVehicle extends Vehicle {
    // No additional attributes in the model
}
/*=== COMPILE LOG ===
2025-06-27 12:27:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
