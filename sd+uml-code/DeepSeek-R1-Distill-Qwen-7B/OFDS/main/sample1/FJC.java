import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

 enum VehicleType {
    PART_TIME,
    FULL_TIME,
    OWNR,
    RENTED;
}

public abstract class Vehicle {
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        registrationNumber = registrationNumber;
    }
}

 class RentedVehicle extends Vehicle {
    private boolean isRented;

    public RentedVehicle(String registrationNumber) {
        super(registrationNumber);
        this.isRented = false;
    }

    public boolean isRented() {
        return isRented;
    }
}

 class Company {
    private String name;
    private List<Employee> employees;
    private List<Vehicle> vehicles;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setFullTimeEmployeeCount(int count) {
        int current = getFullTimeEmployeeCount();
        if (current == count) {
            return;
        }
        if (count > 0) {
            employees.clear();
            for (int i = 0; i < count; i++) {
                employees.add(new Employee());
            }
        } else {
            employees.clear();
            int removed = 0;
            for (Employee e : employees.reversed()) {
                if (removed >= count) {
                    break;
                }
                e.setType(VehicleType.PART_TIME);
                removed++;
            }
        }
    }

    public int getFullTimeEmployeeCount() {
        return employees.stream()
            .filter(e -> e.getType() == VehicleType.FULL_TIME)
            .count();
    }

    public void setType<Employee>(Employee type) {
        for (Employee e : employees) {
            e.setType(type);
        }
    }

    public Employee getType<Employee>() {
        return employees.stream()
            .findFirst()
            .map(e -> e.getType())
            .orElse(null);
    }

    public void addVehicleDriven(Vehicle vehicle) {
        if (vehicles == null || vehicles.isEmpty()) {
            vehicles.add(vehicle);
        } else {
            vehicles.addLast(vehicle);
        }
    }

    public List<Vehicle> getRentedVehicles() {
        return vehicles.stream()
            .filter(v -> v.isRented)
            .collect(Collectors.toList());
    }

    public void setPartTimeDriverVehicleRegistrationNumbers(List<String> numbers) {
        for (String number : numbers) {
            addVehicleDriven(new RentedVehicle(number));
        }
    }

    public List<String> getPartTimeDriverVehicleRegistrationNumbers() {
        List<String> numbers = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getType() == VehicleType.PART_TIME && !e.getVehiclesDriven().isEmpty()) {
                Vehicle currentDriver = e.getVehiclesDriven().iterator().next();
                numbers.add(currentDriver.getRegistrationNumber());
            }
        }
        return numbers;
    }

    public void setRentedVehicleCount(int count) {
        int current = getRentedVehicleCount();
        if (current == count) {
            return;
        }
        if (count > 0) {
            for (int i = 0; i < count; i++) {
                addVehicleDriven(new RentedVehicle());
            }
        } else {
            int removed = 0;
            for (Vehicle v : vehicles.reversed()) {
                if (removed >= count) {
                    break;
                }
                v = null;
                removed++;
            }
        }
    }

    public int getRentedVehicleCount() {
        return vehicles.stream()
            .filter(v -> v.isRented)
            .count();
    }

    public void setCurrentDriversNames(List<String> names) {
        employees.forEach(e -> {
            if (!e.getVehiclesDriven().isEmpty() && !e.getName().equals(names.get(i))) {
                e.setName(names.get(i));
            }
        });
    }

    public void setCurrentDriversNames(List<String> names) {
        employees.clear();
        for (String name : names) {
            employees.add(new Employee(name));
        }
    }

    public List<String> getCurrentDriversNames() {
        List<String> drivers = new ArrayList<>();
        for (Employee e : employees) {
            if (!e.getVehiclesDriven().isEmpty()) {
                drivers.add(e.getName());
            }
        }
        return drivers;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

 class Employee {
    private String name;
    private EmployeeType type;
    private List<Vehicle> vehiclesDriven;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(EmployeeType type) {
        this.type = type;
    }

    public EmployeeType getType() {
        return type;
    }

    public void addVehicleDriven(Vehicle vehicle) {
        if (vehiclesDriven == null) {
            vehiclesDriven = new ArrayList<>();
        }
        vehiclesDriven.add(vehicle);
    }

    public List<Vehicle> getVehiclesDriven() {
        return vehiclesDriven;
    }

    public void setType<Employee>(EmployeeType type) {
        for (Employee e : employees) {
            e.setType(type);
        }
    }

    public Employee getType<Employee>() {
        return employees.stream()
            .findFirst()
            .map(e -> e.getType())
            .orElse(null);
    }

    public void addVehicleDriven(Vehicle vehicle) {
        if (vehiclesDriven == null) {
            vehiclesDriven = new ArrayList<>();
        }
        vehiclesDriven.add(vehicle);
    }

    public List<Vehicle> getVehiclesDriven() {
        return vehiclesDriven;
    }

    public void setType<Employee>(EmployeeType type) {
        for (Employee e : employees) {
            e.setType(type);
        }
    }

    public Employee getType<Employee>() {
        return employees.stream()
            .findFirst()
            .map(e -> e.getType())
            .orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:01:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:77: 错误: 需要'('
    public void setType<Employee>(Employee type) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:77: 错误: 非法的类型开始
    public void setType<Employee>(Employee type) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:83: 错误: 需要';'
    public Employee getType<Employee>() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:83: 错误: 非法的类型开始
    public Employee getType<Employee>() {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:214: 错误: 需要'('
    public void setType<Employee>(EmployeeType type) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:214: 错误: 非法的类型开始
    public void setType<Employee>(EmployeeType type) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:220: 错误: 需要';'
    public Employee getType<Employee>() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:220: 错误: 非法的类型开始
    public Employee getType<Employee>() {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:238: 错误: 需要'('
    public void setType<Employee>(EmployeeType type) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:238: 错误: 非法的类型开始
    public void setType<Employee>(EmployeeType type) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:244: 错误: 需要';'
    public Employee getType<Employee>() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\OFDS_sample1\src\FJC.java:244: 错误: 非法的类型开始
    public Employee getType<Employee>() {
                                     ^
12 个错误
=== END COMPILE LOG ===*/
