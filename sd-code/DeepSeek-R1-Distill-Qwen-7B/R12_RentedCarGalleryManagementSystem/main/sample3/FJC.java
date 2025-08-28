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

    public String getPlate() { return plate; }
    public String getModel() { return model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setPlate(String plate) { this.plate = plate; }
    public void setModel(String model) { this.model = model; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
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

    public void addCar(Car car) {
        this.rentedCars.add(car);
    }

    public void removeCar(Car car) {
        this.rentedCars.remove(car);
    }

    public int getRentedCarCount() {
        return this.rentedCars.size();
    }
}

 class Store {
    private List<Car> allCars;
    private Set<Car> availableCars;
    private Map<Customer, List<Car>> customerRentalList;

    public Store() {
        this.allCars = new ArrayList<>();
        this.availableCars = new HashSet<>();
        this.customerRentalList = new HashMap<>();
    }

    public void addCar(Car car) {
        allCars.add(car);
        availableCars.add(car);
    }

    public void rentCar(Customer customer, Car car) {
        if (customerRentalList.containsKey(customer)) {
            List<Car> currentRental = customerRentalList.get(customer);
            currentRental.add(car);
            customerRentalList.put(customer, currentRental);
            availableCars.remove(car);
        }
    }

    public void returnCar(Customer customer, Car car) {
        if (customerRentalList.containsKey(customer)) {
            List<Car> currentRental = customerRentalList.get(customer);
            currentRental.remove(car);
            if (currentRental.isEmpty()) {
                customerRentalList.remove(customer);
            }
            availableCars.add(car);
        }
    }

    public List<Car> identifyAvailableCars() {
        List<Car> available = new ArrayList<>(availableCars);
        available.sort(Comparator.comparingDouble(c -> c.dailyPrice));
        return available;
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Customer customer : customerRentalList.keySet()) {
            for (Car car : customerRentalList.get(customer)) {
                total += car.dailyPrice;
            }
        }
        return total;
    }

    public List<Customer> listOverdueCustomers() {
        List<Customer> overdue = new ArrayList<>();
        for (Customer customer : customerRentalList.keySet()) {
            for (Car car : customerRentalList.get(customer)) {
                if (car.getBackDate() == null) {
                    overdue.add(customer);
                } else {
                    java.util.Date dueDate = addDaysToDate(car.getDueDate(), 30);
                    java.util.Date currentDate = getCurrentDate();
                    if (currentDate > dueDate) {
                        overdue.add(customer);
                    }
                }
            }
        }
        return overdue;
    }

    public double averageDailyPrice() {
        int totalCars = allCars.size();
        if (totalCars == 0) {
            return 0.0;
        }
        double sum = 0;
        for (Car car : allCars) {
            sum += car.dailyPrice;
        }
        return sum / totalCars;
    }

    public Map<Customer, Integer> countRentedPerCustomer() {
        Map<Customer, Integer> count = new HashMap<>();
        for (Customer customer : customerRentalList.keySet()) {
            int count = customerRentalList.get(customer).size();
            count.put(customer, count);
        }
        return count;
    }

    private java.util.Date addDaysToDate(String dateStr, int daysToAdd) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        java.util.Date startDate = java.util.Date.parse(dateStr);
        java.util.Date endDate = startDate.add(Calendar.DAY_OF_MONTH, daysToAdd);
        return endDate;
    }

    private java.util.Date getCurrentDate() {
        return java.util.Date.parse(java.util.Date.current.toString());
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:86: 错误: dailyPrice 在 Car 中是 private 访问控制
        available.sort(Comparator.comparingDouble(c -> c.dailyPrice));
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:94: 错误: dailyPrice 在 Car 中是 private 访问控制
                total += car.dailyPrice;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:104: 错误: 找不到符号
                if (car.getBackDate() == null) {
                       ^
  符号:   方法 getBackDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:107: 错误: 找不到符号
                    java.util.Date dueDate = addDaysToDate(car.getDueDate(), 30);
                                                              ^
  符号:   方法 getDueDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:109: 错误: 二元运算符 '>' 的操作数类型错误
                    if (currentDate > dueDate) {
                                    ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:125: 错误: dailyPrice 在 Car 中是 private 访问控制
            sum += car.dailyPrice;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:133: 错误: 已在方法 countRentedPerCustomer()中定义了变量 count
            int count = customerRentalList.get(customer).size();
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:134: 错误: 无法取消引用int
            count.put(customer, count);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:143: 错误: 不兼容的类型: long无法转换为Date
        java.util.Date startDate = java.util.Date.parse(dateStr);
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:144: 错误: 找不到符号
        java.util.Date endDate = startDate.add(Calendar.DAY_OF_MONTH, daysToAdd);
                                          ^
  符号:   方法 add(int,int)
  位置: 类型为Date的变量 startDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:149: 错误: 找不到符号
        return java.util.Date.parse(java.util.Date.current.toString());
                                                  ^
  符号:   变量 current
  位置: 类 Date
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
11 个错误
=== END COMPILE LOG ===*/
