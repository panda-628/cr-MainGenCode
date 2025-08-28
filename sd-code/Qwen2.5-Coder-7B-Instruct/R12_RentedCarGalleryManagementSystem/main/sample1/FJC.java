import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a car with properties like plate, model, and daily price.
 */
 class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    /**
     * Constructs a Car with the specified plate, model, and daily price.
     * @param plate The plate number of the car.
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
}

/**
 * Represents a rental agreement with properties like the car, the customer, the start date, and the due date.
 */
 class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;

    /**
     * Constructs a Rental with the specified car, customer, start date, and due date.
     * @param car The car involved in the rental.
     * @param customer The customer renting the car.
     * @param startDate The start date of the rental.
     * @param dueDate The due date of the rental.
     */
public Rental() {
    }
    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate dueDate) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.dueDate = dueDate;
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
 * Represents a customer with properties like name, surname, address, and the plate of the rented car.
 */
 class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

    /**
     * Constructs a Customer with the specified name, surname, address, and rented car plate.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     * @param rentedCarPlate The plate of the rented car.
     */
public Customer() {
    }
    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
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

    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }
}

/**
 * Manages the car rentals in the store.
 */
 class StoreManager {
    private List<Car> cars;
    private List<Rental> rentals;

    /**
     * Constructs a StoreManager with an empty list of cars and rentals.
     */
    public StoreManager() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price.
     */
    public List<Car> identifyAvailableCars() {
        return cars.stream()
                .filter(car -> rentals.stream().noneMatch(rental -> rental.getCar().getPlate().equals(car.getPlate())))
                .sorted(Comparator.comparing(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total revenue generated by all rentals in the store.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getCar().getDailyPrice() * (rental.getBackDate() != null ? 
                        rental.getBackDate().toEpochDay() - rental.getStartDate().toEpochDay() : 
                        LocalDate.now().toEpochDay() - rental.getStartDate().toEpochDay()))
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @return An empty list if no overdue customers exist.
     */
    public List<Customer> listOverdueRentals() {
        return rentals.stream()
                .filter(rental -> rental.getBackDate() == null && LocalDate.now().isAfter(rental.getDueDate()))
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
        return cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Counts the number of cars rented per customer.
     * @return An empty map if no customers have rented cars.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> countMap = new HashMap<>();
        for (Rental rental : rentals) {
            countMap.put(rental.getCustomer(), countMap.getOrDefault(rental.getCustomer(), 0) + 1);
        }
        return countMap;
    }

    // Getters and Setters for cars and rentals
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
}
/*=== COMPILE LOG ===
2025-06-29 23:39:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
