import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Car {
    private String plate;
    private String model;
    private double dailyPrice;
    private Rental currentRental;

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

    public Rental getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(Rental currentRental) {
        this.currentRental = currentRental;
    }

    public boolean isAvailable() {
        return currentRental == null;
    }
}

class Customer {
    private String name;
    private String surname;
    private String address;
    private List<Rental> rentalHistory = new ArrayList<>();

public Customer() {
    }
    public Customer(String name, String surname, String address) {
        this.name = name;
        this.surname = surname;
        this.address = address;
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

    public List<Rental> getRentalHistory() {
        return rentalHistory;
    }

    public void addRental(Rental rental) {
        rentalHistory.add(rental);
    }

    public void removeRental(Rental rental) {
        rentalHistory.remove(rental);
    }
}

class Rental {
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate backDate;
    private double dailyPrice;

public Rental() {
    }
    public Rental(Customer customer, Car car, LocalDate startDate, LocalDate dueDate, double dailyPrice) {
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.dailyPrice = dailyPrice;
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

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
}

 class Store {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public Store() {
    }
    public List<Car> getCars() {
        return cars;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Customer customer, Car car, LocalDate startDate, LocalDate dueDate) {
        if (!car.isAvailable()) {
            throw new IllegalStateException("Car is not available for rent");
        }
        Rental rental = new Rental(customer, car, startDate, dueDate, car.getDailyPrice());
        car.setCurrentRental(rental);
        customer.addRental(rental);
        rentals.add(rental);
    }

    public void returnCar(Car car, LocalDate backDate) {
        if (car.isAvailable()) {
            throw new IllegalStateException("Car is not currently rented");
        }
        Rental rental = car.getCurrentRental();
        rental.setBackDate(backDate);
        car.setCurrentRental(null);
    }

    /**
     * Identifies available cars sorted by daily price (ascending).
     * A car is available if it is not currently rented.
     * 
     * @return List of available cars sorted by daily price. Empty list if none.
     */
    public List<Car> identifyAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        Collections.sort(availableCars, Comparator.comparingDouble(Car::getDailyPrice));
        return availableCars;
    }

    /**
     * Calculates total revenue from all completed rentals.
     * Revenue = (actual rental days) * (daily price at rental time).
     * Ignores ongoing rentals (backDate is null).
     * 
     * @return Total revenue. 0.0 if no completed rentals.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (rental.getBackDate() != null) {
                long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getBackDate()) + 1;
                total += days * rental.getDailyPrice();
            }
        }
        return total;
    }

    /**
     * Finds customers with overdue rentals (active rentals past due date).
     * Overdue: backDate is null AND current date is after dueDate.
     * 
     * @return List of distinct customers with overdue rentals. Empty list if none.
     */
    public List<Customer> listOverdueCustomers() {
        Set<Customer> overdueCustomers = new HashSet<>();
        LocalDate today = LocalDate.now();
        for (Rental rental : rentals) {
            if (rental.getBackDate() == null && today.isAfter(rental.getDueDate())) {
                overdueCustomers.add(rental.getCustomer());
            }
        }
        return new ArrayList<>(overdueCustomers);
    }

    /**
     * Calculates average daily price of all cars.
     * 
     * @return Average daily price. 0.0 if no cars exist.
     */
    public double calculateAverageDailyPrice() {
        if (cars.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Car car : cars) {
            total += car.getDailyPrice();
        }
        return total / cars.size();
    }

    /**
     * Counts rentals per customer.
     * 
     * @return Map: Customer -> rental count. Empty map if no rentals.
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
2025-07-01 16:39:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
