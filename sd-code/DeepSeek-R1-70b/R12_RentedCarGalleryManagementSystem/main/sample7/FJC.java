import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a car in the store with plate, model, and daily price.
 */
class Car {
    private String plate;
    private String model;
    private double dailyPrice;

public Car() {
    }
    public Car(String plate, String model, double dailyPrice) {
        this.plate = plate;
        this.model = model;
        this.dailyPrice = dailyPrice;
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

    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }
}

/**
 * Represents a car rental with relevant dates and pricing information.
 */
class Rental {
    private Customer customer;
    private Car car;
    private LocalDate rentDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private double dailyPrice;

public Rental() {
        this.backDate = null;
    }
    public Rental(Customer customer, Car car, LocalDate rentDate, LocalDate dueDate, double dailyPrice) {
        this.customer = customer;
        this.car = car;
        this.rentDate = rentDate;
        this.dueDate = dueDate;
        this.backDate = null;
        this.dailyPrice = dailyPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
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

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isOverdue() {
        if (this.backDate == null && LocalDate.now().isAfter(this.dueDate)) {
            return true;
        }
        return false;
    }
}

/**
 * Manages the store's operations, including car availability, customer rentals, and reports.
 */
 class StoreAssistant {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public StoreAssistant() {
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addCar(Car car) {
        this.cars.add(car);
    }

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    public void processRental(Customer customer, Car car, LocalDate rentDate, LocalDate dueDate) {
        Rental rental = new Rental(customer, car, rentDate, dueDate, car.getDailyPrice());
        this.rentals.add(rental);
        customer.addRental(rental);
    }

    public void returnCar(Rental rental, LocalDate backDate) {
        rental.setBackDate(backDate);
    }

    /**
     * Identify available cars in the store.
     * @return A list of available cars sorted by daily price in ascending order.
     */
    public List<Car> identifyAvailableCars() {
        return this.cars.stream()
                .filter(car -> this.rentals.stream()
                        .noneMatch(rental -> rental.getCar().getPlate().equals(car.getPlate()) 
                                && rental.getBackDate() == null))
                .sorted((c1, c2) -> Double.compare(c1.getDailyPrice(), c2.getDailyPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Calculate the total revenue generated by all rentals.
     * @return The total revenue as a double.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : this.rentals) {
            LocalDate startDate = rental.getRentDate();
            LocalDate endDate = rental.getBackDate() != null ? rental.getBackDate() : LocalDate.now();
            int days = Period.between(startDate, endDate).getDays();
            total += days * rental.getDailyPrice();
        }
        return total;
    }

    /**
     * List customers with overdue rentals.
     * @return A list of customers who have overdue rentals.
     */
    public List<Customer> listOverdueCustomers() {
        LocalDate today = LocalDate.now();
        List<Customer> overdueCustomers = new ArrayList<>();
        for (Rental rental : this.rentals) {
            if (rental.getBackDate() == null && rental.getDueDate().isBefore(today)) {
                if (!overdueCustomers.contains(rental.getCustomer())) {
                    overdueCustomers.add(rental.getCustomer());
                }
            }
        }
        return overdueCustomers;
    }

    /**
     * Determine the average daily price of cars in the store.
     * @return The average daily price, or 0.0 if there are no cars.
     */
    public double calculateAverageDailyPrice() {
        if (this.cars.isEmpty()) {
            return 0.0;
        }
        double sum = this.cars.stream().mapToDouble(Car::getDailyPrice).sum();
        return sum / this.cars.size();
    }

    /**
     * Count the number of cars rented per customer.
     * @return A map of customers to their rental counts.
     */
    public Map<Customer, Integer> countRentalsPerCustomer() {
        Map<Customer, Integer> rentalCount = new HashMap<>();
        for (Rental rental : this.rentals) {
            Customer customer = rental.getCustomer();
            rentalCount.put(customer, rentalCount.getOrDefault(customer, 0) + 1);
        }
        return rentalCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:11:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
