import java.util.ArrayList;
import java.util.List;

/**
 * Represents an employee in the food delivery system.
 */
class Employee {
    private String name;
    private EmployeeType type; // Can be FULL_TIME or PART_TIME
    private Vehicle assignedVehicle;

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

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    public void setAssignedVehicle(Vehicle assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }
}

/**
 * Represents a vehicle used in the delivery system.
 */
class Vehicle {
    private String registrationNumber;
    private VehicleType type; // Can be OWNED or RENTED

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
}

/**
 * Represents a food delivery company managing employees and vehicles.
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

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return The number of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(e -> e.getType() == EmployeeType.FULL_TIME).count();
    }

    /**
     * Finds the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers of vehicles driven by part-time employees.
     */
    public List<String> findPartTimeEmployeeVehicleRegistrationNumbers() {
        List<String> registrationNumbers = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.PART_TIME && employee.getAssignedVehicle() != null) {
                registrationNumbers.add(employee.getAssignedVehicle().getRegistrationNumber());
            }
        }
        return registrationNumbers;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The number of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(v -> v.getType() == VehicleType.RENTED).count();
    }

    /**
     * Finds the names of all employees who are currently driving a vehicle in the company.
     * @return A list of names of employees currently driving vehicles.
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> drivingEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAssignedVehicle() != null) {
                drivingEmployees.add(employee.getName());
            }
        }
        return drivingEmployees;
    }
}

/**
 * Enumerates the types of employees.
 */
enum EmployeeType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enumerates the types of vehicles.
 */
enum VehicleType {
    OWNED,
    RENTED
}
/*=== COMPILE LOG ===
2025-06-30 08:24:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
