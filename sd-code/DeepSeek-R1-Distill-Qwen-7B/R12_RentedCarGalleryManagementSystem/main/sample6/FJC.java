import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Date;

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

    public String getPlate() { return plate; }
    public String getModel() { return model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setPlate(String plate) { this.plate = plate; }
    public void setModel(String model) { this.model = model; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
}

 class RentedCar {
    private Car car;
    private Customer customer;
    private Date dueDate;

public RentedCar() {
    }
    public RentedCar(Car car, Customer customer, Date dueDate) {
        this.car = car;
        this.customer = customer;
        this.dueDate = dueDate;
    }

    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public Date getDueDate() { return dueDate; }
    public void setCar(Car car) { this.car = car; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private java.util.Set<Car> rentedCars;

public Customer() {
        this.rentedCars = new java.util.HashSet<Car>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCars = new java.util.HashSet<Car>();
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }

    public void addRentedCar(Car car) {
        this.rentedCars.add(car);
    }

    public void removeRentedCar(Car car) {
        this.rentedCars.remove(car);
    }

    public int getRentedCarCount() { return this.rentedCars.size(); }
}

 class Store {
    private java.util.List<Car> availableCars = new java.util.ArrayList<>();
    private java.util.Map<Customer, java.util.Set<Car>> customerRentedCars = new java.util.HashMap<>();

    public Store() {
        this.customerRentedCars = new java.util.HashMap<>();
    }

    public java.util.List<Car> getAvailableCars() {
        java.util.List<Car> sortedCars = new java.util.ArrayList<>(this.availableCars);
        sortedCars.sort((c1, c2) -> Double.compare(c1.getDailyPrice(), c2.getDailyPrice()));
        return sortedCars;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Map.Entry<Customer, java.util.Set<Car>> entry : this.customerRentedCars.entrySet()) {
            java.util.Set<Car> cars = entry.getValue();
            for (Car car : cars) {
                total += car.getDailyPrice();
            }
        }
        return total;
    }

    public java.util.List<Customer> listOverdueCustomers() {
        java.util.List<Customer> overdue = new java.util.ArrayList<>();
        java.util.Date currentDate = java.util.Date.now();
        for (Map.Entry<Customer, java.util.Set<Car>> entry : this.customerRentedCars.entrySet()) {
            java.util.Set<Car> cars = entry.getValue();
            for (Car car : cars) {
                java.util.Date dueDate = car.getDueDate();
                if (dueDate != null && java.util.Date.isAfter(dueDate, currentDate)) {
                    overdue.add(entry.getKey());
                    break;
                }
            }
        }
        return overdue;
    }

    public double averageDailyPrice() {
        if (this.availableCars.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Car car : this.availableCars) {
            sum += car.getDailyPrice();
        }
        return sum / this.availableCars.size();
    }

    public java.util.Map<String, Integer> countRentedPerCustomer() {
        java.util.Map<String, Integer> count = new java.util.HashMap<>();
        for (Map.Entry<Customer, java.util.Set<Car>> entry : this.customerRentedCars.entrySet()) {
            int count = entry.getValue().size();
            count.put(entry.getKey().getName(), count);
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:34:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:100: 错误: 找不到符号
        java.util.Date currentDate = java.util.Date.now();
                                                   ^
  符号:   方法 now()
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:104: 错误: 找不到符号
                java.util.Date dueDate = car.getDueDate();
                                            ^
  符号:   方法 getDueDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:105: 错误: 找不到符号
                if (dueDate != null && java.util.Date.isAfter(dueDate, currentDate)) {
                                                     ^
  符号:   方法 isAfter(Date,Date)
  位置: 类 Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:128: 错误: 已在方法 countRentedPerCustomer()中定义了变量 count
            int count = entry.getValue().size();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:129: 错误: 无法取消引用int
            count.put(entry.getKey().getName(), count);
                 ^
5 个错误
=== END COMPILE LOG ===*/
