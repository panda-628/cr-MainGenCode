import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

public Car() {
        this.isRented = false;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.isRented = false;
    }

    public String getPlate() {
        return plate;
    }

    public String getModel() {
        return model;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public boolean isRented() {
        return isRented;
    }

    public void markAsRented() {
        isRented = true;
    }

    public void markAsReturned() {
        isRented = false;
    }

    public Map<Car, Integer> getCurrentTransaction() {
        return null;
    }

    public void getCurrentTransaction(Car car, Integer count) {
        markAsRented();
        car.rents.put(car, count);
        car.totalRentedCars += count;
    }

    public void setCurrentTransaction(Car car, Integer count) {
        markAsReturned();
        car.rents.put(car, count);
        car.totalRentedCars -= count;
    }

    public List<Car> getAvailableCars() {
        List<Car> cars = new ArrayList<>();
        for (Car c : carRents.values()) {
            if (!c.isRented()) {
                cars.add(c);
            }
        }
        Collections.sort(cars, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        return cars;
    }

    public double getTotalRentedCars() {
        return totalRentedCars;
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private Map<Car, Integer> carRents = new HashMap<>();
    private int totalRentedCars = 0;

    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    public Map<Car, Integer> getRentedCars() {
        return carRents;
    }

    public void incrementTotalRentedCars() {
        totalRentedCars++;
    }

    public void decrementTotalRentedCars() {
        totalRentedCars--;
    }

    public Map<String, Integer> countRentedPerCustomer() {
        Map<String, Integer> result = new HashMap<>();
        for (Customer customer : getRentedCars().entrySet()) {
            result.put(customer.getName(), customer.getTotalRentedCars());
        }
        return result;
    }

    public List<Car> identifyAvailableCars() {
        List<Car> cars = new ArrayList<>();
        for (Car car : carRents.values()) {
            if (!car.isRented()) {
                cars.add(car);
            }
        }
        Collections.sort(cars, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        return cars;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Customer customer : getRentedCars().entrySet()) {
            for (Car car : customer.getRentedCars().values()) {
                if (car.isRented()) {
                    total += car.getDailyPrice();
                }
            }
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Customer customer : getRentedCars().entrySet()) {
            for (Car car : customer.getRentedCars().values()) {
                if (car.isRented()) {
                    Date due = car.getDue();
                    if (due != null) {
                        if (due.getTime() > System.currentTimeMillis()) {
                            overdue.add(customer);
                        }
                    }
                }
            }
        }
        return overdue;
    }

    public double averageDailyPrice() {
        if (getCarRents().size() == 0) {
            return 0.0;
        }
        return getCarRents().stream()
                .mapToDouble(Car::getDailyPrice)
                .sum() / getCarRents().size();
    }
}

 class Transaction {
    private Car car;
    private Customer customer;
    private Date due;
    private Date back;
    private boolean paid;

public Transaction() {
    }
    public Transaction(Car car, Customer customer, Date due, Date back, boolean paid) {
        this.car = car;
        this.customer = customer;
        this.due = due;
        this.back = back;
        this.paid = paid;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDue(Date due) {
        this.due = due;
    }

    public void setBack(Date back) {
        this.back = back;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getCar() {
        return car.toString();
    }

    public String getCustomer() {
        return customer.getName();
    }

    public String getDue() {
        return due.toString();
    }

    public String getBack() {
        return back.toString();
    }

    public String getPaid() {
        return paid ? "paid" : "not paid";
    }

    public boolean isPaid() {
        return paid;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:173: 错误: 找不到符号
    private Date due;
            ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:174: 错误: 找不到符号
    private Date back;
            ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:177: 错误: 找不到符号
    public Transaction(Car car, Customer customer, Date due, Date back, boolean paid) {
                                                   ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:177: 错误: 找不到符号
    public Transaction(Car car, Customer customer, Date due, Date back, boolean paid) {
                                                             ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:193: 错误: 找不到符号
    public void setDue(Date due) {
                       ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:197: 错误: 找不到符号
    public void setBack(Date back) {
                        ^
  符号:   类 Date
  位置: 类 Transaction
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:49: 错误: 找不到符号
        car.rents.put(car, count);
           ^
  符号:   变量 rents
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:50: 错误: 找不到符号
        car.totalRentedCars += count;
           ^
  符号:   变量 totalRentedCars
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:55: 错误: 找不到符号
        car.rents.put(car, count);
           ^
  符号:   变量 rents
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:56: 错误: 找不到符号
        car.totalRentedCars -= count;
           ^
  符号:   变量 totalRentedCars
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:61: 错误: 找不到符号
        for (Car c : carRents.values()) {
                     ^
  符号:   变量 carRents
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:66: 错误: 找不到符号
        Collections.sort(cars, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        ^
  符号:   变量 Collections
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:71: 错误: 找不到符号
        return totalRentedCars;
               ^
  符号:   变量 totalRentedCars
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:114: 错误: 不兼容的类型: Entry<Car,Integer>无法转换为Customer
        for (Customer customer : getRentedCars().entrySet()) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:115: 错误: 找不到符号
            result.put(customer.getName(), customer.getTotalRentedCars());
                                                   ^
  符号:   方法 getTotalRentedCars()
  位置: 类型为Customer的变量 customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:122: 错误: 不兼容的类型: Integer无法转换为Car
        for (Car car : carRents.values()) {
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:127: 错误: 找不到符号
        Collections.sort(cars, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        ^
  符号:   变量 Collections
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:133: 错误: 不兼容的类型: Entry<Car,Integer>无法转换为Customer
        for (Customer customer : getRentedCars().entrySet()) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:134: 错误: 不兼容的类型: Integer无法转换为Car
            for (Car car : customer.getRentedCars().values()) {
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:145: 错误: 不兼容的类型: Entry<Car,Integer>无法转换为Customer
        for (Customer customer : getRentedCars().entrySet()) {
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:146: 错误: 不兼容的类型: Integer无法转换为Car
            for (Car car : customer.getRentedCars().values()) {
                                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:148: 错误: 找不到符号
                    Date due = car.getDue();
                    ^
  符号:   类 Date
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:148: 错误: 找不到符号
                    Date due = car.getDue();
                                  ^
  符号:   方法 getDue()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:161: 错误: 找不到符号
        if (getCarRents().size() == 0) {
            ^
  符号:   方法 getCarRents()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:164: 错误: 找不到符号
        return getCarRents().stream()
               ^
  符号:   方法 getCarRents()
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample9\src\FJC.java:166: 错误: 找不到符号
                .sum() / getCarRents().size();
                         ^
  符号:   方法 getCarRents()
  位置: 类 Customer
26 个错误
=== END COMPILE LOG ===*/
