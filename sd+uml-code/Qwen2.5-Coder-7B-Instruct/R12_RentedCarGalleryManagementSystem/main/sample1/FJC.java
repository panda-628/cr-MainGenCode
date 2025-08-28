import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a car in the gallery.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    /**
     * Gets the plate of the car.
     * @return The plate of the car.
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Sets the plate of the car.
     * @param plate The plate of the car.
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
}

/**
 * Represents a customer's rental record.
 */
class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    /**
     * Gets the rental date.
     * @return The rental date.
     */
    public Date getRentalDate() {
        return rentalDate;
    }

    /**
     * Sets the rental date.
     * @param rentalDate The rental date.
     */
    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    /**
     * Gets the due date.
     * @return The due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date.
     * @param dueDate The due date.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the back date.
     * @return The back date.
     */
    public Date getBackDate() {
        return backDate;
    }

    /**
     * Sets the back date.
     * @param backDate The back date.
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
     * @param totalPrice The total price of the rental.
     */
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * Gets the leasing terms.
     * @return The leasing terms.
     */
    public String getLeasingTerms() {
        return leasingTerms;
    }

    /**
     * Sets the leasing terms.
     * @param leasingTerms The leasing terms.
     */
    public void setLeasingTerms(String leasingTerms) {
        this.leasingTerms = leasingTerms;
    }

    /**
     * Gets the car associated with the rental.
     * @return The car associated with the rental.
     */
    public Car getCar() {
        return car;
    }

    /**
     * Sets the car associated with the rental.
     * @param car The car associated with the rental.
     */
    public void setCar(Car car) {
        this.car = car;
    }

    /**
     * Gets the customer associated with the rental.
     * @return The customer associated with the rental.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer associated with the rental.
     * @param customer The customer associated with the rental.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

/**
 * Represents a customer's information.
 */
class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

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
     * Gets the plate of the rented car.
     * @return The plate of the rented car.
     */
    public String getRentedCarPlate() {
        return rentedCarPlate;
    }

    /**
     * Sets the plate of the rented car.
     * @param rentedCarPlate The plate of the rented car.
     */
    public void setRentedCarPlate(String rentedCarPlate) {
        this.rentedCarPlate = rentedCarPlate;
    }
}

/**
 * Represents an overdue notice to a customer.
 */
class OverdueNotice {
    private Customer customer;

    /**
     * Sends an overdue notice to the customer.
     * @param customer The customer to receive the notice.
     */
    public void sendNoticeTo(Customer customer) {
        // Implementation to send notice
    }
}

/**
 * Represents a store with cars, rentals, and notices.
 */
class Store {
    private List<Car> cars;
    private List<Rental> rentals;
    private List<OverdueNotice> notices;

    /**
     * Initializes a new instance of the Store class.
     */
    public Store() {
        cars = new ArrayList<>();
        rentals = new ArrayList<>();
        notices = new ArrayList<>();
    }

    /**
     * Identifies available cars in the store. A car is available if it is not currently rented.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            boolean isAvailable = true;
            for (Rental rental : rentals) {
                if (rental.getCar().getPlate().equals(car.getPlate())) {
                    if (rental.getBackDate() == null) {
                        isAvailable = false;
                        break;
                    }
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
     * Calculates the total revenue generated by all rentals in the store.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTotalPrice();
        }
        return totalRevenue;
    }

    /**
     * Lists customers with overdue rentals.
     * @param currentDate The current date.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        List<Customer> overdueCustomers = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String currentDateStr = dateFormat.format(currentDate);
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && rental.getDueDate() != null && rental.getDueDate().before(currentDate)) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return overdueCustomers;
    }

    /**
     * Determines the average daily price of cars in the store.
     * @return The average daily price.
     */
    public double determineAverageDailyPrice() {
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
2025-06-28 21:47:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
