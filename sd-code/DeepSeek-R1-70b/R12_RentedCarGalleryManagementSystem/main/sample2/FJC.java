import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents a Car in the store with plate, model, and daily price.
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
 * Represents a Customer with name, surname, and address.
 */
class Customer {
    private String name;
    private String surname;
    private String address;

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
}

/**
 * Represents a Rental of a car with associated customer and dates.
 */
class Rental {
    private Car car;
    private Customer customer;
    private LocalDate rentDate;
    private LocalDate dueDate;
    private LocalDate backDate;

    public Rental() {}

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

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate = rentDate;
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
 * Represents the Store with methods to manage cars, customers, and rentals.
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
     * Adds a new car to the store.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        this.cars.add(car);
    }

    /**
     * Adds a new customer to the store.
     * @param customer The customer to add.
     */
    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    /**
     * Rents a car to a customer.
     * @param customer The renting customer.
     * @param car The car to rent.
     * @param rentDate The start date of the rental.
     * @param dueDate The expected return date.
     */
    public void rentCar(Customer customer, Car car, LocalDate rentDate, LocalDate dueDate) {
        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setRentDate(rentDate);
        rental.setDueDate(dueDate);
        rental.setBackDate(null);
        this.rentals.add(rental);
    }

    /**
     * Returns a rented car.
     * @param rental The rental to be returned.
     * @param backDate The actual return date.
     */
    public void returnCar(Rental rental, LocalDate backDate) {
        rental.setBackDate(backDate);
    }

    /**
     * Identifies available cars in the store, sorted by daily price.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            boolean isAvailable = true;
            for (Rental rental : rentals) {
                if (rental.getCar().equals(car) && rental.getBackDate() == null) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) {
                availableCars.add(car);
            }
        }
        availableCars.sort(Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates the total revenue generated by all completed rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getBackDate() != null) {
                long days = java.time.temporal.ChronoUnit.DAYS.between(rental.getRentDate(), rental.getBackDate());
                totalRevenue += days * rental.getCar().getDailyPrice();
            }
        }
        return totalRevenue;
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        Set<Customer> overdueCustomers = new HashSet<>();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && rental.getDueDate().isBefore(today)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if there are no cars.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double sum = cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return sum / cars.size();
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers to their rental counts.
     */
    public Map<Customer, Integer> countRentalsPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0) + 1);
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:18:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
