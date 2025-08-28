import java.util.ArrayList;
import java.util.List;

 class Company {
    private String name;
    private List<Employee> employees;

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

    public int getFullTimeEmployeeCount() {
        int count = 0;
        for (Employee e : getEmployees()) {
            if (e.isFullTime) {
                count++;
            }
        }
        return count;
    }

    public List<String> getVehiclesDrivenByPartTime() {
        List<String> result = new ArrayList<>();
        for (Employee e : getEmployees()) {
            if (e.isPartTime()) {
                for (Vehicle v : e.getDrives()) {
                    result.add(v.getRegistration());
                }
            }
        }
        return result;
    }

    public int getRentedVehicleCount() {
        int count = 0;
        for (Vehicle v : getVehicles()) {
            if (v.getType().equals("rented")) {
                count++;
            }
        }
        return count;
    }

    public List<String> getDrivingEmployees() {
        List<String> result = new ArrayList<>();
        for (Employee e : getEmployees()) {
            if (!e.getDrives().isEmpty()) {
                result.add(e.getName());
            }
        }
        return result;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }
}

 class Employee {
    private String name;
    private boolean isFullTime;
    private List<Vehicle> drives;

public Employee() {
        this.isFullTime = false;
    }
    public Employee(String name) {
        this.name = name;
        this.isFullTime = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setIsFullTime(boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    public List<Vehicle> getDrives() {
        return drives;
    }

    public void setDrives(List<Vehicle> drives) {
        this.drives = drives;
    }

    public int getParttimeCount() {
        int count = 0;
        for (Employee e : getEmployees()) {
            if (e.isPartTime()) {
                count++;
            }
        }
        return count;
    }

    public List<String> getAllDrives() {
        List<String> result = new ArrayList<>();
        for (Vehicle v : getDrives()) {
            result.add(v.getRegistration());
        }
        return result;
    }

    public List<String> getDrivingEmployees() {
        List<String> result = new ArrayList<>();
        for (Vehicle v : getDrives()) {
            if (!v.getDriver().getDrives().isEmpty()) {
                result.add(v.getDriver().getName());
            }
        }
        return result;
    }
}

 class Vehicle {
    private String regNumber;
    private String type;
    private Employee driver;

public Vehicle() {
    }
    public Vehicle(String regNumber, String type, Employee driver) {
        this.regNumber = regNumber;
        this.type = type;
        this.driver = driver;
    }

    public String getRegistration() {
        return regNumber;
    }

    public String getType() {
        return type;
    }

    public void setRegistration(String regNumber) {
        this.regNumber = regNumber;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDriver(Employee driver) {
        this.driver = driver;
        if (driver != null) {
            driver.setCompany(this);
        }
    }

    public String getDriverName() {
        return driver != null ? driver.getName() : "";
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:14:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:31: 错误: isFullTime 在 Employee 中是 private 访问控制
            if (e.isFullTime) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:41: 错误: 找不到符号
            if (e.isPartTime()) {
                 ^
  符号:   方法 isPartTime()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:52: 错误: 找不到符号
        for (Vehicle v : getVehicles()) {
                         ^
  符号:   方法 getVehicles()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:71: 错误: 找不到符号
        this.vehicles = vehicles;
            ^
  符号: 变量 vehicles
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:75: 错误: 找不到符号
        vehicles.add(vehicle);
        ^
  符号:   变量 vehicles
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:115: 错误: 找不到符号
        for (Employee e : getEmployees()) {
                          ^
  符号:   方法 getEmployees()
  位置: 类 Employee
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:116: 错误: 找不到符号
            if (e.isPartTime()) {
                 ^
  符号:   方法 isPartTime()
  位置: 类型为Employee的变量 e
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:134: 错误: 找不到符号
            if (!v.getDriver().getDrives().isEmpty()) {
                  ^
  符号:   方法 getDriver()
  位置: 类型为Vehicle的变量 v
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:135: 错误: 找不到符号
                result.add(v.getDriver().getName());
                            ^
  符号:   方法 getDriver()
  位置: 类型为Vehicle的变量 v
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample4\src\FJC.java:172: 错误: 找不到符号
            driver.setCompany(this);
                  ^
  符号:   方法 setCompany(Vehicle)
  位置: 类型为Employee的变量 driver
10 个错误
=== END COMPILE LOG ===*/
