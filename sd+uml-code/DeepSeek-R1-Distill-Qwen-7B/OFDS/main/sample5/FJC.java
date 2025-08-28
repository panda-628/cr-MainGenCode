import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class Company {
    private String name;
    private Set<Employee> fullTime;
    private Set<Employee> partTime;
    private Set<Vehicle> owned;
    private Set<Vehicle> rented;
    private Set<Employee> currentDrivers;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFullTimeEmployeeCount() {
        return fullTime.size();
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> result = new ArrayList<>();
        for (Employee emp : currentDrivers) {
            if (emp.getType() == EmployeeType.PART_TIME) {
                result.add(emp.getVehicle().getRegistrationNumber());
            }
        }
        return result;
    }

    public int getRentedVehicleCount() {
        return rented.size();
    }

    public List<String> getCurrentDriversNames() {
        List<String> result = new ArrayList<>();
        for (Employee emp : currentDrivers) {
            result.add(emp.getName());
        }
        return result;
    }
}

 enum EmployeeType {
    FULL_TIME,
    PART_TIME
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
        this.currentVehicle = vehicle;
    }
}

public abstract class Vehicle {
    private String registrationNumber;

    public String getRegistrationNumber() {
        return registrationNumber;
    }
}

class OwnedVehicle extends Vehicle {
    public OwnedVehicle(String registrationNumber) {
        super();
        this.registrationNumber = registrationNumber;
    }
}

class RentedVehicle extends Vehicle {
    public RentedVehicle(String registrationNumber) {
        super();
        this.registrationNumber = registrationNumber;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:83: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:29: 错误: 找不到符号
                result.add(emp.getVehicle().getRegistrationNumber());
                              ^
  符号:   方法 getVehicle()
  位置: 类型为Employee的变量 emp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:94: 错误: registrationNumber 在 Vehicle 中是 private 访问控制
        this.registrationNumber = registrationNumber;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample5\src\FJC.java:101: 错误: registrationNumber 在 Vehicle 中是 private 访问控制
        this.registrationNumber = registrationNumber;
            ^
4 个错误
=== END COMPILE LOG ===*/
