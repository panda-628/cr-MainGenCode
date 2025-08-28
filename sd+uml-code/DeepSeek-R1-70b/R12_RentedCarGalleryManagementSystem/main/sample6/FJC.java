import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a store with cars, rentals, and notices.
 */
class Store {
    private List<Car> cars;
    private List<Rental> rentals;
    private List<OverdueNotice> notices;

    public Store() {
        this.cars = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.notices = new ArrayList<>();
    }

    /**
     * Adds a car to the store.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        this.cars.add(car);
    }

    /**
     * Adds a rental to the store.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    /**
     * Adds an overdue notice to the store.
     * @param notice The notice to add.
     */
    public void addNotice(OverdueNotice notice) {
        this.notices.add(notice);
    }

    /**
     * Identify available cars in the store, sorted by daily price.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        return this.cars.stream()
                .filter(car -> this.rentals.stream()
                        .noneMatch(rental -> rental.getCar().getPlate().equals(car.getPlate()) && rental.getBackDate() == null))
                .sorted(Comparator.comparingDouble(Car::getDailyPrice))
                .collect(Collectors.toList());
    }

    /**
     * Calculate the total revenue from all rentals.
     * @return The total revenue.
     */
    public double calculateTotalRevenue() {
        return this.rentals.stream()
                .mapToDouble(Rental::getTotalPrice)
                .sum();
    }

    /**
     * Find customers with overdue rentals based on the current date.
     * @param currentDate The current date to check against due dates.
     * @return A list of customers with overdue rentals.
     */
    public List<Customer> findCustomersWithOverdueRentals(Date currentDate) {
        return this.rentals.stream()
                .filter(rental -> rental.getBackDate() == null && rental.getDueDate().before(currentDate))
                .map(Rental::getCustomer)
                .collect(Collectors.toList());
    }

    /**
     * Determine the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if no cars are present.
     */
    public double determineAverageDailyPrice() {
        if (this.cars.isEmpty()) {
            return 0.0;
        }
        double total = this.cars.stream()
                .mapToDouble(Car::getDailyPrice)
                .sum();
        return total / this.cars.size();
    }

    /**
     * Count the number of cars rented per customer.
     * @return A map of customers to their rental counts.
     */
    public Map<Customer, Integer> countCarsRentedPerCustomer() {
        Map<Customer, Integer> counts = new HashMap<>();
        for (Rental rental : this.rentals) {
            Customer customer = rental.getCustomer();
            counts.put(customer, counts.getOrDefault(customer, 0) + 1);
        }
        return counts;
    }
}

/**
 * Represents a car with plate, model, and daily price.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;

    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    // Getters and setters
    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
}

/**
 * Represents a customer with personal details.
 */
class Customer {
    private String name;
    private String surname;
    private String address;
    private String rentedCarPlate;

    public Customer(String name, String surname, String address, String rentedCarPlate) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.rentedCarPlate = rentedCarPlate;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getRentedCarPlate() { return rentedCarPlate; }
    public void setRentedCarPlate(String rentedCarPlate) { this.rentedCarPlate = rentedCarPlate; }
}

/**
 * Represents a rental with associated dates, price, terms, car, and customer.
 */
class Rental {
    private Date rentalDate;
    private Date dueDate;
    private Date backDate;
    private double totalPrice;
    private String leasingTerms;
    private Car car;
    private Customer customer;

    public Rental(Date rentalDate, Date dueDate, Date backDate, double totalPrice, String leasingTerms, Car car, Customer customer) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.backDate = backDate;
        this.totalPrice = totalPrice;
        this.leasingTerms = leasingTerms;
        this.car = car;
        this.customer = customer;
    }

    // Getters and setters
    public Date getRentalDate() { return rentalDate; }
    public void setRentalDate(Date rentalDate) { this.rentalDate = rentalDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public Date getBackDate() { return backDate; }
    public void setBackDate(Date backDate) { this.backDate = backDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getLeasingTerms() { return leasingTerms; }
    public void setLeasingTerms(String leasingTerms) { this.leasingTerms = leasingTerms; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}

/**
 * Represents an overdue notice for a customer.
 */
class OverdueNotice {
    private Customer customer;

    public OverdueNotice(Customer customer) {
        this.customer = customer;
    }

    /**
     * Sends an overdue notice to the customer.
     * @return A message indicating the notice was sent.
     */
    public String sendNoticeTo() {
        return "Overdue notice sent to " + this.customer.getName() + " " + this.customer.getSurname();
    }
}
/*=== COMPILE LOG ===
2025-06-28 16:27:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
