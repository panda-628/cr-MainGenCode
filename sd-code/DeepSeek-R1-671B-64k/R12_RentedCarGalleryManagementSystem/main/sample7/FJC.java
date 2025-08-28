import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Represents a car available for rental in the store.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private Rental currentRental; // null if not rented

    /**
     * Constructs a Car instance.
     * @param plate The license plate of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily rental price of the car.
     */
public Car() {
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    // Getters and setters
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
    private List<Rental> rentalHistory = new ArrayList<>();

    /**
     * Constructs a Customer instance.
     * @param name The first name of the customer.
     * @param surname The last name of the customer.
     * @param address The address of the customer.
     */
public Customer() {
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
    }

    // Getters and setters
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

    /**
     * Adds a rental to the customer's rental history.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentalHistory.add(rental);
    }

    /**
     * Gets the customer's rental history.
     * @return An unmodifiable list of rentals.
     */
    public List<Rental> getRentalHistory() {
        return Collections.unmodifiableList(rentalHistory);
    }
}

/**
 * Represents a car rental agreement.
 */
 class Rental {
    private final Customer customer;
    private final Car car;
    private final LocalDate startDate;
    private final LocalDate dueDate;
    private LocalDate backDate; // null until car is returned
    private final double dailyPrice; // stored at rental time

    /**
     * Constructs a Rental instance.
     * @param customer The customer renting the car.
     * @param car The car being rented.
     * @param startDate The start date of the rental.
     * @param dueDate The due date for car return.
     */
public Rental() {
    }
    public Rental(Customer customer, Car car, LocalDate startDate, LocalDate dueDate) {
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.dailyPrice = car.getDailyPrice();
    }

    // Getters
    public Customer getCustomer() {
        return customer;
    }

    public Car getCar() {
        return car;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getBackDate() {
        return backDate;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * Sets the back date when the car is returned.
     * @param backDate The actual return date.
     */
    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
    }
}

/**
 * Manages the car rental store operations.
 */
 class Store {
    private final List<Car> cars = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();

    /**
     * Adds a car to the store.
     * @param car The car to add.
     */
public Store() {
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Adds a customer to the store.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    /**
     * Rents a car to a customer.
     * @param customer The customer renting the car.
     * @param car The car to rent.
     * @param startDate The start date of the rental.
     * @param dueDate The due date for return.
     * @return The created Rental object.
     * @throws IllegalStateException If the car is not available.
     */
    public Rental rentCar(Customer customer, Car car, LocalDate startDate, LocalDate dueDate) {
        if (car.getCurrentRental() != null) {
            throw new IllegalStateException("Car is not available");
        }
        Rental rental = new Rental(customer, car, startDate, dueDate);
        car.setCurrentRental(rental);
        customer.addRental(rental);
        rentals.add(rental);
        return rental;
    }

    /**
     * Returns a rented car and updates the rental record.
     * @param rental The rental record to update.
     * @param backDate The actual return date.
     * @throws IllegalStateException If the car is already returned.
     */
    public void returnCar(Rental rental, LocalDate backDate) {
        if (rental.getBackDate() != null) {
            throw new IllegalStateException("Rental already returned");
        }
        rental.setBackDate(backDate);
        rental.getCar().setCurrentRental(null);
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price in ascending order. 
     *         Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getCurrentRental() == null) {
                availableCars.add(car);
            }
        }
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates total revenue from all completed rentals.
     * Revenue = rental days * car's daily price (at rental time).
     * Same-day returns count as 1 day rental.
     * @return Total revenue. Returns 0.0 if no completed rentals exist.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (rental.getBackDate() != null) {
                long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate());
                if (days == 0) {
                    total += rental.getDailyPrice();
                } else {
                    total += days * rental.getDailyPrice();
                }
            }
        }
        return total;
    }

    /**
     * Lists customers with overdue rentals (not returned past due date).
     * @return List of distinct customers with overdue rentals. 
     *         Returns an empty list if no overdue rentals exist.
     */
    public List<Customer> listOverdueCustomers() {
        Set<Customer> overdueCustomers = new HashSet<>();
        LocalDate now = LocalDate.now();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && rental.getDueDate().isBefore(now)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Calculates the average daily price of all cars in the store.
     * @return The average daily price. Returns 0.0 if store has no cars.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return sum / cars.size();
    }

    /**
     * Counts rentals per customer (both active and completed).
     * @return Map of customers to their rental counts. 
     *         Returns an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countRentalsPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            countMap.put(customer, countMap.getOrDefault(customer, 0) + 1);
        }
        return countMap;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:36:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
