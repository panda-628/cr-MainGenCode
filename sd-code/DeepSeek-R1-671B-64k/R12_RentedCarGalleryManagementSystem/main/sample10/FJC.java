import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car available for rental in the store.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private List<Rental> rentals = new ArrayList<>();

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

    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Adds a rental to this car's rental history and maintains bidirectional relationship.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCar(this);
        }
    }

    /**
     * Removes a rental from this car's rental history and maintains bidirectional relationship.
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rental != null && rentals.contains(rental)) {
            rentals.remove(rental);
            rental.setCar(null);
        }
    }
}

/**
 * Represents a customer who rents cars from the store.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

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

    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Adds a rental to this customer's rental history and maintains bidirectional relationship.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from this customer's rental history and maintains bidirectional relationship.
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rental != null && rentals.contains(rental)) {
            rentals.remove(rental);
            rental.setCustomer(null);
        }
    }
}

/**
 * Represents a car rental transaction between a customer and the store.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;

public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        setCar(car);
        setCustomer(customer);
        this.startDate = startDate;
        this.dueDate = dueDate;
    }

    // Getters and setters
    public Car getCar() {
        return car;
    }

    /**
     * Sets the car for this rental and maintains bidirectional relationship.
     * @param car The car to associate with this rental
     */
    public void setCar(Car car) {
        if (this.car != null) {
            this.car.removeRental(this);
        }
        this.car = car;
        if (car != null) {
            car.addRental(this);
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and maintains bidirectional relationship.
     * @param customer The customer to associate with this rental
     */
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.removeRental(this);
        }
        this.customer = customer;
        if (customer != null) {
            customer.addRental(this);
        }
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
 * Represents a car rental store with inventory and rental management capabilities.
 */
 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    // Methods to manage cars and customers
public Store() {
    }
    public List<Car> getCars() {
        return cars;
    }

    public void addCar(Car car) {
        if (car != null && !cars.contains(car)) {
            cars.add(car);
        }
    }

    public void removeCar(Car car) {
        if (car != null) {
            cars.remove(car);
        }
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        if (customer != null && !customers.contains(customer)) {
            customers.add(customer);
        }
    }

    public void removeCustomer(Customer customer) {
        if (customer != null) {
            customers.remove(customer);
        }
    }

    /**
     * Identifies available cars in the store sorted by daily price.
     * A car is available if it has no active rental (backDate is null).
     *
     * @return A list of available cars sorted by daily price in ascending order, 
     *         or an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> car.getRentals().stream().noneMatch(r -> r.getBackDate() == null))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates total revenue generated by all completed rentals.
     * Revenue for each rental is computed as: (rental days) × (car's daily price).
     * Only rentals with a backDate set are considered completed.
     *
     * @return Total revenue from all completed rentals, 0.0 if there are none.
     */
    public double calculateTotalRevenue() {
        return cars.stream()
                .flatMap(car -> car.getRentals().stream())
                .filter(rental -> rental.getBackDate() != null)
                .mapToDouble(rental -> {
                    long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate()) + 1;
                    return days * rental.getCar().getDailyPrice();
                })
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * A rental is overdue if: backDate is not set (still active) and current date is after dueDate.
     *
     * @return List of customers with at least one overdue rental, 
     *         or an empty list if none exist.
     */
    public List<Customer> listCustomersWithOverdueRentals() {
        LocalDate today = LocalDate.now();
        return customers.stream()
                .filter(customer -> customer.getRentals().stream()
                        .anyMatch(rental -> rental.getBackDate() == null && today.isAfter(rental.getDueDate())))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the average daily price of all cars in the store.
     *
     * @return Average daily price of cars, or 0.0 if there are no cars.
     */
    public double averageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double total = cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return total / cars.size();
    }

    /**
     * Counts the number of cars rented per customer.
     * Only customers with at least one rental are included.
     *
     * @return Map where keys are customers and values are their rental counts, 
     *         or an empty map if no rentals exist.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return customers.stream()
                .filter(customer -> !customer.getRentals().isEmpty())
                .collect(Collectors.toMap(
                        customer -> customer,
                        customer -> customer.getRentals().size()
                ));
    }

    /**
     * Creates a new rental agreement for a customer.
     * Ensures the car is available before renting.
     *
     * @param car Car to be rented
     * @param customer Customer renting the car
     * @param startDate Rental start date
     * @param dueDate Scheduled return date
     * @throws IllegalStateException If the car is not available for rent
     */
    public void createRental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        boolean isCarAvailable = car.getRentals().stream().noneMatch(r -> r.getBackDate() == null);
        if (!isCarAvailable) {
            throw new IllegalStateException("Car is already rented");
        }
        Rental rental = new Rental(car, customer, startDate, dueDate);
    }

    /**
     * Marks a rental as returned by setting its backDate.
     *
     * @param rental Rental to mark as returned
     * @param backDate Actual return date
     * @throws IllegalArgumentException If rental or backDate is null, or backDate is before startDate
     */
    public void returnRental(Rental rental, LocalDate backDate) {
        if (rental == null || backDate == null) {
            throw new IllegalArgumentException("Rental and backDate must not be null");
        }
        if (backDate.isBefore(rental.getStartDate())) {
            throw new IllegalArgumentException("Back date cannot be before start date");
        }
        rental.setBackDate(backDate);
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:48:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
