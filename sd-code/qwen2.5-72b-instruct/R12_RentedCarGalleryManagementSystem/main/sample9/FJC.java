import java.time.LocalDate;
import java.util.*;

/**
 * Represents a car in the store.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private Rental currentRental;

public Car() {
        this.currentRental = null;
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.currentRental = null;
    }

    /**
     * Checks if the car is available for rent.
     * @return true if the car is not currently rented, false otherwise.
     */
    public boolean isAvailable() {
        return currentRental == null;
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

    public Rental getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(Rental currentRental) {
        this.currentRental = currentRental;
    }
}

/**
 * Represents a customer who rents cars.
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

    /**
     * Adds a rental record to the customer's list.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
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
}

/**
 * Represents a rental record.
 */
class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;

public Rental() {
        this.backDate = null;
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.backDate = null;
    }

    /**
     * Marks the rental as returned by setting the back date.
     * @param backDate The date when the car was returned.
     */
    public void returnCar(LocalDate backDate) {
        this.backDate = backDate;
        car.setCurrentRental(null); // Update car availability
    }

    /**
     * Checks if the rental is overdue.
     * @param currentDate The current date to compare against.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue(LocalDate currentDate) {
        return backDate == null && currentDate.isAfter(dueDate);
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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getBackDate() {
        return backDate;
    }

    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
    }
}

/**
 * Represents the store managing cars, customers, and rentals.
 */
class Store {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public Store() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates the total revenue generated by all rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            long daysRented = rental.getDueDate().toEpochDay() - rental.getStartDate().toEpochDay();
            totalRevenue += daysRented * rental.getCar().getDailyPrice();
        }
        return totalRevenue;
    }

    /**
     * Lists customers with overdue rentals.
     * @param currentDate The current date to check for overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers(LocalDate currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.isOverdue(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers;
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if no cars exist.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double totalDailyPrice = 0.0;
        for (Car car : cars) {
            totalDailyPrice += car.getDailyPrice();
        }
        return totalDailyPrice / cars.size();
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countRentalsPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0) + 1);
        }
        return rentalCounts;
    }

    // Helper Methods
    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
        rental.getCar().setCurrentRental(rental); // Update car's rental status
        rental.getCustomer().addRental(rental); // Update customer's rental list
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:26:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
