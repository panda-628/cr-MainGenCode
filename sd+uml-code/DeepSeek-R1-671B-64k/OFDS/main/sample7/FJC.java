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
        return new ArrayList<>(employees);
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            employee.setCompany(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            employee.setCompany(null);
        }
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public void addVehicle(Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
            vehicle.setCompany(this);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicles.remove(vehicle)) {
            vehicle.setCompany(null);
        }
    }

    /**
     * Count the number of full-time employees in the company.
     * @return The total count of full-time employees.
     */
    public int getFullTimeEmployeeCount() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Find registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers. Returns empty list if no vehicles meet criteria.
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
     * Count the number of rented vehicles in the company.
     * @return Total count of rented vehicles.
     */
    public int getRentedVehicleCount() {
        return (int) vehicles.stream()
                .filter(v -> v instanceof RentedVehicle)
                .count();
    }

    /**
     * Find names of employees currently assigned as drivers.
     * @return List of driver names. Returns empty list if no active drivers.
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

    public void setCurrentVehicle(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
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
        if (this.currentDriver != null) {
            this.currentDriver.setCurrentVehicle(null);
        }

        this.currentDriver = driver;

        if (driver != null) {
            Vehicle existingVehicle = driver.getCurrentVehicle();
            if (existingVehicle != null && existingVehicle != this) {
                existingVehicle.setCurrentDriver(null);
            }
            driver.setCurrentVehicle(this);
        }
    }
}

class OwnedVehicle extends Vehicle {}

class RentedVehicle extends Vehicle {}
/*=== COMPILE LOG ===
2025-06-27 12:27:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
