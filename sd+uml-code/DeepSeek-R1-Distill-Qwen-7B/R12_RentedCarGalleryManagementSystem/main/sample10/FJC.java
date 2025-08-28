package com.example.store;

import java.util.*;

 class Store {
    private final List<Car> cars = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();
    private final List<OverdueNotice> notices = new ArrayList<>();

    public Store() {
        // Initialize any default values if needed
    }

    /**
     * @inheritDoc
     */
    @Override
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!isCarRented(car)) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, Comparator.comparingDouble(c -> c.getDailyPrice()));
        return availableCars;
    }

    /**
     * @inheritDoc
     */
    @Override
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTotalPrice();
        }
        return total;
    }

    /**
     * @inheritDoc
     */
    @Override
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (isRentalOverdue(rental, currentDate)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers;
    }

    /**
     * @inheritDoc
     */
    @Override
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Car car : cars) {
            sum += car.getDailyPrice();
        }
        return sum / cars.size();
    }

    /**
     * @inheritDoc
     */
    @Override
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            if (countMap.containsKey(customer)) {
                countMap.put(customer, countMap.get(customer) + 1);
            } else {
                countMap.put(customer, 1);
            }
        }
        return countMap;
    }

    private boolean isCarRented(Car car) {
        for (Rental rental : rentals) {
            if (rental.getCar().equals(car)) {
                return true;
            }
        }
        return false;
    }

    private boolean isRentalOverdue(Rental rental, Date currentDate) {
        if (rental.getBackDate() == null) {
            return currentDate > rental.getDueDate();
        }
        return currentDate > rental.getBackDate();
    }
}

class Car {
    private final String plate;
    private final String model;
    private final double dailyPrice;

    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    @Override
    public String getPlate() {
        return plate;
    }

    @Override
    public void setPlate(String plate) {
        this.plate = plate;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public double getDailyPrice() {
        return dailyPrice;
    }

    @Override
    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
}

class Customer {
    private final String name;
    private final String surname;
    private final String address;
    private String rentedCarPlate;

    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getSurname() {
        return surname;
    }

    @Override
    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    @Override
    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }
}

class Rental {
    private final Date rentalDate;
    private final Date dueDate;
    private final Date backDate;
    private final double totalPrice;
    private final String leasingTerms;
    private Car car;
    private Customer customer;

    public Rental(Date rentalDate, Date dueDate, Date backDate, double totalPrice, String leasingTerms, Car car, Customer customer) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.backDate = backDate;
        this.totalPrice = totalPrice;
        thisleasingTerms = leasingTerms;
        this.car = car;
        this.customer = customer;
    }

    @Override
    public Date getRentalDate() {
        return rentalDate;
    }

    @Override
    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    @Override
    public Date getDueDate() {
        return dueDate;
    }

    @Override
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public Date getBackDate() {
        return backDate;
    }

    @Override
    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    @Override
    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String getLeasingTerms() {
        return leasingTerms;
    }

    @Override
    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }
}

class OverdueNotice {
    private Customer customer;

    public OverdueNotice(Customer customer) {
        this.customer = customer;
    }

    @Override
    public void sendNoticeTo(Customer customer) {
        this.customer = customer;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:17: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:32: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:44: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:49: 错误: 找不到符号
                overdueCustomers.add(rental.getCustomer());
                                           ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:58: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:73: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:77: 错误: 找不到符号
            Customer customer = rental.getCustomer();
                                      ^
  符号:   方法 getCustomer()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:89: 错误: 找不到符号
            if (rental.getCar().equals(car)) {
                      ^
  符号:   方法 getCar()
  位置: 类型为Rental的变量 rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:98: 错误: 二元运算符 '>' 的操作数类型错误
            return currentDate > rental.getDueDate();
                               ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:100: 错误: 二元运算符 '>' 的操作数类型错误
        return currentDate > rental.getBackDate();
                           ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:115: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:120: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:122: 错误: 无法为 final 变量 plate 分配值
        this.plate = plate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:125: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:130: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:132: 错误: 无法为 final 变量 model 分配值
        this.model = model;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:135: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:140: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:142: 错误: 无法为 final 变量 dailyPrice 分配值
        this.dailyPrice = dailyPrice;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:214: 错误: 找不到符号
        thisleasingTerms = leasingTerms;
        ^
  符号:   变量 thisleasingTerms
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:219: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:224: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:226: 错误: 无法为 final 变量 rentalDate 分配值
        this.rentalDate = rentalDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:229: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:234: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:236: 错误: 无法为 final 变量 dueDate 分配值
        this.dueDate = dueDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:239: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:244: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:246: 错误: 无法为 final 变量 backDate 分配值
        this.backDate = backDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:249: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:254: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:256: 错误: 无法为 final 变量 totalPrice 分配值
        this.totalPrice = totalPrice;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:259: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:264: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:266: 错误: 无法为 final 变量 leasingTerms 分配值
        this.leasingTerms = leasingTerms;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:277: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:159: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:164: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:166: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:169: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:174: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:176: 错误: 无法为 final 变量 surname 分配值
        this.surname = surname;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:179: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:184: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:186: 错误: 无法为 final 变量 address 分配值
        this.address = address;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:189: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:194: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
47 个错误
=== END COMPILE LOG ===*/
