package oftheystem;

import java.util.ArrayList;
import java.util.List;

 enum EmployeeType {
    PART_TIME,
    FULL_TIME
}

 class Employee {
    private String name;
    private EmployeeType type;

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
        this.currentDriver = driver;
    }
}

 class OwnedVehicle extends Vehicle {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class RentedVehicle extends Vehicle {
    private String licensePlate;

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
}

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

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

    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getType() == EmployeeType.FULL_TIME) {
                count++;
            }
        }
        return count;
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            Employee driver = vehicle.getCurrentDriver();
            if (driver != null && driver.getType() == EmployeeType.PART_TIME) {
                result.add(driver.getRegistrationNumber());
            }
        }
        return result;
    }

    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof RentedVehicle) {
                count++;
            }
        }
        return count;
    }

    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCurrentVehicle() != null) {
                names.add(employee.getName());
            }
        }
        return names;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample9\src\FJC.java:32: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample9\src\FJC.java:121: 错误: 找不到符号
                result.add(driver.getRegistrationNumber());
                                 ^
  符号:   方法 getRegistrationNumber()
  位置: 类型为Employee的变量 driver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample9\src\FJC.java:140: 错误: 找不到符号
            if (employee.getCurrentVehicle() != null) {
                        ^
  符号:   方法 getCurrentVehicle()
  位置: 类型为Employee的变量 employee
3 个错误
=== END COMPILE LOG ===*/
