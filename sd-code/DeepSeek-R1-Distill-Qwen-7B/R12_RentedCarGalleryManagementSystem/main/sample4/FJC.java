import java.util.*;

 class Store {
    private final Map<String, Car> carMap;
    private final Set<String> activeCarIds;
    private final Map<Customer, List<Car>> customerRentedCars;

    public Store() {
        carMap = new HashMap<>();
        activeCarIds = new HashSet<>();
        customerRentedCars = new HashMap<>();
    }

    public void addCar(String id, String plate, String model, double dailyPrice) {
        Car car = new Car(id, plate, model, dailyPrice);
        carMap.put(id, car);
        activeCarIds.add(id);
    }

    public void markCarAsRented(String id) {
        Car car = carMap.get(id);
        if (car != null) {
            activeCarIds.remove(id);
            customerRentedCars.putIfAbsent(car.getName(), new ArrayList<>());
            customerRentedCars.get(car.getName()).add(car);
        }
    }

    public void returnCar(String id) {
        Car car = carMap.get(id);
        if (car != null) {
            activeCarIds.add(id);
            customerRentedCars.get(car.getName()).remove(car);
        }
    }

    public List<Car> identifyAvailableCars() {
        List<String> availableIds = new ArrayList<>();
        for (String id : carMap.keySet()) {
            if (!activeCarIds.contains(id)) {
                availableIds.add(id);
            }
        }
        List<Car> availableCars = availableIds.stream()
            .map(id -> carMap.get(id))
            .sorted(Comparator.comparing(car -> car.dailyPrice))
            .collect(Collectors.toList());
        return availableCars;
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (String id : activeCarIds) {
            total += carMap.get(id).dailyPrice;
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Customer customer : customerRentedCars.keySet()) {
            for (Car car : customerRentedCars.get(customer)) {
                if (car.getBackDate() == null || car.getBackDate() <= System.currentTimeMillis()) {
                    overdue.add(customer);
                    break;
                }
            }
        }
        return overdue;
    }

    public double determineAverageDailyPrice() {
        if (activeCarIds.size() == 0) {
            return 0.0;
        }
        double sum = 0;
        for (String id : activeCarIds) {
            sum += carMap.get(id).dailyPrice;
        }
        return sum / activeCarIds.size();
    }

    public Map<String, Integer> countRentedCarsPerCustomer() {
        Map<String, Integer> countMap = new HashMap<>();
        for (Customer customer : customerRentedCars.keySet()) {
            int count = customerRentedCars.get(customer).size();
            countMap.put(customer.getName(), count);
        }
        return countMap;
    }

    public String getId(String id) {
        return carMap.get(id) != null ? carMap.get(id).id : null;
    }

    public void setId(String id, String value) {
        carMap.put(id, value);
    }

    public String getPlate(String id) {
        return carMap.get(id) != null ? carMap.get(id).plate : null;
    }

    public void setPlate(String id, String value) {
        carMap.put(id, value);
    }

    public String getModel(String id) {
        return carMap.get(id) != null ? carMap.get(id).model : null;
    }

    public void setModel(String id, String value) {
        carMap.put(id, value);
    }

    public double getDailyPrice(String id) {
        return carMap.get(id) != null ? carMap.get(id).dailyPrice : 0.0;
    }

    public void setDailyPrice(String id, double price) {
        carMap.put(id, price);
    }

    public boolean isRented(String id) {
        return carMap.get(id) != null && carMap.get(id).isRented;
    }

    public void setIsRented(String id, boolean isRented) {
        Car car = carMap.get(id);
        if (car != null) {
            car.isRented = isRented;
        }
    }

    public String getBackDate(String id) {
        return carMap.get(id) != null ? carMap.get(id).backDate : null;
    }

    public void setBackDate(String id, String date) {
        carMap.put(id, date);
    }
}

 class Car {
    private final String id;
    private final String plate;
    private final String model;
    private double dailyPrice;
    private boolean isRented;

public Car() {
        this.isRented = false;
    }
    public Car(String id, String plate, String model, double dailyPrice) {
        this.id = id;
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.isRented = false;
    }

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getPlate() { return plate; }

    public void setPlate(String plate) { this.plate = plate; }

    public String getModel() { return model; }

    public void setModel(String model) { this.model = model; }

    public double getDailyPrice() { return dailyPrice; }

    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }

    public boolean isRented() { return isRented; }

    public void setIsRented(boolean isRented) { this.isRented = isRented; }

    public String getBackDate() { return null; }

    public void setBackDate(String date) { this.backDate = date; }
}

 class Customer {
    private final String name;
    private final String surname;
    private final String address;
    private List<Car> rentedCars;

public Customer() {
        this.rentedCars = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCars = new ArrayList<>();
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }

    public void setSurname(String surname) { this.surname = surname; }

    public String getAddress() { return address; }

    public void setAddress(String address) { this.address = address; }

    public List<Car> getRentedCars() { return rentedCars; }

    public void addRentedCar(Car car) { this.rentedCars.add(car); }

    public void removeRentedCar(Car car) { this.rentedCars.remove(car); }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:24: 错误: 找不到符号
            customerRentedCars.putIfAbsent(car.getName(), new ArrayList<>());
                                              ^
  符号:   方法 getName()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:25: 错误: 找不到符号
            customerRentedCars.get(car.getName()).add(car);
                                      ^
  符号:   方法 getName()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:33: 错误: 找不到符号
            customerRentedCars.get(car.getName()).remove(car);
                                      ^
  符号:   方法 getName()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:46: 错误: dailyPrice 在 Car 中是 private 访问控制
            .sorted(Comparator.comparing(car -> car.dailyPrice))
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:47: 错误: 找不到符号
            .collect(Collectors.toList());
                     ^
  符号:   变量 Collectors
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:54: 错误: dailyPrice 在 Car 中是 private 访问控制
            total += carMap.get(id).dailyPrice;
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:63: 错误: 二元运算符 '<=' 的操作数类型错误
                if (car.getBackDate() == null || car.getBackDate() <= System.currentTimeMillis()) {
                                                                   ^
  第一个类型:  String
  第二个类型: long
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:78: 错误: dailyPrice 在 Car 中是 private 访问控制
            sum += carMap.get(id).dailyPrice;
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:93: 错误: id 在 Car 中是 private 访问控制
        return carMap.get(id) != null ? carMap.get(id).id : null;
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:97: 错误: 不兼容的类型: String无法转换为Car
        carMap.put(id, value);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:101: 错误: plate 在 Car 中是 private 访问控制
        return carMap.get(id) != null ? carMap.get(id).plate : null;
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:105: 错误: 不兼容的类型: String无法转换为Car
        carMap.put(id, value);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:109: 错误: model 在 Car 中是 private 访问控制
        return carMap.get(id) != null ? carMap.get(id).model : null;
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:113: 错误: 不兼容的类型: String无法转换为Car
        carMap.put(id, value);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:117: 错误: dailyPrice 在 Car 中是 private 访问控制
        return carMap.get(id) != null ? carMap.get(id).dailyPrice : 0.0;
                                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:121: 错误: 不兼容的类型: double无法转换为Car
        carMap.put(id, price);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:125: 错误: isRented 在 Car 中是 private 访问控制
        return carMap.get(id) != null && carMap.get(id).isRented;
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:131: 错误: isRented 在 Car 中是 private 访问控制
            car.isRented = isRented;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:136: 错误: 找不到符号
        return carMap.get(id) != null ? carMap.get(id).backDate : null;
                                                      ^
  符号:   变量 backDate
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:140: 错误: 不兼容的类型: String无法转换为Car
        carMap.put(id, date);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:161: 错误: 无法为 final 变量 id 分配值
    public void setId(String id) { this.id = id; }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:165: 错误: 无法为 final 变量 plate 分配值
    public void setPlate(String plate) { this.plate = plate; }
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:169: 错误: 无法为 final 变量 model 分配值
    public void setModel(String model) { this.model = model; }
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:181: 错误: 找不到符号
    public void setBackDate(String date) { this.backDate = date; }
                                               ^
  符号: 变量 backDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:199: 错误: 无法为 final 变量 name 分配值
    public void setName(String name) { this.name = name; }
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:203: 错误: 无法为 final 变量 surname 分配值
    public void setSurname(String surname) { this.surname = surname; }
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample4\src\FJC.java:207: 错误: 无法为 final 变量 address 分配值
    public void setAddress(String address) { this.address = address; }
                                                 ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
27 个错误
=== END COMPILE LOG ===*/
