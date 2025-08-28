import java.util.*;

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotice> notices = new ArrayList<>();

    public void setCars(Car[] cars) {
        this.cars = cars;
    }

    public Car[] getCars() {
        return this.cars;
    }

    public void setRentals(Rental[] rentals) {
        this.rentals = rentals;
    }

    public Rental[] getRentals() {
        return this.rentals;
    }

    public void setNotices(OverdueNotice[] notices) {
        this.notices = notices;
    }

    public OverdueNotice[] getNotices() {
        return this.notices;
    }

    public List<Car> identifyAvailableCars() {
        Set<Car> rentedCars = new HashSet<>();
        for (Rental rental : rentals) {
            rentedCars.add(rental.getCar());
        }
        List<Car> available = new ArrayList<>();
        for (Car car : cars) {
            if (!rentedCars.contains(car)) {
                available.add(car);
            }
        }
        Collections.sort(available, (a, b) -> {
            return Double.compare(a.getDailyPrice(), b.getDailyPrice());
        });
        return available;
    }

    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTotalPrice();
        }
        return total;
    }

    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : rentals) {
            Car car = rental.getCar();
            String plate = car.getRentedCarPlate();
            Customer customer = (customer != null ? customer : null);
            if (customer != null) {
                Date dueDate = car.getDueDate();
                Date backDate = car.getBackDate();
                if (backDate == null || 
                    currentDate.isGreaterThanOrEqualTo(dueDate)) {
                    if (!overdueCustomers.contains(customer)) {
                        overdueCustomers.add(customer);
                    }
                }
            }
        }
        return new ArrayList<>(overdueCustomers);
    }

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

    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Rental rental : rentals) {
            Car car = rental.getCar();
            String plate = car.getRentedCarPlate();
            Customer customer = (customer != null ? customer : null);
            if (customer != null) {
                if (countMap.containsKey(customer)) {
                    countMap.put(customer, countMap.get(customer) + 1);
                } else {
                    countMap.put(customer, 1);
                }
            }
        }
        return countMap;
    }
}

 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getPlate() {
        return this.plate;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public double getDailyPrice() {
        return this.dailyPrice;
    }
}

 class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getSurname() {
        return this.surname;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return this.address;
    }

    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }

    public String getRentedCarPlate() {
        return this.rentedCarPlate;
    }
}

 class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getRentalDate() {
        return this.rentalDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getDueDate() {
        return this.dueDate;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public Date getBackDate() {
        return this.backDate;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getTotalPrice() {
        return this.totalPrice;
    }

    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }

    public String getLeasingTerms() {
        return this.leasingTerms;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Car getCar() {
        return this.car;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return this.customer;
    }
}

 class OverdueNotice {
    public Customer customer;

    public void sendNoticeTo(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return this.customer;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:07:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:9: 错误: 不兼容的类型: Car[]无法转换为List<Car>
        this.cars = cars;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:13: 错误: 不兼容的类型: List<Car>无法转换为Car[]
        return this.cars;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:17: 错误: 不兼容的类型: Rental[]无法转换为List<Rental>
        this.rentals = rentals;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:21: 错误: 不兼容的类型: List<Rental>无法转换为Rental[]
        return this.rentals;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:25: 错误: 不兼容的类型: OverdueNotice[]无法转换为List<OverdueNotice>
        this.notices = notices;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:29: 错误: 不兼容的类型: List<OverdueNotice>无法转换为OverdueNotice[]
        return this.notices;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:61: 错误: 找不到符号
            String plate = car.getRentedCarPlate();
                              ^
  符号:   方法 getRentedCarPlate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:64: 错误: 找不到符号
                Date dueDate = car.getDueDate();
                                  ^
  符号:   方法 getDueDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:65: 错误: 找不到符号
                Date backDate = car.getBackDate();
                                   ^
  符号:   方法 getBackDate()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:67: 错误: 找不到符号
                    currentDate.isGreaterThanOrEqualTo(dueDate)) {
                               ^
  符号:   方法 isGreaterThanOrEqualTo(Date)
  位置: 类型为Date的变量 currentDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R12_RentedCarGalleryManagementSystem_sample2\src\FJC.java:92: 错误: 找不到符号
            String plate = car.getRentedCarPlate();
                              ^
  符号:   方法 getRentedCarPlate()
  位置: 类型为Car的变量 car
11 个错误
=== END COMPILE LOG ===*/
