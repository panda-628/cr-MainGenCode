import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company that manages employees and vehicles for food delivery.
 */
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

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return the count of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee instanceof FullTimeEmployee) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees in the company.
     * @return a list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findPartTimeEmployeeVehicleRegistrations() {
        List<String> registrations = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee instanceof PartTimeEmployee && employee.getVehicle() != null) {
                registrations.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return the count of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return a list of names of employees driving vehicles.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> drivingEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                drivingEmployees.add(employee.getName());
            }
        }
        return drivingEmployees;
    }
}

/**
 * Abstract class representing an employee.
 */
abstract class Employee {
    private String name;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

/**
 * Represents a full-time employee.
 */
class FullTimeEmployee extends Employee {
public FullTimeEmployee() {
    }
    public FullTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Represents a part-time employee.
 */
class PartTimeEmployee extends Employee {
public PartTimeEmployee() {
    }
    public PartTimeEmployee(String name) {
        super(name);
    }
}

/**
 * Abstract class representing a vehicle.
 */
abstract class Vehicle {
    private String registrationNumber;

public Vehicle() {
    }
    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

/**
 * Represents an owned vehicle.
 */
class OwnedVehicle extends Vehicle {
public OwnedVehicle() {
    }
    public OwnedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}

/**
 * Represents a rented vehicle.
 */
class RentedVehicle extends Vehicle {
public RentedVehicle() {
    }
    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:27:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
