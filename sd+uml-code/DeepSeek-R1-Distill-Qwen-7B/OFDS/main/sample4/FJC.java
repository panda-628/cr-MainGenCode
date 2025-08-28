import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

 enum EmployeeType {
    PART_TIME("Part-time"),
    FULL_TIME("Full-time")
}

public abstract class Vehicle {
    private Employee driver;

    public Employee getDriver() {
        return driver;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}

 class OwnedVehicle extends Vehicle {
    public boolean isOwned() {
        return true;
    }

    public void setIsOwned(boolean isOwned) {
        this.isOwned = isOwned;
    }
}

 class RentedVehicle extends Vehicle {
    public boolean isRented() {
        return true;
    }

    public void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }
}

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

    public int getFullTimeEmployeeCount() {
        return employees.stream()
                .filter(e -> e.getType() == EmployeeType.FULL_TIME)
                .count();
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getType() == EmployeeType.PART_TIME) {
                for (Vehicle v : e.getDrivenVehicles()) {
                    result.add(v.getRegistrationNumber());
                }
            }
        }
        return result;
    }

    public int getRentedVehicleCount() {
        return vehicles.stream()
                .filter(v -> v.isRented())
                .count();
    }

    public List<String> getCurrentDriversNames() {
        List<String> drivers = new ArrayList<>();
        for (Vehicle v : vehicles) {
            drivers.add(getDriverName(v));
        }
        return drivers;
    }

    private String getDriverName(Vehicle v) {
        return v.getDriver().getName();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:32: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:137: 错误: 已在类 Company中定义了方法 getName()
    public String getName() {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:141: 错误: 已在类 Company中定义了方法 setName(String)
    public void setName(String name) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:28: 错误: 无法将枚举 EmployeeType中的构造器 EmployeeType应用到给定类型;
    PART_TIME("Part-time"),
             ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:29: 错误: 无法将枚举 EmployeeType中的构造器 EmployeeType应用到给定类型;
    FULL_TIME("Full-time")
             ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:44: 错误: 找不到符号
        return registrationNumber;
               ^
  符号:   变量 registrationNumber
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:48: 错误: 找不到符号
        this.registrationNumber = registrationNumber;
            ^
  符号: 变量 registrationNumber
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:58: 错误: 找不到符号
        this.isOwned = isOwned;
            ^
  符号: 变量 isOwned
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:68: 错误: 找不到符号
        this.isRented = isRented;
            ^
  符号: 变量 isRented
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:88: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:95: 错误: 找不到符号
                for (Vehicle v : e.getDrivenVehicles()) {
                                  ^
  符号:   方法 getDrivenVehicles()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:105: 错误: 找不到符号
                .filter(v -> v.isRented())
                              ^
  符号:   方法 isRented()
  位置: 类型为Vehicle的变量 v
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:106: 错误: 不兼容的类型: 从long转换到int可能会有损失
                .count();
                      ^
13 个错误
=== END COMPILE LOG ===*/
