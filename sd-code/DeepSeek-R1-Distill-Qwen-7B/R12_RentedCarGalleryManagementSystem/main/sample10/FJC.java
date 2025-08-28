import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.DateTimeFormatter;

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
        if (dailyPrice >= 0) {
            this.dailyPrice = dailyPrice;
        } else {
            throw new IllegalArgumentException("Daily price cannot be negative.");
        }
    }

    public boolean isAvailable() {
        return !isRented();
    }

    public boolean isRented() {
        return rented == null;
    }

    public void setRented(Car car) {
        this.rented = car;
    }

    public Car getRentedCar() {
        return rented;
    }
}

 class Customer {
    private List<Car> rentals = new ArrayList<>();

public Customer() {
    }
    public void addRental(Car car) {
        rentals.add(car);
    }

    public void removeRental(Car car) {
        if (rentals.contains(car)) {
            rentals.remove(car);
        }
    }

    public boolean isOverdue(Rental rent) {
        if (rent.getDueDate() == null) {
            return false;
        }
        LocalDate currentDate = LocalDate.now();
        if (currentDate.isPast(rent.getDueDate())) {
            return true;
        }
        return false;
    }

    public List<Map.Entry<String, Integer>> getOwedReports() {
        List<Map.Entry<String, Integer>> reports = new ArrayList<>();
        for (Customer c : customers) {
            if (c.isOverdue()) {
                reports.add(new java.util.HashMap.SimpleEntry<>(c.getName(), 1));
            }
        }
        return reports;
    }

    public void markOverdue(Rental rent) {
        if (isOverdue(rent)) {
            // Implementation for sending notifications
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public Store() {
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public void assignCar(Customer customer, Car car) {
        customer.addRental(car);
        // Automatically mark as unavailable
        car.setRented(customer);
    }

    public void returnCar(Customer customer, Car car) {
        car.setRented(null);
        // Release the car and add it back to inventory
        cars.add(car);
    }

    public List<Car> getAvailableCars() {
        List<Car> available = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                available.add(car);
            }
        }
        Collections.sort(available, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        return available;
    }

    public double getTotalRevenue() {
        double total = 0;
        for (Car car : cars) {
            total += car.getDailyPrice();
        }
        return total;
    }

    public List<Map.Entry<String, Integer>> listOverdueCustomers() {
        List<Map.Entry<String, Integer>> overdue = new ArrayList<>();
        for (Customer customer : customers) {
            for (int i = 0; i < customer.rentals.size(); i++) {
                Rental rent = new Rental(customer.rentals.get(i), i);
                if (rent.isOverdue()) {
                    overdue.add(new java.util.HashMap.SimpleEntry<>(customer.getName(), 1));
                    break;
                }
            }
        }
        return overdue;
    }

    public double getAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Car car : cars) {
            total += car.getDailyPrice();
        }
        return total / cars.size();
    }

    public Map<String, Integer> countRentedCars() {
        Map<String, Integer> count = new HashMap<>();
        for (Customer customer : customers) {
            int count = customer.rentals.size();
            if (count > 0) {
                count.put(customer.getName(), count);
            }
        }
        return count;
    }

    private static class Rental {
        private Car car;
        private int dueDateIndex;

        public Rental(Car car, int dueDateIndex) {
            this.car = car;
            this.dueDateIndex = dueDateIndex;
        }

        public Car getCar() {
            return car;
        }

        public int getDueDateIndex() {
            return dueDateIndex;
        }

        public boolean isOverdue() {
            LocalDate currentDate = LocalDate.now();
            if (dateToDueDate(currentDate) > currentDate) {
                return true;
            }
            return false;
        }

        private static LocalDate dateToDueDate(LocalDate currentDate) {
            LocalDate dueDate = currentDate.plusDays(dateToDueDateIndex(this));
            return dueDate;
        }

        private static int dateToDueDateIndex(Rental rent) {
            return rent.getDueDateIndex();
        }

        public void markOverdue() {
            if (isOverdue()) {
                // Implementation for sending notifications
            }
        }
    }
}         }
        }
    }
}

 interface ComputationalRequirements {
    List<Car> identifyAvailableCars();
    double getTotalRevenue();
    List<Map.Entry<String, Integer>> listOverdueCustomers();
    double getAverageDailyPrice();
    Map<String, Integer> countRentedCars();
}
/*=== COMPILE LOG ===
2025-06-29 17:32:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:5: 错误: 找不到符号
import java.time.DateTimeFormatter;
                ^
  符号:   类 DateTimeFormatter
  位置: 程序包 java.time
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:76: 错误: 找不到符号
    public boolean isOverdue(Rental rent) {
                             ^
  符号:   类 Rental
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:97: 错误: 找不到符号
    public void markOverdue(Rental rent) {
                            ^
  符号:   类 Rental
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:51: 错误: 找不到符号
        return rented == null;
               ^
  符号:   变量 rented
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:55: 错误: 找不到符号
        this.rented = car;
            ^
  符号: 变量 rented
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:59: 错误: 找不到符号
        return rented;
               ^
  符号:   变量 rented
  位置: 类 Car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:89: 错误: 找不到符号
        for (Customer c : customers) {
                          ^
  符号:   变量 customers
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:90: 错误: 无法将类 Customer中的方法 isOverdue应用到给定类型;
            if (c.isOverdue()) {
                 ^
  需要: Rental
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:104: 错误: 找不到符号
        return name;
               ^
  符号:   变量 name
  位置: 类 Customer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:108: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:128: 错误: 不兼容的类型: Customer无法转换为Car
        car.setRented(customer);
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:144: 错误: 找不到符号
        Collections.sort(available, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        ^
  符号:   变量 Collections
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:159: 错误: rentals 在 Customer 中是 private 访问控制
            for (int i = 0; i < customer.rentals.size(); i++) {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:160: 错误: rentals 在 Customer 中是 private 访问控制
                Rental rent = new Rental(customer.rentals.get(i), i);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:182: 错误: 找不到符号
        Map<String, Integer> count = new HashMap<>();
                                         ^
  符号:   类 HashMap
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:184: 错误: 已在方法 countRentedCars()中定义了变量 count
            int count = customer.rentals.size();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:184: 错误: rentals 在 Customer 中是 private 访问控制
            int count = customer.rentals.size();
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:186: 错误: 无法取消引用int
                count.put(customer.getName(), count);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:211: 错误: 二元运算符 '>' 的操作数类型错误
            if (dateToDueDate(currentDate) > currentDate) {
                                           ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:218: 错误: 无法从静态上下文中引用非静态 变量 this
            LocalDate dueDate = currentDate.plusDays(dateToDueDateIndex(this));
                                                                        ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
20 个错误
=== END COMPILE LOG ===*/
