import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with properties like plate, model, and daily price.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Creates a new Car with the given plate, model, and daily price.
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

    // Getters and Setters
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

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}

/**
 * Represents a customer with properties like name, surname, address, and the plate of the rented car.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;
    private int rentalCount;

    /**
     * Creates a new Customer with the given name, surname, address, and rented car plate.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     * @param rentedCarPlate The license plate of the rented car.
     */
public Customer() {
        this.rentalCount = 1;
    }
    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
        this.rentalCount = 1;
    }

    // Getters and Setters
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

    public int getRentalCount() {
        return rentalCount;
    }

    public void setRentalCount(int rentalCount) {
        this.rentalCount = rentalCount;
    }
}

/**
 * Represents a rental with properties like the car, customer, rental date, due date, and actual return date.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate actualReturnDate;

    /**
     * Creates a new Rental with the given car, customer, rental date, and due date.
     * @param car The car being rented.
     * @param customer The customer renting the car.
     * @param rentalDate The date the car was rented.
     * @param dueDate The due date for returning the car.
     */
public Rental() {
        this.actualReturnDate = null;
    }
    public Rental(Car car, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.car = car;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.actualReturnDate = null;
    }

    // Getters and Setters
    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        return actualReturnDate == null && LocalDate.now().isAfter(dueDate);
    }
}

/**
 * Manages the store's inventory of cars, rented cars, and customer rentals.
 */
 class Store {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    /**
     * Creates a new Store with the given cars and customers.
     * @param cars The list of cars in the store.
     * @param customers The list of customers in the store.
     */
public Store() {
        this.rentals = new ArrayList<>();
    }
    public Store(List<Car> cars, List<Customer> customers) {
        this.cars = cars;
        this.customers = customers;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> !car.isRented())
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all rentals in the store.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * (rental.getActualReturnDate().isPresent() ?
                        rental.getActualReturnDate().get().toEpochDay() - rental.getRentalDate().toEpochDay() : 0))
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        return rentals.stream()
                .filter(Rental::isOverdue)
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(
                        Rental::getCustomer,
                        Collectors.summingInt(rental -> 1)
                ));
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:21:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:264: 错误: 找不到符号
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * (rental.getActualReturnDate().isPresent() ?
                                                                                                      ^
  符号:   方法 isPresent()
  位置: 类 LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R12_RentedCarGalleryManagementSystem_sample10\src\FJC.java:265: 错误: 无法将类 LocalDate中的方法 get应用到给定类型;
                        rental.getActualReturnDate().get().toEpochDay() - rental.getRentalDate().toEpochDay() : 0))
                                                    ^
  需要: TemporalField
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
2 个错误
=== END COMPILE LOG ===*/
