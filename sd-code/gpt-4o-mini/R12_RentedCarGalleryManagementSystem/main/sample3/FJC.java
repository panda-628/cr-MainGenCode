import java.util.*;
import java.time.LocalDate;
import java.util.stream.Collectors;

/**
 * Represents a car in the rental store.
 */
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

    /**
     * Checks if the car is available for rent.
     * @return true if the car is available, false otherwise.
     */
    public boolean isAvailable() {
        return !isRented;
    }
}

/**
 * Represents a customer who rents cars from the rental store.
 */
class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentals = new ArrayList<>();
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

    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Adds a rental to the customer's rental history.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Counts the number of rentals made by the customer.
     * @return The count of rentals.
     */
    public int countRentals() {
        return rentals.size();
    }
}

/**
 * Represents a rental transaction of a car by a customer.
 */
class Rental {
    private Customer customer;
    private Car car;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, Car car, LocalDate startDate, LocalDate dueDate) {
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    // Getters and Setters
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if overdue, false otherwise.
     */
    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }
}

/**
 * Manages the car rental store operations.
 */
class RentalStore {
    private List<Car> cars;
    private List<Customer> customers;

    public RentalStore() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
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

    /**
     * Identifies available cars in the store, sorted by daily price.
     * @return A list of available cars sorted by daily price, or an empty list if none available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
                .filter(Car::isAvailable)
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());

        return availableCars;
    }

    /**
     * Calculates total revenue generated by all rentals.
     * @return The total revenue from all rentals.
     */
    public double calculateTotalRevenue() {
        return customers.stream()
                .flatMap(customer -> customer.getRentals().stream())
                .filter(rental -> rental.getReturnDate() != null)
                .mapToDouble(car -> car.getDailyPrice())
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of customers with overdue rentals, or an empty list if none.
     */
    public List<Customer> listOverdueCustomers() {
        return customers.stream()
                .filter(customer -> customer.getRentals().stream().anyMatch(Rental::isOverdue))
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if no cars are present.
     */
    public double calculateAverageDailyPrice() {
        return cars.isEmpty() ? 0.0 : cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCountMap = new HashMap<>();
        for (Customer customer : customers) {
            rentalCountMap.put(customer, customer.countRentals());
        }
        return rentalCountMap;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:13:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R12_RentedCarGalleryManagementSystem_sample3\src\FJC.java:243: 错误: 找不到符号
                .mapToDouble(car -> car.getDailyPrice())
                                       ^
  符号:   方法 getDailyPrice()
  位置: 类型为Rental的变量 car
1 个错误
=== END COMPILE LOG ===*/
