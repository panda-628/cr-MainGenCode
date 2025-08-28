import java.util.*;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

public Car() {
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private Car rentedCar;

public Customer() {
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Car getRentedCar() {
        return rentedCar;
    }

    public void setRentedCar(Car car) {
        this.rentedCar = car;
    }
}

 class Store {
    private List<Car> availableCarsList;
    private Map<Customer, Car> customerCarMap;

    public Store() {
        this.availableCarsList = new ArrayList<>();
        this.customerCarMap = new HashMap<>();
    }

    public void addCar(Car car) {
        availableCarsList.add(car);
        customerCarMap.put(new Customer(car.getName(), car.surname(), car.getAddress), car);
    }

    public void markCarAsRented(Customer customer, Car car) {
        customerCarMap.put(customer, car);
        availableCarsList.remove(car);
    }

    public void returnCar(Customer customer, Car car) {
        customerCarMap.remove(customer);
        availableCarsList.add(car);
    }

    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : availableCarsList) {
            if (car.getRentedCar() == null) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, Comparator.comparingDouble(c -> c.dailyPrice));
        return availableCars;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Car car : availableCarsList) {
            if (car.getRentedCar() != null) {
                total += car.getRentedCar().getDailyPrice();
            }
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Customer customer : customerCarMap.keySet()) {
            Car car = customerCarMap.get(customer);
            if (car == null) {
                continue;
            }
            if (car.getRentedCar() == null) {
                overdueCustomers.add(customer);
                continue;
            }
            Car rental = car.getRentedCar();
            if (rental.getBackDate() == null) {
                if (currentDate() > parseToTimestamp(rental.getDueDate())) {
                    overdueCustomers.add(customer);
                }
            }
        }
        return overdueCustomers;
    }

    public double computeAverageDailyPrice() {
        if (availableCarsList.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Car car : availableCarsList) {
            sum += car.getDailyPrice();
        }
        return sum / availableCarsList.size();
    }

    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Customer customer : customerCarMap.keySet()) {
            Integer count = countMap.get(customer);
            if (count == null) {
                count = 1;
                countMap.put(customer, count);
            } else {
                countMap.put(customer, count + 1);
            }
        }
        return countMap;
    }

    private static java.util.Date parseToTimestamp(String date) {
        if (date == null) {
            return null;
        }
        java.util.Date dateObj = java.util.Date.parse(date);
        if (dateObj == null) {
            return null;
        }
        return java.util.Date.getTime(dateObj);
    }

    private static java.util.Date parseToTimestamp(String date) {
        if (date == null) {
            return null;
        }
        java.util.Date dateObj = java.util.Date.parse(date);
        if (dateObj == null) {
            return null;
        }
        return java.util.Date.getTime(dateObj);
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:186: 错误: 已在类 Store中定义了方法 parseToTimestamp(String)
    private static java.util.Date parseToTimestamp(String date) {
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:95: 错误: 找不到符号
        customerCarMap.put(new Customer(car.getName(), car.surname(), car.getAddress), car);
                                                                         ^
  符号:   变量 getAddress
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:95: 错误: 找不到符号
        customerCarMap.put(new Customer(car.getName(), car.surname(), car.getAddress), car);
                                           ^
  符号:   方法 getName()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:95: 错误: 找不到符号
        customerCarMap.put(new Customer(car.getName(), car.surname(), car.getAddress), car);
                                                          ^
  符号:   方法 surname()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:111: 错误: 找不到符号
            if (car.getRentedCar() == null) {
                   ^
  符号:   方法 getRentedCar()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:115: 错误: dailyPrice 在 Car 中是 private 访问控制
        Collections.sort(availableCars, Comparator.comparingDouble(c -> c.dailyPrice));
                                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:122: 错误: 找不到符号
            if (car.getRentedCar() != null) {
                   ^
  符号:   方法 getRentedCar()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:123: 错误: 找不到符号
                total += car.getRentedCar().getDailyPrice();
                            ^
  符号:   方法 getRentedCar()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:136: 错误: 找不到符号
            if (car.getRentedCar() == null) {
                   ^
  符号:   方法 getRentedCar()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:140: 错误: 找不到符号
            Car rental = car.getRentedCar();
                            ^
  符号:   方法 getRentedCar()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:141: 错误: 找不到符号
            if (rental.getBackDate() == null) {
                      ^
  符号:   方法 getBackDate()
  位置: 类型为Car的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:142: 错误: 找不到符号
                if (currentDate() > parseToTimestamp(rental.getDueDate())) {
                    ^
  符号:   方法 currentDate()
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:142: 错误: 找不到符号
                if (currentDate() > parseToTimestamp(rental.getDueDate())) {
                                                           ^
  符号:   方法 getDueDate()
  位置: 类型为Car的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:179: 错误: 不兼容的类型: long无法转换为Date
        java.util.Date dateObj = java.util.Date.parse(date);
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:183: 错误: 无法将类 Date中的方法 getTime应用到给定类型;
        return java.util.Date.getTime(dateObj);
                             ^
  需要: 没有参数
  找到:    Date
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:190: 错误: 不兼容的类型: long无法转换为Date
        java.util.Date dateObj = java.util.Date.parse(date);
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:194: 错误: 无法将类 Date中的方法 getTime应用到给定类型;
        return java.util.Date.getTime(dateObj);
                             ^
  需要: 没有参数
  找到:    Date
  原因: 实际参数列表和形式参数列表长度不同
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
17 个错误
=== END COMPILE LOG ===*/
