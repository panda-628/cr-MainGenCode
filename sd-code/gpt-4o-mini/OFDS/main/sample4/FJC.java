import java.util.ArrayList;
import java.util.List;

/**
 * Represents a company in the Online Food Delivery System.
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
     * Count the number of full-time employees in the company.
     * @return The count of full-time employees.
     */
    public int countFullTimeEmployees() {
        return (int) employees.stream().filter(emp -> emp.getEmployeeType() == Employee.EmployeeType.FULL_TIME).count();
    }

    /**
     * Find the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers or an empty list if no part-time employees are found.
     */
    public List<String> findPartTimeEmployeeVehicleRegistrations() {
        List<String> registrations = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getEmployeeType() == Employee.EmployeeType.PART_TIME && employee.getVehicle() != null) {
                registrations.add(employee.getVehicle().getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles.
     */
    public int countRentedVehicles() {
        return (int) vehicles.stream().filter(vehicle -> vehicle.getVehicleType() == Vehicle.VehicleType.RENTED).count();
    }

    /**
     * Find the names of all employees who are currently driving a vehicle.
     * @return A list of names of employees driving vehicles or an empty list if no employee is found.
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

    /**
     * Add an employee to the company.
     * @param employee The employee to add.
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * Add a vehicle to the company.
     * @param vehicle The vehicle to add.
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

/**
 * Represents an employee in the Online Food Delivery System.
 */
class Employee {
 enum EmployeeType { FULL_TIME, PART_TIME }

    private String name;
    private EmployeeType employeeType;
    private Vehicle vehicle;

public Employee() {
    }
    public Employee(String name, EmployeeType employeeType) {
        this.name = name;
        this.employeeType = employeeType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EmployeeType getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(EmployeeType employeeType) {
        this.employeeType = employeeType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

/**
 * Represents a vehicle in the Online Food Delivery System.
 */
class Vehicle {
 enum VehicleType { OWNED, RENTED }

    private String registrationNumber;
    private VehicleType vehicleType;

public Vehicle() {
    }
    public Vehicle(String registrationNumber, VehicleType vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
/*=== COMPILE LOG ===
2025-06-30 08:27:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
