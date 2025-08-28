import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Car {
    private final int id;
    private final String plate;
    private final String model;
    private final double dailyPrice;
    private int count;

public Car() {
        this.count = 0;
    }
    public Car(int id, String plate, String model, double dailyPrice) {
        this.id = id;
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.count = 0;
    }

    public boolean isAvailable() {
        return count == 0;
    }
}

 class Customer {
    private final int id;
    private final String name;
    private final String surname;
    private final String address;
    private List<Transaction> customerTransactions;

public Customer() {
        this.customerTransactions = new ArrayList<>();
    }
    public Customer(int id, String name, String surname, String address) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.customerTransactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        this.customerTransactions.add(transaction);
    }

    public List<Transaction> getTransactions() {
        return this.customerTransactions;
    }

    public int getTotalRentedCars() {
        return this.customerTransactions.size();
    }
}

 class Transaction {
    private final int id;
    private final int customerId;
    private final int carId;
    private final String dueDate;

public Transaction() {
    }
    public Transaction(int id, int customerId, int carId, String dueDate) {
        this.id = id;
        this.customerId = customerId;
        this.carId = carId;
        this.dueDate = dueDate;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getCarId() {
        return carId;
    }

    public String getDueDate() {
        return dueDate;
    }
}

 class Store {
    private final List<Car> carsList;
    private final List<Customer> customersList;
    private final List<Transaction> transactionsList;

    public Store() {
        this.carsList = new ArrayList<>();
        this.customersList = new ArrayList<>();
        this.transactionsList = new ArrayList<>();
    }

    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : carsList) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, Comparator.comparingDouble(c -> c.dailyPrice));
        return availableCars;
    }

    public double calculateRevenue() {
        double total = 0.0;
        for (Car car : carsList) {
            total += car.dailyPrice * car.count;
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Customer customer : customersList) {
            if (customer.getTotalRentedCars() == 0) {
                continue;
            }
            for (Transaction transaction : customer.getTransactions()) {
                String dueDate = transaction.getDueDate();
                if (dueDate == null || isFutureDate(dueDate)) {
                    overdue.add(customer);
                    break;
                }
            }
        }
        return overdue;
    }

    public double averageDailyPrice() {
        int totalCars = 0;
        double totalRevenue = 0.0;
        for (Car car : carsList) {
            totalCars += car.count;
            totalRevenue += car.dailyPrice * car.count;
        }
        if (totalCars == 0) {
            return 0.0;
        }
        return totalRevenue / totalCars;
    }

    private boolean isFutureDate(String date) {
        if (date == null) {
            return false;
        }
        try {
            Date dateObj = Date.parse(date);
            int year = dateObj.getYear();
            int month = dateObj.getMonth() + 1; // Months are 0-based
            int day = dateObj.getDate();
            Date now = new Date();
            int currentYear = now.getYear();
            int currentMonth = now.getMonth() + 1;
            int currentDate = now.getDate();
            return year > currentYear || 
                   (year == currentYear && month > currentMonth) || 
                   (year == currentYear && month == currentMonth && day > currentDate);
        } catch (NumberFormatException e) {
            return true; // Invalid date format
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:97: 错误: 找不到符号
        Collections.sort(availableCars, Comparator.comparingDouble(c -> c.dailyPrice));
                                        ^
  符号:   变量 Comparator
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:104: 错误: dailyPrice 在 Car 中是 private 访问控制
            total += car.dailyPrice * car.count;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:104: 错误: count 在 Car 中是 private 访问控制
            total += car.dailyPrice * car.count;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:130: 错误: count 在 Car 中是 private 访问控制
            totalCars += car.count;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:131: 错误: dailyPrice 在 Car 中是 private 访问控制
            totalRevenue += car.dailyPrice * car.count;
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:131: 错误: count 在 Car 中是 private 访问控制
            totalRevenue += car.dailyPrice * car.count;
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:144: 错误: 找不到符号
            Date dateObj = Date.parse(date);
            ^
  符号:   类 Date
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:144: 错误: 找不到符号
            Date dateObj = Date.parse(date);
                           ^
  符号:   变量 Date
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:148: 错误: 找不到符号
            Date now = new Date();
            ^
  符号:   类 Date
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample7\src\FJC.java:148: 错误: 找不到符号
            Date now = new Date();
                           ^
  符号:   类 Date
  位置: 类 Store
10 个错误
=== END COMPILE LOG ===*/
