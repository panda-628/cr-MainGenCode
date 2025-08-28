import java.util.*;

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

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
    public boolean isRented() { return isRented; }
    public void setIsRented(boolean isRented) { this.isRented = isRented; }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private Map<Car, Date> rentedCars = new HashMap<>();

public Customer() {
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public void addRentedCar(Car car, Date backDate) {
        rentedCars.put(car, backDate);
    }
    public Map<Car, Date> getRentedCars() { return rentedCars; }
    public void setRentedCars(Map<Car, Date> rentedCars) { this.rentedCars = rentedCars; }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private Map<Customer, Map<Car, Date>> customerRentedCars = new HashMap<>();

    public Store() {}

    public void addCar(Car car) {
        cars.add(car);
    }

    public void removeCar(Car car) {
        cars.remove(car);
    }

    public void markCarAsRented(Customer customer, Car car, Date backDate) {
        if (customerRentedCars.containsKey(customer)) {
            Map<Car, Date> existing = customerRentedCars.get(customer);
            existing.put(car, backDate);
            customerRentedCars.put(customer, existing);
        } else {
            customerRentedCars.put(customer, new HashMap<>());
            customerRentedCars.get(customer).put(car, backDate);
        }
    }

    public void unmarkCarAsRented(Customer customer, Car car) {
        if (customerRentedCars.containsKey(customer) && customerRentedCars.get(customer).containsKey(car)) {
            customerRentedCars.get(customer).remove(car);
        }
    }

    public List<Car> identifyAvailableCars() {
        List<Car> available = new ArrayList<>();
        for (Car car : cars) {
            if (car.isRented()) {
                available.add(car);
            }
        }
        Collections.sort(available, (a, b) -> Double.compare(a.getDailyPrice(), b.getDailyPrice()));
        return available;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Car car : cars) {
            if (car.isRented()) {
                total += car.getDailyPrice();
            }
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        Date today = new Date(); // Assuming this method is used to get current date
        for (Customer customer : customerRentedCars.keySet()) {
            for (Car car : customerRentedCars.get(customer).values()) {
                Date backDate = car.getBackDate();
                if (backDate == null) {
                    overdue.add(customer);
                    break;
                }
                if (!isOverdue(today, backDate)) {
                    break;
                }
            }
        }
        return overdue;
    }

    public double determineAveragePrice() {
        double total = 0.0;
        int count = 0;
        for (Car car : cars) {
            if (car.isRented()) {
                total += car.getDailyPrice();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }

    public Map<Customer, Integer> getCarsRentedPerCustomer() {
        Map<Customer, Integer> count = new HashMap<>();
        for (Customer customer : customerRentedCars.keySet()) {
            int count = customerRentedCars.get(customer).size();
            if (count > 0) {
                count.put(customer, count);
            }
        }
        return count;
    }

    private boolean isOverdue(Date today, Date backDate) {
        if (backDate == null) {
            return true;
        }
        Date dueDate = new Date(backDate);
        dueDate.add(Calendar.MONTH, 30); // Adding 30 days as default
        return dueDate > today;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:107: 错误: 不兼容的类型: Date无法转换为Car
            for (Car car : customerRentedCars.get(customer).values()) {
                                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:108: 错误: 找不到符号
                Date backDate = car.getBackDate();
                                   ^
  符号:   方法 getBackDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:139: 错误: 已在方法 getCarsRentedPerCustomer()中定义了变量 count
            int count = customerRentedCars.get(customer).size();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:141: 错误: 无法取消引用int
                count.put(customer, count);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:151: 错误: 对于Date(Date), 找不到合适的构造器
        Date dueDate = new Date(backDate);
                       ^
    构造器 Date.Date(long)不适用
      (参数不匹配; Date无法转换为long)
    构造器 Date.Date(String)不适用
      (参数不匹配; Date无法转换为String)
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:152: 错误: 找不到符号
        dueDate.add(Calendar.MONTH, 30); // Adding 30 days as default
               ^
  符号:   方法 add(int,int)
  位置: 类型为Date的变量 dueDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:153: 错误: 二元运算符 '>' 的操作数类型错误
        return dueDate > today;
                       ^
  第一个类型:  Date
  第二个类型: Date
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
7 个错误
=== END COMPILE LOG ===*/
