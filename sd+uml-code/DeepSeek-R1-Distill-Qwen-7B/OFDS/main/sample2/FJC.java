import java.util.ArrayList;
import java.util.List;
import java.util.Set;

abstract class Company {
    private String name;
    private List<Employee> fullTimeEmployees;
    private List<Employee> partTimeEmployees;
    private List<Vehicle> currentDrivers;
    private Set<String> currentDriverNames;

    public Company(String name) {
        setName(name);
    }

    private void setName(String name) {
        this.name = name;
    }

    public List<Employee> getFullTimeEmployees() {
        return fullTimeEmployees;
    }

    public List<Employee> getPartTimeEmployees() {
        return partTimeEmployees;
    }

    public List<Vehicle> getOwnedVehicles() {
        return ownedVehicles;
    }

    public List<Vehicle> getRentedVehicles() {
        return rentedVehicles;
    }

    public int getFullTimeEmployeeCount() {
        return fullTimeEmployees.size();
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> numbers = new ArrayList<>();
        for (Employee e : partTimeEmployees) {
            for (Vehicle v : e.currentVehicles) {
                numbers.add(v.getRegistrationNumber());
            }
        }
        return numbers;
    }

    public int getRentedVehicleCount() {
        return rentedVehicles.size();
    }

    public List<String> getCurrentDriverNames() {
        List<String> names = new ArrayList<>();
        names.addAll(currentDriverNames);
        return names;
    }

    protected void addEmployeeToCurrentDrivers(Employee employee) {
        if (!currentDriverNames.contains(employee.getName())) {
            currentDriverNames.add(employee.getName());
        }
    }
}

class Employee extends AbstractEmployee {
    private String name;
    private EmployeeType type;
    private List<Vehicle> currentVehicles;

    public Employee(String name, EmployeeType type) {
        setName(name);
        setType(type);
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setType(EmployeeType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    public void setCurrentVehicles(List<Vehicle> currentVehicles) {
        this.currentVehicles = currentVehicles;
        addEmployeeToCurrentDrivers(getName());
    }

    public List<Vehicle> getCurrentVehicles() {
        return currentVehicles;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public EmployeeType getType() {
        return type;
    }
}

class Vehicle extends AbstractVehicle {
    private String registrationNumber;

    public Vehicle(String registrationNumber) {
        setName(registrationNumber);
        this.registrationNumber = registrationNumber;
    }

    private void setName(String name) {
        this.name = name;
    }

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

    public Set<String> getDriverNames() {
        return new HashSet<>(Arrays.asList(currentDriver.getName()));
    }

    public String getDriverRegistrationNumbers() {
        return currentDriver != null ? currentDriver.getRegistrationNumber() : "";
    }
}

class RentedVehicle extends Vehicle {
    public RentedVehicle(String registrationNumber, boolean isRented) {
        super(registrationNumber);
        this.isRented = isRented;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }
}

class OwnedVehicle extends Vehicle {
    public OwnedVehicle(String registrationNumber, boolean isOwned) {
        super(registrationNumber);
        this.isOwned = isOwned;
    }

    public boolean isOwned() {
        return isOwned;
    }

    public void setIsOwned(boolean isOwned) {
        this.isOwned = isOwned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:67: 错误: 找不到符号
class Employee extends AbstractEmployee {
                       ^
  符号: 类 AbstractEmployee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:111: 错误: 找不到符号
class Vehicle extends AbstractVehicle {
                      ^
  符号: 类 AbstractVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:69: 错误: 找不到符号
    private EmployeeType type;
            ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:72: 错误: 找不到符号
    public Employee(String name, EmployeeType type) {
                                 ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:81: 错误: 找不到符号
    private void setType(EmployeeType type) {
                         ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:89: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:102: 错误: 找不到符号
    public void setType(EmployeeType type) {
                        ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:106: 错误: 找不到符号
    public EmployeeType getType() {
           ^
  符号:   类 EmployeeType
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:29: 错误: 找不到符号
        return ownedVehicles;
               ^
  符号:   变量 ownedVehicles
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:33: 错误: 找不到符号
        return rentedVehicles;
               ^
  符号:   变量 rentedVehicles
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:43: 错误: currentVehicles 在 Employee 中是 private 访问控制
            for (Vehicle v : e.currentVehicles) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:51: 错误: 找不到符号
        return rentedVehicles.size();
               ^
  符号:   变量 rentedVehicles
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:95: 错误: 找不到符号
        addEmployeeToCurrentDrivers(getName());
        ^
  符号:   方法 addEmployeeToCurrentDrivers(String)
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:120: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:132: 错误: 找不到符号
        return currentDriver;
               ^
  符号:   变量 currentDriver
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:136: 错误: 找不到符号
        this.currentDriver = driver;
            ^
  符号: 变量 currentDriver
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:140: 错误: 找不到符号
        return new HashSet<>(Arrays.asList(currentDriver.getName()));
                   ^
  符号:   类 HashSet
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:140: 错误: 找不到符号
        return new HashSet<>(Arrays.asList(currentDriver.getName()));
                             ^
  符号:   变量 Arrays
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:140: 错误: 找不到符号
        return new HashSet<>(Arrays.asList(currentDriver.getName()));
                                           ^
  符号:   变量 currentDriver
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:144: 错误: 找不到符号
        return currentDriver != null ? currentDriver.getRegistrationNumber() : "";
               ^
  符号:   变量 currentDriver
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:144: 错误: 找不到符号
        return currentDriver != null ? currentDriver.getRegistrationNumber() : "";
                                       ^
  符号:   变量 currentDriver
  位置: 类 Vehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:151: 错误: 找不到符号
        this.isRented = isRented;
            ^
  符号: 变量 isRented
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:155: 错误: 找不到符号
        return isRented;
               ^
  符号:   变量 isRented
  位置: 类 RentedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:159: 错误: 找不到符号
        this.isRented = isRented;
            ^
  符号: 变量 isRented
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:166: 错误: 找不到符号
        this.isOwned = isOwned;
            ^
  符号: 变量 isOwned
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:170: 错误: 找不到符号
        return isOwned;
               ^
  符号:   变量 isOwned
  位置: 类 OwnedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample2\src\FJC.java:174: 错误: 找不到符号
        this.isOwned = isOwned;
            ^
  符号: 变量 isOwned
27 个错误
=== END COMPILE LOG ===*/
