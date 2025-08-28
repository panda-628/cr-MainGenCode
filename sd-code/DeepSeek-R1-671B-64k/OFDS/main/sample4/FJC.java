// EmployeeType.java
 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

// VehicleType.java
 enum VehicleType {
    OWNED,
    RENTED
}

// Employee.java
 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle currentVehicle;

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

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    /**
     * Assigns this employee to a vehicle, updating bidirectional references.
     * If employee is already assigned to another vehicle, that assignment is cleared.
     * @param vehicle The vehicle to assign (null to unassign).
     */
    public void setCurrentVehicle(Vehicle vehicle) {
        if (this.currentVehicle == vehicle) {
            return;
        }

        Vehicle oldVehicle = this.currentVehicle;
        this.currentVehicle = null;

        if (oldVehicle != null) {
            oldVehicle.setDriver(null);
        }

        this.currentVehicle = vehicle;

        if (vehicle != null && vehicle.getDriver() != this) {
            vehicle.setDriver(this);
        }
    }
}

// Vehicle.java
 class Vehicle {
    private String registrationNumber;
    private VehicleType type;
    private Employee driver;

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

    public Employee getDriver() {
        return driver;
    }

    /**
     * Assigns a driver to this vehicle, updating bidirectional references.
     * If vehicle already has a driver, that assignment is cleared.
     * @param driver The employee to assign as driver (null to unassign).
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }

        Employee oldDriver = this.driver;
        this.driver = null;

        if (oldDriver != null) {
            oldDriver.setCurrentVehicle(null);
        }

        this.driver = driver;

        if (driver != null && driver.getCurrentVehicle() != this) {
            driver.setCurrentVehicle(this);
        }
    }
}

// Company.java
import java.util.ArrayList;
import java.util.List;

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
        return employees;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.contains(employee)) {
            employee.setCurrentVehicle(null); // Unassign any vehicle
            employees.remove(employee);
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        if (vehicles.contains(vehicle)) {
            vehicle.setDriver(null); // Unassign driver
            vehicles.remove(vehicle);
        }
    }

    /**
     * Counts the number of full-time employees in the company.
     * @return Count of full-time employees.
     */
    public int countFullTimeEmployees() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none).
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                result.add(vehicle.getRegistrationNumber());
            }
        }
        return result;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return Count of rented vehicles.
     */
    public int countRentedVehicles() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getType() == VehicleType.RENTED) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds names of employees currently driving vehicles.
     * @return List of employee names (empty if none).
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentVehicle() != null) {
                result.add(employee.getName());
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:37:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OFDS_sample4\src\FJC.java:126: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OFDS_sample4\src\FJC.java:127: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
