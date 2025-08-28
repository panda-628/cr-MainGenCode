import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean status;
    private int daysRented;
    private String backDate;

public Car() {
        this.status = true;
        this.daysRented = 0;
    }
    public Car(String plate, String model, double dailyPrice, String backDate) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.backDate = backDate;
        this.status = true;
        this.daysRented = 0;
    }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }

    public boolean getStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    public int getDaysRented() { return daysRented; }
    public void setDaysRented(int daysRented) { this.daysRented = daysRented; }

    public String getBackDate() { return backDate; }
    public void setBackDate(String backDate) { this.backDate = backDate; }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private java.util.Set<Car> carsRented;

public Customer() {
        this.carsRented = new java.util.HashSet<Car>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.carsRented = new java.util.HashSet<Car>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public java.util.Set<Car> getCarsRented() { return carsRented; }
    public void setCarsRented(java.util.Set<Car> carsRented) { this.carsRented = carsRented; }

    public int getTotalRentedCars() {
        if (this.carsRented == null) {
            return 0;
        }
        return this.carsRented.size();
    }
}

 class Store {
    private java.util.List<Car> cars;
    private java.util.Map<String, java.util.Set<Car>> customers;

    public Store() {
        this.cars = new java.util.ArrayList<>();
        this.customers = new java.util.HashMap<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getName(), customer.carsRented);
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public void removeCustomer(Customer customer) {
        if (customers.containsKey(customer.getName())) {
            customers.remove(customer.getName());
        }
    }

    public java.util.List<Car> identifyAvailableCars() {
        java.util.List<Car> availableCars = new java.util.ArrayList<>();
        for (Car car : cars) {
            if (car.getStatus() == true) {
                availableCars.add(car);
            }
        }
        java.util.Collections.sort(availableCars, java.util.Comparator.comparingDouble((Car c) -> c.getDailyPrice()).order(java.util.Comparator.naturalOrder()));
        return availableCars;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Car car : cars) {
            total += car.getDailyPrice() * car.getDaysRented();
        }
        return total;
    }

    public java.util.List<Customer> listOverdueCustomers() {
        java.util.List<Customer> overdue = new java.util.ArrayList<>();
        java.util.Date today = new java.util.Date();
        java.util.Date dueDate;

        for (Customer customer : customers.values()) {
            for (Car car : customer.getCarsRented()) {
                if (car.getBackDate() == null) {
                    dueDate = today.getTime() - 30 * 24 * 60 * 60 * 1000;
                    java.util.Date currentDate = today;
                    if (currentDate.getTime() > dueDate.getTime()) {
                        overdue.add(customer);
                        break;
                    }
                }
            }
        }
        return overdue;
    }

    public double averageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Car car : cars) {
            sum += car.getDailyPrice();
        }
        return sum / cars.size();
    }

    public java.util.Map<String, Integer> countCarsPerCustomer() {
        java.util.HashMap<String, Integer> countMap = new java.util.HashMap<>();
        for (Customer customer : customers.values()) {
            int count = customer.getTotalRentedCars();
            String name = customer.getName();
            if (countMap.containsKey(name)) {
                countMap.put(name, count + 1);
            } else {
                countMap.put(name, count);
            }
        }
        return countMap;
    }

    public java.util.Date getCurrentDate() {
        java.util.Date date = new java.util.Date();
        return date;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample5\src\FJC.java:89: 错误: carsRented 在 Customer 中是 private 访问控制
        customers.put(customer.getName(), customer.carsRented);
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample5\src\FJC.java:109: 错误: 找不到符号
        java.util.Collections.sort(availableCars, java.util.Comparator.comparingDouble((Car c) -> c.getDailyPrice()).order(java.util.Comparator.naturalOrder()));
                                                                                                                    ^
  符号:   方法 order(Comparator<T>)
  位置: 接口 Comparator<Car>
  其中, T是类型变量:
    T扩展Comparable<? super T>
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample5\src\FJC.java:126: 错误: 不兼容的类型: Set<Car>无法转换为Customer
        for (Customer customer : customers.values()) {
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample5\src\FJC.java:129: 错误: 不兼容的类型: long无法转换为Date
                    dueDate = today.getTime() - 30 * 24 * 60 * 60 * 1000;
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample5\src\FJC.java:154: 错误: 不兼容的类型: Set<Car>无法转换为Customer
        for (Customer customer : customers.values()) {
                                                 ^
5 个错误
=== END COMPILE LOG ===*/
