import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a Car in the store.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructor for Car.
     * @param plate The license plate of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily rental price of the car.
     */
public Car() {
        this.isRented = false;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.isRented = false;
    }

    /**
     * Check if the car is available for rent.
     * @return true if the car is not rented, false otherwise.
     */
    public boolean isAvailable() {
        return !isRented;
    }

    /**
     * Get the daily rental price of the car.
     * @return The daily price.
     */
    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * Set the rental status of the car.
     * @param isRented The new rental status.
     */
    public void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }

    // Getters and Setters for other properties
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
}

/**
 * Represents a Customer in the store.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentedCars;

    /**
     * Constructor for Customer.
     * @param name The first name of the customer.
     * @param surname The last name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentedCars = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCars = new ArrayList<>();
    }

    /**
     * Get the list of rented cars.
     * @return The list of rented cars.
     */
    public List<Rental> getRentedCars() {
        return rentedCars;
    }

    /**
     * Add a rental record to the customer's list.
     * @param rental The rental record to add.
     */
    public void addRental(Rental rental) {
        rentedCars.add(rental);
    }

    /**
     * Remove a rental record from the customer's list.
     * @param rental The rental record to remove.
     */
    public void removeRental(Rental rental) {
        rentedCars.remove(rental);
    }

    // Getters and Setters for other properties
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
}

/**
 * Represents a Rental record in the store.
 */
 class Rental {
    private Customer customer;
    private Car car;
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;

    /**
     * Constructor for Rental.
     * @param customer The customer who rented the car.
     * @param car The car rented.
     * @param rentalDate The date the car was rented.
     * @param dueDate The due date for returning the car.
     */
public Rental() {
        this.backDate = null;
    }
    public Rental(Customer customer, Car car, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.car = car;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.backDate = null;
        customer.addRental(this);
        car.setIsRented(true);
    }

    /**
     * Get the customer who rented the car.
     * @return The customer.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Get the car rented.
     * @return The car.
     */
    public Car getCar() {
        return car;
    }

    /**
     * Get the rental date.
     * @return The rental date.
     */
    public Date getRentalDate() {
        return rentalDate;
    }

    /**
     * Get the due date for returning the car.
     * @return The due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Get the back date.
     * @return The back date.
     */
    public Date getBackDate() {
        return backDate;
    }

    /**
     * Set the back date.
     * @param backDate The back date.
     */
    public void setBackDate(Date backDate) {
        this.backDate = backDate;
        if (backDate != null) {
            car.setIsRented(false);
        }
    }

    /**
     * Check if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String dueDateString = dateFormat.format(dueDate);
        String currentDate = dateFormat.format(new Date());
        return currentDate.compareTo(dueDateString) > 0 && backDate == null;
    }
}

/**
 * Represents the Store in the gallery.
 */
 class Store {
    private List<Car> cars;

    /**
     * Constructor for Store.
     */
    public Store() {
        this.cars = new ArrayList<>();
    }

    /**
     * Add a car to the store.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Remove a car from the store.
     * @param car The car to remove.
     */
    public void removeCar(Car car) {
        cars.remove(car);
    }

    /**
     * Identify available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
                .filter(Car::isAvailable)
                .sorted(Comparator.comparing(Car::getDailyPrice))
                .collect(Collectors.toList());
        return availableCars;
    }

    /**
     * Calculate the total revenue generated by all rentals in the store.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return cars.stream()
                .mapToDouble(car -> car.getDailyPrice() * car.getRentedCars().size())
                .sum();
    }

    /**
     * List customers with overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
            for (Rental rental : customer.getRentedCars()) {
                if (rental.isOverdue()) {
                    overdueCustomers.add(customer);
                    break;
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Determine the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double getAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Count the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
            rentalCounts.put(customer, (int) customer.getRentedCars().stream().filter(rental -> rental.getCar().isRented()).count());
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:21:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:268: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:278: 错误: 找不到符号
                .mapToDouble(car -> car.getDailyPrice() * car.getRentedCars().size())
                                                             ^
  符号:   方法 getRentedCars()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:288: 错误: 找不到符号
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
                                                                 ^
  符号:   方法 getRentedCars()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:288: 错误: 找不到符号
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
                                                                                                                                        ^
  符号:   变量 Collectors
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:319: 错误: 找不到符号
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
                                                                 ^
  符号:   方法 getRentedCars()
  位置: 类型为Car的变量 car
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:319: 错误: 找不到符号
        for (Customer customer : cars.stream().flatMap(car -> car.getRentedCars().stream().map(Rental::getCustomer)).distinct().collect(Collectors.toList())) {
                                                                                                                                        ^
  符号:   变量 Collectors
  位置: 类 Store
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample6\src\FJC.java:320: 错误: 找不到符号
            rentalCounts.put(customer, (int) customer.getRentedCars().stream().filter(rental -> rental.getCar().isRented()).count());
                                                                                                               ^
  符号:   方法 isRented()
  位置: 类 Car
7 个错误
=== END COMPILE LOG ===*/
