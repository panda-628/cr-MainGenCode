package com.example;

import java.util.*;

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!isCarRented(car)) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    private boolean isCarRented(Car car) {
        for ( Rental rental : rentals) {
            if (car.getPlate().equals(rental.getCar().getPlate())) {
                return true;
            }
        }
        return false;
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for ( Rental rental : rentals) {
            total += rental.getTotalPrice();
        }
        return total;
    }

    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> customers = new ArrayList<>();
        for (Customer customer : getCustomers()) {
            if (hasOverdueRental(customer, currentDate)) {
                customers.add(customer);
            }
        }
        return customers;
    }

    private boolean hasOverdueRental(Customer customer, Date currentDate) {
        for ( Rental rental : customer.getRentals()) {
            if (rental.getDueDate() != null && 
                currentDate > (rental.getDueDate() && 
                (currentDate.compareTo(rental.getDueDate()) > 0 ||
                (currentDate.equals(rental.getDueDate()) && 
                rental.getBackDate() == null)))) {
                return true;
            }
        }
        return false;
    }

    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Car car : cars) {
            total += car.getDailyPrice();
        }
        return total / cars.size();
    }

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

    public List<Customer> getCustomers() {
        return new ArrayList<>(new ArrayList<>());
    }
}

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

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
    private String rentedCarPlate;

    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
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

    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }
}

 class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;

    public Rental(Date rentalDate, Date dueDate, Date backDate, double totalPrice, String leasingTerms) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.backDate = backDate;
        this.totalPrice = totalPrice;
        thisleasingTerms = leasingTerms;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getLeasingTerms() {
        return leasingTerms;
    }

    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}

 class OverdueNotice {
    public Customer customer;

    public OverdueNotice(Customer customer) {
        this.customer = customer;
    }

    public void sendNoticeTo(Customer customer) {
        this.customer = customer;
    }
}

@Override
 class DefaultDateTime {
    private static final String NULL = "null";

    private Date date;

    public DefaultDateTime(String date) {
        this.date = date.equals(NULL) ? null : new Date(date);
    }

    public static Date parse(String date) {
        return date.equals(NULL) ? null : new Date(date);
    }

    public String toString() {
        return date == null ? "null" : date.toString();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:255: 错误: 批注接口不适用于此类型的声明
@Override
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:48: 错误: 找不到符号
        for ( Rental rental : customer.getRentals()) {
                                      ^
  符号:   方法 getRentals()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:50: 错误: 二元运算符 '&&' 的操作数类型错误
                currentDate > (rental.getDueDate() && 
                                                   ^
  第一个类型:  Date
  第二个类型: boolean
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:183: 错误: 找不到符号
        thisleasingTerms = leasingTerms;
        ^
  符号:   变量 thisleasingTerms
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:227: 错误: 找不到符号
        return customer;
               ^
  符号:   变量 customer
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:231: 错误: 找不到符号
        this.customer = customer;
            ^
  符号: 变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:235: 错误: 找不到符号
        return car;
               ^
  符号:   变量 car
  位置: 类 Rental
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java:239: 错误: 找不到符号
        this.car = car;
            ^
  符号: 变量 car
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample8\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
8 个错误
=== END COMPILE LOG ===*/
