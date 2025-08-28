import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car in the rental system with plate number, model, and daily price.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    public Car() {
    }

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
 * Represents a customer with personal information and rental history.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentals = new ArrayList<>();

    public Customer() {
    }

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

    /**
     * Adds a rental to this customer's history and maintains bidirectional relationship.
     *
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            if (rental.getCustomer() != this) {
                rental.setCustomer(this);
            }
        }
    }

    /**
     * Removes a rental from this customer's history and maintains bidirectional relationship.
     *
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rentals.remove(rental)) {
            if (rental.getCustomer() == this) {
                rental.setCustomer(null);
            }
        }
    }
}

/**
 * Represents a car rental agreement between a customer and the store.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String leasingTerms;

    public Rental() {
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and maintains bidirectional relationship.
     *
     * @param customer The customer associated with this rental
     */
    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer prevCustomer = this.customer;
        this.customer = customer;
        if (prevCustomer != null) {
            prevCustomer.removeRental(this);
        }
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

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getLeasingTerms() {
        return leasingTerms;
    }

    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }
}

/**
 * Manages the car rental store operations including cars, customers, and rentals.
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
     * Adds a car to the store's inventory.
     *
     * @param car The car to add
     */
    public void addCar(Car car) {
        if (!cars.contains(car)) {
            cars.add(car);
        }
    }

    /**
     * Removes a car from the store's inventory.
     *
     * @param car The car to remove
     */
    public void removeCar(Car car) {
        cars.remove(car);
    }

    /**
     * Adds a customer to the store's records.
     *
     * @param customer The customer to add
     */
    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }

    /**
     * Removes a customer from the store's records.
     *
     * @param customer The customer to remove
     */
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    /**
     * Adds a rental agreement to the store's records and maintains bidirectional relationships.
     *
     * @param rental The rental to add
     * @throws IllegalStateException if the car is not available
     */
    public void addRental(Rental rental) {
        if (!isCarAvailable(rental.getCar())) {
            throw new IllegalStateException("Car is currently rented");
        }
        if (!rentals.contains(rental)) {
            rentals.add(rental);
        }
        if (!customers.contains(rental.getCustomer())) {
            addCustomer(rental.getCustomer());
        }
    }

    /**
     * Marks a rental as returned by setting its return date.
     *
     * @param rental The rental to mark as returned
     * @param returnDate The date the car was returned
     * @throws IllegalStateException if rental is not found or already returned
     */
    public void returnRental(Rental rental, LocalDate returnDate) {
        if (!rentals.contains(rental)) {
            throw new IllegalStateException("Rental not found");
        }
        if (rental.getReturnDate() != null) {
            throw new IllegalStateException("Car already returned");
        }
        rental.setReturnDate(returnDate);
    }

    private boolean isCarAvailable(Car car) {
        return rentals.stream()
                .noneMatch(r -> r.getCar().equals(car) && r.getReturnDate() == null);
    }

    /**
     * Identifies available cars in the store.
     * A car is available if it is not currently rented.
     *
     * @return A list of available cars sorted by daily price in ascending order,
     *         or an empty list if no available cars exist.
     */
    public List<Car> identifyAvailableCars() {
        Set<Car> rentedCars = rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .map(Rental::getCar)
                .collect(Collectors.toSet());
        
        return cars.stream()
                .filter(car -> !rentedCars.contains(car))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates total revenue generated by all completed rentals.
     *
     * @return Total revenue as a double value
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .filter(r -> r.getReturnDate() != null)
                .mapToDouble(r -> {
                    long days = ChronoUnit.DAYS.between(r.getStartDate(), r.getReturnDate());
                    return days * r.getCar().getDailyPrice();
                })
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * A rental is overdue if the return date is null and current date is past due date.
     *
     * @return List of customers with overdue rentals,
     *         or an empty list if no overdue customers exist.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        return rentals.stream()
                .filter(r -> r.getReturnDate() == null && today.isAfter(r.getDueDate()))
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Calculates the average daily price of all cars in the store.
     *
     * @return Average daily price as double, or 0.0 if no cars exist
     */
    public double averageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .getAsDouble();
    }

    /**
     * Counts number of cars rented per customer.
     *
     * @return Map with customers as keys and rental counts as values,
     *         or an empty map if no rentals exist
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
2025-07-01 16:36:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
