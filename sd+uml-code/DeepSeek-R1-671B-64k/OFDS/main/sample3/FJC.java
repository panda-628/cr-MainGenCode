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
        return new ArrayList<>(employees);
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public void addEmployee(Employee employee) {
        if (employee.getCompany() != null) {
            employee.getCompany().removeEmployee(employee);
        }
        employees.add(employee);
        employee.setCompany(this);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setCompany(null);
        vehicles.forEach(v -> {
            if (employee.equals(v.getCurrentDriver())) {
                v.setCurrentDriver(null);
            }
        });
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle.getCompany() != null) {
            vehicle.getCompany().removeVehicle(vehicle);
        }
        vehicles.add(vehicle);
        vehicle.setCompany(this);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        vehicle.setCompany(null);
        vehicle.setCurrentDriver(null);
    }

    /**
     * Count the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees in the company.
     * @return A list of registration numbers. Returns an empty list if none found.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        return vehicles.stream()
                .filter(v -> v.getCurrentDriver() != null && v.getCurrentDriver().getType() == EmployeeType.PART_TIME)
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(v -> v instanceof RentedVehicle)
                .count();
    }

    /**
     * Find the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names. Returns an empty list if none found.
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
    PART_TIME, FULL_TIME
}

class Employee {
    private String name;
    private EmployeeType type;
    private Company company;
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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void setCurrentVehicle(Vehicle vehicle) {
        if (this.currentVehicle != null) {
            this.currentVehicle.setCurrentDriver(null);
        }
        this.currentVehicle = vehicle;
        if (vehicle != null && vehicle.getCurrentDriver() != this) {
            vehicle.setCurrentDriver(this);
        }
    }
}

abstract class Vehicle {
    private String registrationNumber;
    private Company company;
    private Employee currentDriver;

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    public void setCurrentDriver(Employee driver) {
        if (driver != null) {
            Company driverCompany = driver.getCompany();
            if (this.company == null || driverCompany == null || !this.company.equals(driverCompany)) {
                throw new IllegalArgumentException("Driver must belong to the same company as the vehicle.");
            }
        }

        if (this.currentDriver != null) {
            this.currentDriver.setCurrentVehicle(null);
        }
        this.currentDriver = driver;
        if (driver != null) {
            driver.setCurrentVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}

class RentedVehicle extends Vehicle {
    // Additional attributes can be added here if necessary
}
/*=== COMPILE LOG ===
2025-06-27 12:29:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
