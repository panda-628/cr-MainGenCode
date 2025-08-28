import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car in the gallery.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private boolean isRented;

    /**
     * Constructs a new Car.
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

    /**
     * Gets the plate number of the car.
     * @return The plate number of the car.
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Sets the plate number of the car.
     * @param plate The plate number of the car.
     */
    public void setPlate(String plate) {
        this.plate = plate;
    }

    /**
     * Gets the model of the car.
     * @return The model of the car.
     */
    public String getModel() {
        return model;
    }

    /**
     * Sets the model of the car.
     * @param model The model of the car.
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Gets the daily price of the car.
     * @return The daily price of the car.
     */
    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * Sets the daily price of the car.
     * @param dailyPrice The daily price of the car.
     */
    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    /**
     * Checks if the car is currently rented.
     * @return true if the car is rented, false otherwise.
     */
    public boolean isRented() {
        return isRented;
    }

    /**
     * Sets the rental status of the car.
     * @param rented The rental status of the car.
     */
    public void setRented(boolean rented) {
        this.isRented = rented;
    }
}

/**
 * Represents a customer with rental records.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentalRecords;

    /**
     * Constructs a new Customer.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     */
public Customer() {
        this.rentalRecords = new ArrayList<>();
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentalRecords = new ArrayList<>();
    }

    /**
     * Gets the name of the customer.
     * @return The name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the customer.
     * @param name The name of the customer.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the surname of the customer.
     * @return The surname of the customer.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the surname of the customer.
     * @param surname The surname of the customer.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Gets the address of the customer.
     * @return The address of the customer.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the customer.
     * @param address The address of the customer.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the rental records of the customer.
     * @return The rental records of the customer.
     */
    public List<Rental> getRentalRecords() {
        return rentalRecords;
    }

    /**
     * Adds a rental record to the customer.
     * @param rental The rental record to add.
     */
    public void addRentalRecord(Rental rental) {
        rentalRecords.add(rental);
    }

    /**
     * Removes a rental record from the customer.
     * @param rental The rental record to remove.
     */
    public void removeRentalRecord(Rental rental) {
        rentalRecords.remove(rental);
    }
}

/**
 * Represents a rental with car, customer, start date, end date, and overdue status.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean overdue;

    /**
     * Constructs a new Rental.
     * @param car The car rented.
     * @param customer The customer who rented the car.
     * @param startDate The start date of the rental.
     * @param endDate The end date of the rental.
     */
public Rental() {
        this.overdue = false;
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate endDate) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.overdue = false;
    }

    /**
     * Gets the car rented.
     * @return The car rented.
     */
    public Car getCar() {
        return car;
    }

    /**
     * Sets the car rented.
     * @param car The car rented.
     */
    public void setCar(Car car) {
        this.car = car;
    }

    /**
     * Gets the customer who rented the car.
     * @return The customer who rented the car.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer who rented the car.
     * @param customer The customer who rented the car.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Gets the start date of the rental.
     * @return The start date of the rental.
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date of the rental.
     * @param startDate The start date of the rental.
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the end date of the rental.
     * @return The end date of the rental.
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date of the rental.
     * @param endDate The end date of the rental.
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Checks if the rental is overdue.
     * @return true if the rental is overdue, false otherwise.
     */
    public boolean isOverdue() {
        return overdue;
    }

    /**
     * Sets the overdue status of the rental.
     * @param overdue The overdue status of the rental.
     */
    public void setOverdue(boolean overdue) {
        this.overdue = overdue;
    }

    /**
     * Calculates the duration of the rental in days.
     * @return The duration of the rental in days.
     */
    public int getDuration() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
    }
}

/**
 * Manages the cars and rentals in the store.
 */
 class Store {
    private List<Car> cars;
    private List<Rental> rentals;

    /**
     * Constructs a new Store.
     */
    public Store() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a car to the store.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        cars.add(car);
    }

    /**
     * Removes a car from the store.
     * @param car The car to remove.
     */
    public void removeCar(Car car) {
        cars.remove(car);
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> !car.isRented())
                .sorted(Comparator.comparing(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getDuration() * rental.getCar().getDailyPrice())
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        return rentals.stream()
                .filter(rental -> rental.isOverdue())
                .map(Rental::getCustomer)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double determineAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return A map of customers and their respective rental counts.
     */
    public Map<Customer, Integer> countRentalPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            rentalCounts.put(rental.getCustomer(), rentalCounts.getOrDefault(rental.getCustomer(), 0) + 1);
        }
        return rentalCounts;
    }

    /**
     * Submits a rental by marking the car as rented and updating the rental records.
     * @param car The car to rent.
     * @param customer The customer who is renting the car.
     * @param startDate The start date of the rental.
     * @param endDate The end date of the rental.
     * @return A message indicating the result of the rental submission.
     */
    public String submitRental(Car car, Customer customer, LocalDate startDate, LocalDate endDate) {
        if (car.isRented()) {
            return "Car is already rented.";
        }
        car.setRented(true);
        Rental rental = new Rental(car, customer, startDate, endDate);
        rentals.add(rental);
        customer.addRentalRecord(rental);
        return "Rental submitted successfully.";
    }

    /**
     * Marks a rental as returned by unmarking the car as rented and updating the rental records.
     * @param car The car that was rented.
     * @param customer The customer who rented the car.
     * @return A message indicating the result of the return submission.
     */
    public String submitReturn(Car car, Customer customer) {
        if (!car.isRented()) {
            return "Car is not rented.";
        }
        car.setRented(false);
        Rental rental = rentals.stream()
                .filter(r -> r.getCar().getPlate().equals(car.getPlate()) && r.getCustomer().equals(customer))
                .findFirst()
                .orElse(null);
        if (rental != null) {
            rentals.remove(rental);
            customer.removeRentalRecord(rental);
            if (LocalDate.now().isAfter(rental.getEndDate())) {
                rental.setOverdue(true);
            }
        }
        return "Return submitted successfully.";
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:40:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
