import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a car in the store with rental status tracking.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean rented;

    public Car() {}

    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.rented = false;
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
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(plate, car.plate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plate);
    }
}

/**
 * Represents a customer with rental history.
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

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the customer's history and sets back-reference.
     * @param rental Rental to add
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from the customer's history and clears back-reference.
     * @param rental Rental to remove
     */
    public void removeRental(Rental rental) {
        if (rental != null && rentals.remove(rental)) {
            rental.setCustomer(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(name, customer.name) &&
               Objects.equals(surname, customer.surname) &&
               Objects.equals(address, customer.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, address);
    }
}

/**
 * Represents a car rental agreement with bidirectional relationships.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;

    public Rental() {}

    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        setCar(car);
        setCustomer(customer);
        this.startDate = startDate;
        this.dueDate = dueDate;
    }

    // Getters and Setters
    public Car getCar() {
        return car;
    }

    /**
     * Sets the rented car and updates rental status bidirectionally.
     * @param car Car to rent (null to clear)
     */
    public void setCar(Car car) {
        if (this.car == car) return;
        Car previousCar = this.car;
        this.car = car;
        
        if (previousCar != null) {
            previousCar.setRented(false);
        }
        if (car != null) {
            car.setRented(backDate == null);
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the renting customer and updates back-references.
     * @param customer Renting customer (null to clear)
     */
    public void setCustomer(Customer customer) {
        if (this.customer == customer) return;
        Customer previousCustomer = this.customer;
        this.customer = customer;
        
        if (previousCustomer != null) {
            previousCustomer.removeRental(this);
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

    public LocalDate getBackDate() {
        return backDate;
    }

    /**
     * Sets the car return date and updates car availability.
     * @param backDate Actual return date (null for active rental)
     */
    public void setBackDate(LocalDate backDate) {
        this.backDate = backDate;
        if (car != null) {
            car.setRented(backDate == null);
        }
    }
}

/**
 * Manages store operations including car inventory and rentals.
 */
 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    // Getters and Setters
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
     * Identifies available cars in the store sorted by daily price.
     * A car is available if it is not currently rented.
     *
     * @return List of available cars sorted by daily price (ascending)
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!car.isRented()) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates total revenue from completed rentals.
     * Revenue = rental days × daily car price. Only rentals with backDate count.
     *
     * @return Total revenue as double
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getBackDate() != null) {
                long days = ChronoUnit.DAYS.between(
                    rental.getStartDate(), rental.getBackDate()
                );
                totalRevenue += days * rental.getCar().getDailyPrice();
            }
        }
        return totalRevenue;
    }

    /**
     * Finds customers with overdue rentals (active rentals past due date).
     * Uses current system date for comparison.
     *
     * @return List of customers with overdue rentals (no duplicates)
     */
    public List<Customer> listCustomersWithOverdueRentals() {
        List<Customer> overdueCustomers = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && 
                today.isAfter(rental.getDueDate())) {
                Customer customer = rental.getCustomer();
                if (!overdueCustomers.contains(customer)) {
                    overdueCustomers.add(customer);
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Computes average daily price across all cars in inventory.
     *
     * @return Average price, or 0.0 if no cars exist
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) return 0.0;
        double total = 0.0;
        for (Car car : cars) {
            total += car.getDailyPrice();
        }
        return total / cars.size();
    }

    /**
     * Counts rental frequency per customer.
     *
     * @return Map where key=customer, value=number of rentals
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCountMap = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCountMap.put(
                customer, 
                rentalCountMap.getOrDefault(customer, 0) + 1
            );
        }
        return rentalCountMap;
    }
}
/*=== COMPILE LOG ===
2025-07-01 16:35:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
