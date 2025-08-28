package ofds.model;

import java.util.*;

 class Company {
    private String name;
    private List<Employee> fullTimeEmployees;
    private List<Employee> partTimeEmployees;
    private List<OwnedVehicle> ownedVehicles;
    private List<RentedVehicle> rentedVehicles;
    private Set<Employee> currentDrivers;

    public Company(String name) {
        this.name = name;
        this.fullTimeEmployees = new ArrayList<>();
        this.partTimeEmployees = new ArrayList<>();
        this.ownedVehicles = new ArrayList<>();
        this.rentedVehicles = new ArrayList<>();
        this.currentDrivers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFullTimeEmployeeCount() {
        return this.fullTimeEmployees.size();
    }

    public void setFullTimeEmployeeCount(int count) {
        this.fullTimeEmployees.clear();
        if (count > 0) {
            for (int i = 0; i < count; i++) {
                if (i < this.fullTimeEmployees.size()) {
                    this.fullTimeEmployees.set(i, new Employee());
                }
            }
        }
    }

    public List<Employee> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> numbers = new ArrayList<>();
        for (Employee employee : this.currentDrivers) {
            if (employee.getType() == EmployeeType.PART_TIME) {
                Vehicle vehicle = employee.getVehicle();
                if (vehicle != null) {
                    numbers.add(vehicle.getRegistrationNumber());
                }
            }
        }
        return numbers;
    }

    public int getRentedVehicleCount() {
        return this.rentedVehicles.size();
    }

    public void setRentedVehicleCount(int count) {
        this.rentedVehicles.clear();
        if (count > 0) {
            for (int i = 0; i < count; i++) {
                if (i < this.rentedVehicles.size()) {
                    this.rentedVehicles.set(i, new RentedVehicle());
                }
            }
        }
    }

    public List<String> getCurrentDriversNames() {
        List<String> names = new ArrayList<>();
        for (Employee employee : this.currentDrivers) {
            names.add(employee.getName());
        }
        return names;
    }

    public void setCurrentDriver(Employee employee) {
        if (this.currentDrivers.contains(employee)) {
            this.currentDrivers.remove(employee);
        }
        this.currentDrivers.add(employee);
    }
}

 enum EmployeeType {
    PART_TIME("part-time"),
    FULL_TIME("full-time");

    private String typeName;

    private EmployeeType(String type) {
        this.typeName = type;
    }

    public String getTypeName() {
        return typeName;
    }
}

 interface Vehicle {
    String getRegistrationNumber();
    void setRegistrationNumber(String registrationNumber);
}

public abstract class Vehicle implements Serializable {
    private String registrationNumber;

    public Vehicle() {
        this.registrationNumber = "";
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setCurrentDriver(Employee employee) {
        if (employee != null && !employee.getType() == EmployeeType.PART_TIME) {
            if (currentDriver != null) {
                currentDriver.remove();
            }
            currentDriver = employee;
        }
    }

    public Employee getCurrentDriver() {
        return currentDriver;
    }

    private Employee currentDriver;
}

 class OwnedVehicle extends Vehicle {
    private final Company company;

    public OwnedVehicle(String registrationNumber, Company company) {
        super(registrationNumber);
        this.company = company;
    }

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public void setRegistrationNumber(String registrationNumber) {
        super.setRegistrationNumber(registrationNumber);
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Co company) {
        this.company = co;
    }
}

 class RentedVehicle extends Vehicle {
    private final String renter;

    public RentedVehicle(String registrationNumber, String renter) {
        super(registrationNumber);
        this.renter = renter;
    }

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public void setRegistrationNumber(String registrationNumber) {
        super.setRegistrationNumber(registrationNumber);
    }

    public String getRenter() {
        return renter;
    }

    public void setRenter(String renter) {
        this.renter = renter;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:00:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:109: 错误: 类 Vehicle 是公共的, 应在名为 Vehicle.java 的文件中声明
public abstract class Vehicle implements Serializable {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:7: 错误: 找不到符号
    private List<Employee> fullTimeEmployees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:8: 错误: 找不到符号
    private List<Employee> partTimeEmployees;
                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:140: 错误: 此处不需要接口
 class OwnedVehicle extends Vehicle {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:167: 错误: 此处不需要接口
 class RentedVehicle extends Vehicle {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:11: 错误: 找不到符号
    private Set<Employee> currentDrivers;
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:45: 错误: 找不到符号
    public List<Employee> getPartTimeDriverVehicleRegistrationNumbers() {
                ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:81: 错误: 找不到符号
    public void setCurrentDriver(Employee employee) {
                                 ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:162: 错误: 找不到符号
    public void setCompany(Co company) {
                           ^
  符号:   类 Co
  位置: 类 OwnedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:39: 错误: 找不到符号
                    this.fullTimeEmployees.set(i, new Employee());
                                                      ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:47: 错误: 找不到符号
        for (Employee employee : this.currentDrivers) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:67: 错误: 无法将类 RentedVehicle中的构造器 RentedVehicle应用到给定类型;
                    this.rentedVehicles.set(i, new RentedVehicle());
                                               ^
  需要: String,String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:75: 错误: 找不到符号
        for (Employee employee : this.currentDrivers) {
             ^
  符号:   类 Employee
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:148: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:150: 错误: 找不到符号
        return registrationNumber;
               ^
  符号:   变量 registrationNumber
  位置: 类 OwnedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:153: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:155: 错误: 找不到符号
        super.setRegistrationNumber(registrationNumber);
        ^
  符号:   变量 super
  位置: 类 OwnedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:163: 错误: 无法为 final 变量 company 分配值
        this.company = co;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:163: 错误: 找不到符号
        this.company = co;
                       ^
  符号:   变量 co
  位置: 类 OwnedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:175: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:177: 错误: 找不到符号
        return registrationNumber;
               ^
  符号:   变量 registrationNumber
  位置: 类 RentedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:180: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:182: 错误: 找不到符号
        super.setRegistrationNumber(registrationNumber);
        ^
  符号:   变量 super
  位置: 类 RentedVehicle
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample6\src\FJC.java:190: 错误: 无法为 final 变量 renter 分配值
        this.renter = renter;
            ^
24 个错误
=== END COMPILE LOG ===*/
