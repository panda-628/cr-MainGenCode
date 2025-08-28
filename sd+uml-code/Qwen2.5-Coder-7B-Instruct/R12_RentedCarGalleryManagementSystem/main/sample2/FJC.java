import java.util.*;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a car in the store.
 */
 class Car implements Serializable {
    private String plate;
    private String model;
    private double dailyPrice;

    /**
     * Constructs a Car object with the given plate, model, and daily price.
     * @param plate The license plate of the car.
     * @param model The model of the car.
     * @param dailyPrice The daily rental price of the car.
     */
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    /**
     * Gets the license plate of the car.
     * @return The license plate of the car.
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Sets the license plate of the car.
     * @param plate The new license plate of the car.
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
     * @param model The new model of the car.
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Gets the daily rental price of the car.
     * @return The daily rental price of the car.
     */
    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * Sets the daily rental price of the car.
     * @param dailyPrice The new daily rental price of the car.
     */
    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
}

/**
 * Represents a customer renting a car.
 */
 class Customer implements Serializable {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

    /**
     * Constructs a Customer object with the given name, surname, address, and rented car plate.
     * @param name The name of the customer.
     * @param surname The surname of the customer.
     * @param address The address of the customer.
     * @param rentedCarPlate The license plate of the rented car.
     */
    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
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
     * @param name The new name of the customer.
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
     * @param surname The new surname of the customer.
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
     * @param address The new address of the customer.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the license plate of the rented car.
     * @return The license plate of the rented car.
     */
    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    /**
     * Sets the license plate of the rented car.
     * @param rentedCarPlate The new license plate of the rented car.
     */
    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }
}

/**
 * Represents a rental transaction.
 */
 class Rental implements Serializable {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    /**
     * Constructs a Rental object with the given details.
     * @param rentalDate The date the car was rented.
     * @param dueDate The due date for returning the car.
     * @param backDate The date the car was returned.
     * @param totalPrice The total price of the rental.
     * @param leasingTerms The leasing terms of the rental.
     * @param car The car rented.
     * @param customer The customer who rented the car.
     */
    public Rental(Date rentalDate, Date dueDate, Date backDate, double totalPrice, String leasingTerms, Car car, Customer customer) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.backDate = backDate;
        this.totalPrice = totalPrice;
        this.leasingTerms = leasingTerms;
        this.car = car;
        this.customer = customer;
    }

    /**
     * Gets the date the car was rented.
     * @return The date the car was rented.
     */
    public Date getRentalDate() {
        return rentalDate;
    }

    /**
     * Sets the date the car was rented.
     * @param rentalDate The new date the car was rented.
     */
    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    /**
     * Gets the due date for returning the car.
     * @return The due date for returning the car.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date for returning the car.
     * @param dueDate The new due date for returning the car.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the date the car was returned.
     * @return The date the car was returned.
     */
    public Date getBackDate() {
        return backDate;
    }

    /**
     * Sets the date the car was returned.
     * @param backDate The new date the car was returned.
     */
    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    /**
     * Gets the total price of the rental.
     * @return The total price of the rental.
     */
    public double getTotalPrice() {
        return totalPrice;
    }

    /**
     * Sets the total price of the rental.
     * @param totalPrice The new total price of the rental.
     */
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * Gets the leasing terms of the rental.
     * @return The leasing terms of the rental.
     */
    public String getLeasingTerms() {
        return leasingTerms;
    }

    /**
     * Sets the leasing terms of the rental.
     * @param leasingTerms The new leasing terms of the rental.
     */
    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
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
     * @param car The new car rented.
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
     * @param customer The new customer who rented the car.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents an overdue notice for a customer.
 */
 class OverdueNotice implements Serializable {
    private Customer customer;

    /**
     * Constructs an OverdueNotice object with the given customer.
     * @param customer The customer who has an overdue rental.
     */
    public OverdueNotice(Customer customer) {
        this.customer = customer;
    }

    /**
     * Sends an overdue notice to the customer.
     * @param customer The customer to send the notice to.
     */
    public void sendNoticeTo(Customer customer) {
        // Logic to send notice
        System.out.println("Overdue notice sent to: " + customer.getName());
    }
}

/**
 * Represents a store with cars, rentals, and overdue notices.
 */
 class Store implements Serializable {
    private List<Car> cars;
    private List<Rental> rentals;
    private List<OverdueNotice> notices;

    /**
     * Constructs a Store object with the given cars, rentals, and notices.
     * @param cars The list of cars in the store.
     * @param rentals The list of rentals in the store.
     * @param notices The list of overdue notices in the store.
     */
    public Store(List<Car> cars, List<Rental> rentals, List<OverdueNotice> notices) {
        this.cars = cars;
        this.rentals = rentals;
        this.notices = notices;
    }

    /**
     * Identifies available cars in the store.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = cars.stream()
                .filter(car -> rentals.stream().noneMatch(rental -> rental.getCar().getPlate().equals(car.getPlate())))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .toList();
        return availableCars;
    }

    /**
     * Calculates the total revenue generated by all rentals in the store.
     * @return The total revenue generated by all rentals.
     */
    public double calculateTotalRevenue() {
        return rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Lists customers with overdue rentals.
     * @param currentDate The current date.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> overdueCustomers = rentals.stream()
                .filter(rental -> rental.getBackDate() == null && rental.getDueDate().before(currentDate))
                .map(Rental::getCustomer)
                .toList();
        return overdueCustomers;
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price of cars.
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
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> rentalCounts = new HashMap<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getCustomer();
            rentalCounts.put(customer, rentalCounts.getOrDefault(customer, 0) + 1);
        }
        return rentalCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:41:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
