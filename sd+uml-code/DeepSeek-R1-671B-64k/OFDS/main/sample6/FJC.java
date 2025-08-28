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
     * Counts the number of full-time employees in the company.
     * @return The count of employees with type FULL_TIME.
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
     * Retrieves the registration numbers of all vehicles driven by part-time employees.
     * @return A list of registration numbers. Returns an empty list if no part-time drivers are found.
     */
    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> registrations = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                registrations.add(vehicle.getRegistrationNumber());
            }
        }
        return registrations;
    }

    /**
     * Counts the number of rented vehicles in the company.
     * @return The count of RentedVehicle instances.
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
     * Retrieves the names of all employees currently assigned as drivers of vehicles.
     * @return A list of employee names. Returns an empty list if no drivers are assigned.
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
        if (this.currentVehicle == vehicle) return;
        
        Vehicle previousVehicle = this.currentVehicle;
        this.currentVehicle = null;
        
        if (previousVehicle != null) {
            previousVehicle.setCurrentDriver(null);
        }
        
        this.currentVehicle = vehicle;
        if (vehicle != null && vehicle.getCurrentDriver() != this) {
            vehicle.setCurrentDriver(this);
        }
    }
}

public abstract class Vehicle {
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

    public void setCurrentDriver(Employee driver) {
        if (this.currentDriver == driver) return;
        
        Employee previousDriver = this.currentDriver;
        this.currentDriver = null;
        
        if (previousDriver != null) {
            previousDriver.setCurrentVehicle(null);
        }
        
        this.currentDriver = driver;
        if (driver != null && driver.getCurrentVehicle() != this) {
            driver.setCurrentVehicle(this);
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
2025-06-27 12:27:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\OFDS_sample6\src\FJC.java:138: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
1 个错误
=== END COMPILE LOG ===*/
