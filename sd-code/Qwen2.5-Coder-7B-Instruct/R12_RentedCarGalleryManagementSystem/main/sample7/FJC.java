import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with a plate number, model, and daily price.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructs a Car object.
     * @param plate The plate number of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily price of the car.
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
        this.isRented = rented;
    }
}

/**
 * Represents a customer with a name, surname, address, and a list of rented cars.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals;

    /**
     * Constructs a Customer object.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     */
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

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

/**
 * Represents a rental with a car, customer, start date, end date, and due date.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate dueDate;

    /**
     * Constructs a Rental object.
     * @param car The rented car.
     * @param customer The customer renting the car.
     * @param startDate The start date of the rental.
     * @param endDate The end date of the rental.
     * @param dueDate The due date for returning the car.
     */
public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate endDate, LocalDate dueDate) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dueDate = dueDate;
        car.setRented(true);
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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

/**
 * Manages the inventory of cars, rentals, and customers, and provides methods to identify available cars,
 * calculate total revenue, list overdue customers, determine average daily price, and count rentals per customer.
 */
 class Store {
    private List<Car> cars;
    private List<Rental> rentals;
    private List<Customer> customers;

    /**
     * Constructs a Store object.
     */
    public Store() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    // Getters and Setters
    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price in ascending order.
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
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * 
                        rental.getEndDate().toEpochDay() - rental.getStartDate().toEpochDay() + 1)
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return An empty list if no overdue customers exist.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate currentDate = LocalDate.now();
        return rentals.stream()
                .filter(rental -> rental.getDueDate() != null && rental.getDueDate().isBefore(currentDate))
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price or 0.0 if the store has no cars.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double totalDailyPrice = cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .sum();
        return totalDailyPrice / cars.size();
    }

    /**
     * Counts the number of cars rented per customer.
     * @return An empty map if no customers have rented cars.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            rentalCounts.put(rental.getCustomer(), rentalCounts.getOrDefault(rental.getCustomer(), 0) + 1);
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:41:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
