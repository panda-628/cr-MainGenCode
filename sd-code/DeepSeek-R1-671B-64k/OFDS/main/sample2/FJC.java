import java.util.ArrayList;
import java.util.List;

 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

 enum VehicleType {
    OWNED,
    RENTED
}

 class Employee {
    private String name;
    private EmployeeType type;
    private Vehicle vehicle;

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

    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Sets the vehicle assignment for this employee and updates the bidirectional relationship.
     * @param vehicle The vehicle to assign to this employee
     */
    public void setVehicle(Vehicle vehicle) {
        if (this.vehicle == vehicle) {
            return;
        }
        
        Vehicle previousVehicle = this.vehicle;
        this.vehicle = null;
        
        if (previousVehicle != null) {
            previousVehicle.setDriver(null);
        }
        
        this.vehicle = vehicle;
        
        if (vehicle != null) {
            vehicle.setDriver(this);
        }
    }
}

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
     * Sets the driver for this vehicle and updates the bidirectional relationship.
     * @param driver The employee to assign as driver
     */
    public void setDriver(Employee driver) {
        if (this.driver == driver) {
            return;
        }
        
        Employee previousDriver = this.driver;
        this.driver = null;
        
        if (previousDriver != null) {
            previousDriver.setVehicle(null);
        }
        
        this.driver = driver;
        
        if (driver != null) {
            driver.setVehicle(this);
        }
    }
}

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
     * @return The count of full-time employees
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
     * Find registration numbers of vehicles driven by part-time employees.
     * @return List of registration numbers (empty if none found)
     */
    public List<String> findVehiclesDrivenByPartTimeEmployees() {
        List<String> registrations = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrations.add(vehicle.getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Count the number of rented vehicles in the company.
     * @return The count of rented vehicles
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
     * Find names of employees currently driving vehicles.
     * @return List of employee names (empty if none driving)
     */
    public List<String> findEmployeesDrivingVehicles() {
        List<String> driverNames = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getVehicle() != null) {
                driverNames.add(employee.getName());
            }
        }
        return driverNames;
    }
}
/*=== COMPILE LOG ===
2025-06-30 19:39:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OFDS_sample2\src\FJC.java:122: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_190245_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OFDS_sample2\src\FJC.java:123: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
2 个错误
=== END COMPILE LOG ===*/
