import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the type of employment for an employee.
 */
enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents the type of vehicle ownership.
 */
enum VehicleType {
    OWNED,
    RENTED
}

/**
 * Represents a company in the Online Food Delivery System (OFDS).
 */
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
        return new ArrayList<>(employees);
    }

    public void addEmployee(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
            employee.setCompany(this);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employee != null && employees.contains(employee)) {
            employees.remove(employee);
            if (employee.getCompany() == this) {
                employee.setCompany(null);
            }
        }
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
            vehicle.setCompany(this);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicle != null && vehicles.contains(vehicle)) {
            vehicles.remove(vehicle);
            if (vehicle.getCompany() == this) {
                vehicle.setCompany(null);
            }
        }
    }

    /**
     * Counts the number of full-time employees in this company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    /**
     * Finds registration numbers of all vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found).
     */
    public List<String> getVehiclesDrivenByPartTimeEmployees() {
        return vehicles.stream()
                .filter(v -> v.getDriver() != null && v.getDriver().getType() == EmployeeType.PART_TIME)
                .map(Vehicle::getRegistrationNumber)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of rented vehicles in this company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream()
                .filter(v -> v.getType() == VehicleType.RENTED)
                .count();
    }

    /**
     * Finds names of all employees currently driving a vehicle.
     * @return List of employee names (empty if none found).
     */
    public List<String> getDriversNames() {
        return employees.stream()
                .filter(e -> e.getVehicle() != null)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}

/**
 * Represents an employee working for a company.
 */
class Employee {
    private String name;
    private EmployeeType type;
    private Company company;
    private Vehicle vehicle;
    private boolean inSetVehicle = false;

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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        if (this.company == company) return;
        Company oldCompany = this.company;
        this.company = company;
        if (oldCompany != null) {
            oldCompany.removeEmployee(this);
        }
        if (company != null && !company.getEmployees().contains(this)) {
            company.addEmployee(this);
        }
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        if (inSetVehicle) return;
        inSetVehicle = true;
        try {
            if (this.vehicle == vehicle) return;
            Vehicle oldVehicle = this.vehicle;
            this.vehicle = vehicle;
            if (oldVehicle != null && oldVehicle.getDriver() == this) {
                oldVehicle.setDriver(null);
            }
            if (vehicle != null && vehicle.getDriver() != this) {
                vehicle.setDriver(this);
            }
        } finally {
            inSetVehicle = false;
        }
    }
}

/**
 * Represents a vehicle managed by a company.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Company company;
    private Employee driver;
    private boolean inSetDriver = false;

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

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        if (this.company == company) return;
        Company oldCompany = this.company;
        this.company = company;
        if (oldCompany != null) {
            oldCompany.removeVehicle(this);
        }
        if (company != null && !company.getVehicles().contains(this)) {
            company.addVehicle(this);
        }
    }

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        if (inSetDriver) return;
        inSetDriver = true;
        try {
            if (this.driver == driver) return;
            Employee oldDriver = this.driver;
            this.driver = driver;
            if (oldDriver != null && oldDriver.getVehicle() == this) {
                oldDriver.setVehicle(null);
            }
            if (driver != null && driver.getVehicle() != this) {
                driver.setVehicle(this);
            }
        } finally {
            inSetDriver = false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:50:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
