import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car in the car rental system.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    public Car() {}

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
}

/**
 * Represents a customer of the car rental system.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

    public Customer() {}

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
     * Adds a rental to this customer and sets the back-reference.
     * @param rental The rental to be added
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from this customer and clears the back-reference.
     * @param rental The rental to be removed
     */
    public void removeRental(Rental rental) {
        if (rentals.contains(rental)) {
            rentals.remove(rental);
            rental.setCustomer(null);
        }
    }
}

/**
 * Represents a car rental transaction between a customer and a car.
 */
 class Rental {
    private Customer customer;
    private Car car;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private double dailyRate;

    public Rental() {}

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and updates bidirectional references.
     * @param customer The customer renting the car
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

    public LocalDate getBackDate() {
        return backDate;
    }

    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }
}

/**
 * Manages the car rental system including cars, customers, and rentals.
 */
 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public Store() {
    }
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
     * Adds a car to the store.
     * @param car The car to be added
     */
    public void addCar(Car car) {
        if (!cars.contains(car)) {
            cars.add(car);
        }
    }

    /**
     * Removes a car from the store.
     * @param car The car to be removed
     */
    public void removeCar(Car car) {
        cars.remove(car);
    }

    /**
     * Adds a customer to the store.
     * @param customer The customer to be added
     */
    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    /**
     * Removes a customer from the store.
     * @param customer The customer to be removed
     */
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    /**
     * Adds a rental to the store and updates bidirectional references.
     * @param rental The rental to be added
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            if (rental.getCustomer() != null) {
                rental.getCustomer().addRental(rental);
            }
        }
    }

    /**
     * Removes a rental from the store and updates bidirectional references.
     * @param rental The rental to be removed
     */
    public void removeRental(Rental rental) {
        if (rentals.contains(rental)) {
            rentals.remove(rental);
            if (rental.getCustomer() != null) {
                rental.getCustomer().removeRental(rental);
            }
        }
    }

    /**
     * Identifies available cars in the store sorted by daily price.
     * A car is available if it is not currently rented (no active rental with null backDate).
     * @return A list of available cars sorted by daily price in ascending order.
     *         Returns an empty list if no cars are available.
     */
    public List<Car> identifyAvailableCars() {
        Set<Car> rentedCars = rentals.stream()
            .filter(rental -> rental.getBackDate() == null)
            .map(Rental::getCar)
            .collect(Collectors.toSet());

        return cars.stream()
            .filter(car -> !rentedCars.contains(car))
            .sorted(Comparator.comparingDouble(Car::getDailyPrice))
            .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all completed rentals.
     * Revenue is calculated as (number of days rented) × daily rate for each completed rental.
     * @return Total revenue from all completed rentals. Returns 0.0 if no revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
            .filter(rental -> rental.getBackDate() != null)
            .mapToDouble(rental -> {
                long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate()) + 1;
                return days * rental.getDailyRate();
            })
            .sum();
    }

    /**
     * Lists customers with overdue rentals based on current date.
     * A rental is overdue if backDate is null and current date is after dueDate.
     * @param currentDate The date to check for overdue rentals (format: yyyy-MM-dd)
     * @return List of customers with overdue rentals. Returns empty list if none.
     */
    public List<Customer> listCustomersWithOverdueRentals(LocalDate currentDate) {
        return rentals.stream()
            .filter(rental -> rental.getBackDate() == null)
            .filter(rental -> currentDate.isAfter(rental.getDueDate()))
            .map(Rental::getCustomer)
            .distinct()
            .collect(Collectors.toList());
    }

    /**
     * Calculates the average daily price of all cars in the store.
     * @return Average daily price. Returns 0.0 if no cars exist.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
            .mapToDouble(Car::getDailyPrice)
            .average()
            .getAsDouble();
    }

    /**
     * Counts the number of rental transactions per customer.
     * @return Map of customers to their rental counts. Returns empty map if none.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        return rentals.stream()
            .collect(Collectors.groupingBy(
                Rental::getCustomer,
                Collectors.summingInt(r -> 1)
            ));
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:37:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
