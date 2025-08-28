import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car in the store gallery.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructs a Car with the given properties.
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

    // Method to identify available cars
    public static List<Car> identifyAvailableCars(List<Car> cars) {
        return cars.stream()
                .filter(car -> !car.isRented())
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }
}

/**
 * Represents a customer of the store.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private String plate;
    private LocalDate leasingTerms;

    /**
     * Constructs a Customer with the given properties.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     * @param plate The license plate of the rented car.
     * @param leasingTerms The leasing terms for the rental.
     */
public Customer() {
    }
    public Customer(String name, String surname, String address, String plate, LocalDate leasingTerms) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.plate = plate;
        this.leasingTerms = leasingTerms;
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

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public LocalDate getLeasingTerms() {
        return leasingTerms;
    }

    public void setLeasingTerms(LocalDate leasingTerms) {
        this.leasingTerms = leasingTerms;
    }
}

/**
 * Represents a rental record of a car.
 */
 class Rental {
    private Customer customer;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate backDate;

    /**
     * Constructs a Rental with the given properties.
     * @param customer The customer who rented the car.
     * @param car The car rented by the customer.
     * @param startDate The start date of the rental.
     * @param endDate The end date of the rental.
     */
public Rental() {
        this.backDate = null;
    }
    public Rental(Customer customer, Car car, LocalDate startDate, LocalDate endDate) {
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
        this.backDate = null;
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

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getBackDate() {
        return backDate;
    }

    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
    }

    // Method to list overdue rentals
    public static List<Rental> listOverdueRentals(List<Rental> rentals) {
        LocalDate currentDate = LocalDate.now();
        return rentals.stream()
                .filter(rental -> rental.getBackDate() == null && rental.getEndDate().isBefore(currentDate))
                .toList();
    }
}

/**
 * Represents the store gallery and rental management system.
 */
 class Store {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    /**
     * Constructs a Store with the given properties.
     */
    public Store() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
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

    // Method to calculate total revenue
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * 
                        rental.getEndDate().toEpochDay() - 
                        rental.getStartDate().toEpochDay())
                .sum();
    }

    // Method to calculate average daily price of cars
    public double averageDailyPrice() {
        return cars.size() > 0 ? cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0) : 0.0;
    }

    // Method to count cars rented per customer
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
                .collect(Collectors.groupingBy(Rental::getCustomer, Collectors.summingInt(rental -> 1)));
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:39:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
